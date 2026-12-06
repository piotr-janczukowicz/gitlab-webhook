# gitlab-webhook

Typed GitLab webhook events for Java 21: a record for every project and group webhook event GitLab documents
(22 events in 19 families), a decoder, and a receiver that checks the signature or the secret token before it parses
anything.

[![Maven Central](https://img.shields.io/maven-central/v/io.github.piotr-janczukowicz/gitlab-webhook)](https://central.sonatype.com/artifact/io.github.piotr-janczukowicz/gitlab-webhook)
![Java 21](https://img.shields.io/badge/Java-21-orange.svg)
[![License: MIT](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)
[![Build](https://github.com/piotr-janczukowicz/gitlab-webhook/actions/workflows/main.yml/badge.svg)](https://github.com/piotr-janczukowicz/gitlab-webhook/actions/workflows/main.yml)
[![Codacy Coverage](https://app.codacy.com/project/badge/Coverage/7fdf4969c6b24f97992530137616aeb6)](https://app.codacy.com/gh/piotr-janczukowicz/gitlab-webhook/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_coverage)
[![Codacy Badge](https://app.codacy.com/project/badge/Grade/7fdf4969c6b24f97992530137616aeb6)](https://app.codacy.com/gh/piotr-janczukowicz/gitlab-webhook/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_grade)

## Why this library

- **Typed.** Every event is a record, and the comment family is a sealed interface with a record for each kind of
  commented object, so the compiler checks a `switch` over the decoded event.
- **Safe by default.** The receiver checks GitLab's signature (`webhook-signature`, with the `webhook-id` and
  `webhook-timestamp` it covers) or the secret token (`X-Gitlab-Token`) in constant time, and a delivery that fails the
  check is never parsed.
- **Stable when GitLab changes.** A new event, kind of commented object, enum value or field never fails decoding. A known
  event that does not fit its record (a value has another JSON type, say) is kept as an unknown event with its body and
  logged at `WARN`; `fallbackReason()` says why (`decodeDelivery` and `receiveDelivery` carry it, `decode` and `receive`
  return the unknown event without the reason). An unknown event and a delivery print their keys, never their values.
- **Light.** Synchronous, no HTTP client, no dependency on the REST client. Jackson 3 and a few small modules.

## Install

**Requirements:** Java 21. The library is a Java module, `io.github.piotr_janczukowicz.gitlabwebhook`, and also works on
the class path. It is published on
[Maven Central](https://central.sonatype.com/artifact/io.github.piotr-janczukowicz/gitlab-webhook):

```xml
<dependency>
    <groupId>io.github.piotr-janczukowicz</groupId>
    <artifactId>gitlab-webhook</artifactId>
    <version>LATEST_VERSION</version>
</dependency>
```

Replace `LATEST_VERSION` with the version in the Maven Central badge at the top of this page, or with the newest entry on
the [releases page](https://github.com/piotr-janczukowicz/gitlab-webhook/releases). The library is new and not yet proven in
production; see the [Disclaimer](#disclaimer) before relying on it.

## Quick start

Build the receiver once with the webhook's signing token (it is thread-safe) and hand it a lookup of the request headers
by name and the raw body of every delivery. It reads `X-Gitlab-Event` and the signature headers through the lookup, so the
lookup should ignore the case of header names:

```java
GitLabWebhookReceiver receiver = GitLabWebhookReceiver.ofSigningToken(signingToken); // whsec_...

GitLabWebhookEvent event = receiver.receive(request::header, request.readBody()); // header lookup by name

switch (event) {
    case GitLabWebhookNoteMergeRequestEvent note -> handle(note.mergeRequest());
    case GitLabWebhookNoteEvent other -> { /* a comment on another object, or one this version does not know */ }
    case GitLabWebhookPushEvent push -> handle(push.commits());
    case GitLabWebhookUnknownEvent unknown -> log(unknown.eventName());
    default -> { }
}
```

For a webhook with a secret token, use `GitLabWebhookReceiver.ofSecretToken(secretToken)`. `receive` throws
`GitLabWebhookAuthenticationException` for a missing or wrong signature or token, or a signature more than five minutes
from the clock (answer with 401), and `GitLabWebhookDecodeException` for a body that is empty, above 25 MiB
(`GitLabWebhookReceiver.MAX_BODY_BYTES`), not a JSON object or over a JSON limit (answer with 400). Read at most
`MAX_BODY_BYTES + 1` bytes of a request. The body must be the bytes exactly as received: a single changed byte changes the
signature.

To rotate a token, or to move from a secret token to a signing token, `GitLabWebhookReceiver.of(List.of(...))` accepts a
`GitLabWebhookSignatureVerifier` and a `GitLabWebhookTokenVerifier` together. To keep the body and the delivery id next to
the typed event (to deduplicate, queue or forward it), use `receiveDelivery`, which returns a `GitLabWebhookDelivery`.

The library follows GitLab's documented payloads and is not source-stable: a sync can change a component type, rename a
record or add a record to a sealed interface, so end a `switch` over events with a `default`.

## Try it

[`WebhookServerExample`](src/test/java/io/github/piotr_janczukowicz/gitlab/webhook/WebhookServerExample.java) is a complete
endpoint on the JDK's own `HttpServer` (under a hundred lines): it takes `POST /gitlab/webhook`, lets the receiver verify and
decode the delivery, and prints one line per event. Run its `main` with the environment variable `WEBHOOK_SIGNING_TOKEN` set
to the webhook's signing token (the port is the first argument, default 8080), expose it with a tunnel such as
`ngrok http 8080`, and add a webhook in a project's Settings > Webhooks with the tunnel URL plus `/gitlab/webhook` and the
same signing token. **Test** on the webhook sends a sample event.

## User guide

| Chapter | In short |
|---|---|
| [Receiving GitLab webhooks](docs/guide/webhooks.md) | The receiver, signing and secret tokens, the decoded types, what never fails and what does, the payload map, stability |
| [Supported events](docs/guide/webhook-events.md) | Every event the library decodes, with its `X-Gitlab-Event` header and its record |
| [Known issues](docs/guide/known-issues.md) | Where GitLab's documented payloads are loose or ambiguous, what this library does about it and what you see |

## Disclaimer

GitLab publishes no schema of its webhook payloads, only example payloads in its
[webhook event documentation](https://docs.gitlab.com/user/project/integrations/webhook_events/). The records of this
library are derived from those examples, so a payload GitLab sends can hold fields or values the examples do not show.

**gitlab-webhook is tested with unit tests against generated payloads that follow the webhook documentation GitLab publishes. Verify the behavior of any event you depend on before using it in production. This library is new and not yet proven in production.**

## License

[MIT](LICENSE). The notice of the GitLab documentation this library is derived from is in
[THIRD-PARTY-NOTICES.md](THIRD-PARTY-NOTICES.md).
