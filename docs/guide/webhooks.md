# Receiving GitLab webhooks

This guide covers the receiver, the decoded types, and what happens with events this library version does not know. The
list of events is in [webhook-events.md](webhook-events.md), and the places where the types are looser than the data in
[known-issues.md](known-issues.md).

## Receive a delivery

GitLab authenticates a delivery in one of two ways, or both, as the webhook is set up:

- a **signing token** (`whsec_...`, GitLab 19.1 and later, or 19.0 with its feature flag): GitLab signs every delivery and sends the `webhook-id`,
  `webhook-timestamp` and `webhook-signature` headers. Prefer it for a new webhook;
- a **secret token**: GitLab sends it, without its line breaks, in the `X-Gitlab-Token` header.

Build the receiver once (it is thread-safe) and hand over the request headers by name and the raw body:

```java
GitLabWebhookReceiver receiver = GitLabWebhookReceiver.ofSigningToken(signingToken);

GitLabWebhookEvent event = receiver.receive(request::header, body);
```

`body` must be the bytes exactly as received: a single changed byte changes the signature. The receiver checks the
delivery first and throws `GitLabWebhookAuthenticationException` when the signature or the token is missing, wrong or, for a
signature, more than five minutes from the clock, without parsing the body. Answer such a
request with 401.

The receiver refuses a body above `GitLabWebhookReceiver.MAX_BODY_BYTES` (25 MiB), but it takes the body as an array, so
the whole body is in memory by then. Cap the read of the request: read at most `MAX_BODY_BYTES + 1` bytes and answer 413
or 400 when the body is longer than `MAX_BODY_BYTES`.

Answer a delivery that you could not process with a 5xx. GitLab marks it failed, and repeated failures disable the hook.

To rotate a token, or to move a webhook from a secret token to a signing token, accept both for a while:

```java
GitLabWebhookReceiver receiver = GitLabWebhookReceiver.of(List.of(
        GitLabWebhookSignatureVerifier.of(signingToken),
        GitLabWebhookTokenVerifier.of(secretToken)));
```

Each comparison takes constant time; with several verifiers the receiver stops at the first match, so the time can show
that a later one matched. List the verifier that most deliveries match first. When every verifier refuses, the receiver
writes one `DEBUG` line with each verdict and the body length, never a header value.

`receiveDelivery` keeps the body as a map and the delivery id (`webhook-id`, or `Idempotency-Key` when GitLab sends no
`webhook-id`), which is the same when GitLab delivers the event again.

Only a signing token covers the `webhook-id` and a timestamp. A delivery that was captured passes again within the five
minutes of the tolerance, so deduplicate on the id for at least that long. A secret token proves nothing but the token:
the id and the event name are not covered, and a captured delivery stays valid for as long as the token does. While a
`GitLabWebhookTokenVerifier` is listed next to a signature verifier, a delivery is only as safe as the secret token; drop
it once GitLab signs every delivery.

If you verify somewhere else, use the two parts alone: `GitLabWebhookSignatureVerifier.of(signingToken).isValid(request::header, body)` and
`GitLabWebhookDecoder.create().decode(eventHeader, body)`.

## The decoded types

Every event of GitLab belongs to a family (a group of events with one `X-Gitlab-Event` value, for example `Push Hook`).

| GitLab sends | You get |
|---|---|
| a comment (`Note Hook`) | `GitLabWebhook<Family>Event`, a sealed interface with one record for each kind of commented object (`GitLabWebhookNoteMergeRequestEvent`) and `GitLabWebhook<Family>UnknownEvent` |
| any other family (`Push Hook`, `Issue Hook`, ...) | one record, `GitLabWebhook<Family>Event` (`GitLabWebhookPushEvent`) |
| an event this version does not know | `GitLabWebhookUnknownEvent` |

All of them are `GitLabWebhookEvent`, a sealed interface, so a `switch` over it needs no cast and the compiler tells you
which families you left out:

```java
switch (event) {
    case GitLabWebhookNoteMergeRequestEvent note -> answer(note.mergeRequest());
    case GitLabWebhookNoteEvent other -> { }
    case GitLabWebhookPushEvent push -> build(push.after());
    default -> { }
}
```

The confidential issue and comment headers give the issue and comment records.

### Fields

A record has the fields of the event, named in camelCase (`object_attributes` is `objectAttributes()`). Every field is `@Nullable` (and absent in the JSON when
`null`): GitLab leaves out empty attributes, and its documentation does not say which ones it always sends. The kind of a commented
object is a field too (`objectAttributes().noteableType()`).

Nested objects are records too, named from their title or their parent (`GitLabWebhookProject`, `GitLabWebhookIssueObjectAttributes`). Names never depend on other families:
a change in one family cannot rename a type of another.

A time is an `Instant`, read from any of the three forms GitLab writes; the time of a commit is an `OffsetDateTime`,
which keeps the offset of its author, and a date without a time is a `LocalDate`. Enum fields are enums with an `UNRECOGNIZED` constant for a value added later.

## What never fails

- **An event this version does not know**: `GitLabWebhookUnknownEvent(eventName, payload)`; `payload` is the body as a map.
  The header is compared exactly, so `push hook` is not `Push Hook`; a missing header gives this type too.
- **A commented object it does not know** in a known family: `GitLabWebhook<Family>UnknownEvent(noteableType, payload)`; `noteableType` is
  `null` when the body has none.
- **Fields it does not know**: ignored.
- **Enum values it does not know**: `UNRECOGNIZED`.
- **A known event that does not fit its record**: a value of another JSON type than the record has, say. It becomes the unknown record of the family
  (`GitLabWebhookUnknownEvent` for a family of one record, such as `Push Hook`), with the whole body as `payload`. The typed
  fields of that event are not available. The decoder logs it at `WARN` (event, selector and its value, failing property,
  never the body), and `decodeDelivery(...).fallbackReason()` is non-`null` for it and `null` for a genuinely new event or
  kind of commented object.

## What does fail

`GitLabWebhookDecodeException` (unchecked) when the body of a delivery is empty, larger than 25 MiB (the largest body this library accepts), not a JSON
object, or over a JSON limit such as the nesting depth. The message says which (a repeated key, a limit, or not JSON) and,
for a body that is not JSON or repeats a key, the byte position as `(at byte N)`. It carries `eventName()`, has no cause,
and neither its message nor anything attached to it contains the body.

## What the payload map holds

`payload` is read without types: integers are `Integer`, `Long` or `BigInteger` by size, decimals are `Double`, and
nested objects and arrays are unmodifiable, as the top-level map is.

## Stability

The records follow GitLab's documented payloads, so a sync can change a component type, rename a record or add a record to
a sealed interface. A `switch` over events or over the records of a family should end with a `default` or a family-level
case. A field GitLab adds is ignored by the record and kept in the payload map until a release of this library adds it.
