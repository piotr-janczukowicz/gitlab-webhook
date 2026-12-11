package io.github.piotr_janczukowicz.gitlab.webhook;

import io.github.piotr_janczukowicz.webhook.internal.DecodedDelivery;
import io.github.piotr_janczukowicz.webhook.internal.Verdict;
import io.github.piotr_janczukowicz.webhook.internal.WebhookDecoding;
import io.github.piotr_janczukowicz.webhook.internal.WebhookReceiving;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Receives a GitLab webhook delivery: checks the signature or the secret token against the raw body, then decodes it. A
 * delivery that fails the check is never parsed, and a body above 25 MiB is refused before any check.
 *
 * <pre>{@code
 * GitLabWebhookReceiver receiver = GitLabWebhookReceiver.ofSigningToken(signingToken);
 * GitLabWebhookEvent event = receiver.receive(request::header, request.readBody());
 * }</pre>
 *
 * <p>Only a signing token signs the {@code webhook-id} and a timestamp, so a repeat of a delivery passes within the
 * tolerance of the signature verifier unless the service deduplicates on the id. A secret token proves nothing but the
 * token: the event header and the idempotency key are not covered by anything, and a captured delivery stays valid for
 * as long as the token does.
 *
 * <p>The receiver is thread-safe; build it once and share it.
 */
public final class GitLabWebhookReceiver {

    /**
     * The largest body, in bytes, that the receiver accepts; a larger one fails with a
     * {@link GitLabWebhookDecodeException} before any check. The methods take the whole body as an array, so the limit
     * protects memory only when the server stops reading the request at it: read at most {@code MAX_BODY_BYTES + 1}
     * bytes, and answer 413 or 400 when the body is longer than {@code MAX_BODY_BYTES}.
     */
    public static final int MAX_BODY_BYTES = WebhookDecoding.MAX_BODY_BYTES;

    static final String EVENT_HEADER = "X-Gitlab-Event";
    static final String IDEMPOTENCY_KEY_HEADER = "Idempotency-Key";

    private static final List<String> DELIVERY_ID_HEADERS =
            List.of(GitLabWebhookSignatureVerifier.ID_HEADER, IDEMPOTENCY_KEY_HEADER);
    private static final Logger LOG = LoggerFactory.getLogger(GitLabWebhookReceiver.class);

    private final WebhookReceiving<GitLabWebhookVerifier, GitLabWebhookEvent> receiving;

    private GitLabWebhookReceiver(final List<GitLabWebhookVerifier> verifiers) {
        this.receiving = new WebhookReceiving<>(
                GitLabWebhookDecoder.decoding(),
                EVENT_HEADER,
                DELIVERY_ID_HEADERS,
                verifiers,
                GitLabWebhookReceiver::verdict,
                GitLabWebhookAuthenticationException::new,
                LOG);
    }

    /**
     * A receiver that requires the {@code webhook-signature} of a signing token: the scheme GitLab recommends.
     *
     * @param signingToken the signing token of the webhook, {@code whsec_...}
     * @return the receiver
     * @throws NullPointerException if {@code signingToken} is {@code null}
     * @throws IllegalArgumentException if the token does not start with {@code whsec_} or holds no base64 key
     */
    public static GitLabWebhookReceiver ofSigningToken(final String signingToken) {
        return new GitLabWebhookReceiver(List.of(GitLabWebhookSignatureVerifier.of(signingToken)));
    }

    /**
     * A receiver that requires the {@code X-Gitlab-Token} secret token.
     *
     * @param secretToken the secret token of the webhook
     * @return the receiver
     * @throws NullPointerException if {@code secretToken} is {@code null}
     * @throws IllegalArgumentException if {@code secretToken} is empty without its line breaks
     */
    public static GitLabWebhookReceiver ofSecretToken(final String secretToken) {
        return new GitLabWebhookReceiver(List.of(GitLabWebhookTokenVerifier.of(secretToken)));
    }

    /**
     * A receiver that accepts a delivery any of the verifiers accepts: to rotate a token, or to move a webhook from a
     * secret token to a signing token. List the verifier that most deliveries match first: the verifiers are asked in
     * order, and the first that accepts ends the check. A verifier that throws counts as a refusal.
     *
     * <p>While a {@link GitLabWebhookTokenVerifier} is listed, a delivery is only as safe as the secret token: any
     * captured delivery that carries the token passes, whatever the signature verifier enforces. Drop it once GitLab
     * signs every delivery.
     *
     * @param verifiers the verifiers, at least one; the list is copied
     * @return the receiver
     * @throws NullPointerException if {@code verifiers} or one of them is {@code null}
     * @throws IllegalArgumentException if {@code verifiers} is empty
     */
    public static GitLabWebhookReceiver of(final List<GitLabWebhookVerifier> verifiers) {
        return new GitLabWebhookReceiver(verifiers);
    }

    /**
     * Verifies and decodes one delivery.
     *
     * @param header the value of a request header by its name, as GitLab documents it, or {@code null} when absent; the
     *     lookup decides whether names compare without regard to case
     * @param body the raw request body, exactly as received
     * @return the typed event, or an unknown event
     * @throws NullPointerException if an argument is {@code null}
     * @throws GitLabWebhookAuthenticationException if no verifier accepts the delivery
     * @throws GitLabWebhookDecodeException if the body is above 25 MiB, the largest this library accepts, which is
     *     refused before any check, or cannot be decoded
     */
    public GitLabWebhookEvent receive(final Function<String, @Nullable String> header, final byte[] body) {
        return receiving.receive(header, body).event();
    }

    /**
     * Reads one delivery from {@code body}, then verifies and decodes it as {@link #receive(Function, byte[])} does.
     * The read stops at the first byte above 25 MiB, so a sender cannot make the receiver hold a larger body in memory;
     * pass the request stream here instead of reading it first.
     *
     * @param header the value of a request header by its name, or {@code null} when absent
     * @param body the raw request body; read to its end and not closed
     * @return the typed event, or an unknown event
     * @throws NullPointerException if an argument is {@code null}
     * @throws IOException if reading the body fails
     * @throws GitLabWebhookAuthenticationException if no verifier accepts the delivery
     * @throws GitLabWebhookDecodeException if the body is above 25 MiB, which is refused before any check, or cannot be
     *     decoded
     */
    public GitLabWebhookEvent receive(final Function<String, @Nullable String> header, final InputStream body)
            throws IOException {
        return receiving.receive(header, body).event();
    }

    /**
     * Verifies and decodes one delivery, and keeps its body and its id next to the typed event. The id is covered by
     * the signature only under a signing token: see {@link GitLabWebhookDelivery#deliveryId()}.
     *
     * @param header the value of a request header by its name, as GitLab documents it, or {@code null} when absent; the
     *     lookup decides whether names compare without regard to case
     * @param body the raw request body, exactly as received
     * @return the typed event with the body as a map
     * @throws NullPointerException if an argument is {@code null}
     * @throws GitLabWebhookAuthenticationException if no verifier accepts the delivery
     * @throws GitLabWebhookDecodeException if the body is above 25 MiB, the largest this library accepts, which is
     *     refused before any check, or cannot be decoded
     */
    public GitLabWebhookDelivery receiveDelivery(final Function<String, @Nullable String> header, final byte[] body) {
        return delivery(header, receiving.receive(header, body));
    }

    /**
     * Reads one delivery from {@code body} as {@link #receive(Function, InputStream)} does, and keeps its body and its
     * id next to the typed event as {@link #receiveDelivery(Function, byte[])} does.
     *
     * @param header the value of a request header by its name, or {@code null} when absent
     * @param body the raw request body; read to its end and not closed
     * @return the typed event with the body as a map
     * @throws NullPointerException if an argument is {@code null}
     * @throws IOException if reading the body fails
     * @throws GitLabWebhookAuthenticationException if no verifier accepts the delivery
     * @throws GitLabWebhookDecodeException if the body is above 25 MiB, which is refused before any check, or cannot be
     *     decoded
     */
    public GitLabWebhookDelivery receiveDelivery(
            final Function<String, @Nullable String> header, final InputStream body) throws IOException {
        return delivery(header, receiving.receive(header, body));
    }

    private GitLabWebhookDelivery delivery(
            final Function<String, @Nullable String> header, final DecodedDelivery<GitLabWebhookEvent> decoded) {
        return new GitLabWebhookDelivery(
                decoded.eventName(),
                receiving.deliveryId(header),
                decoded.event(),
                decoded.payload(),
                decoded.fallbackReason());
    }

    // The verifier interface is sealed and public, so the verdict lives on its two final classes.
    private static Verdict verdict(
            final GitLabWebhookVerifier verifier, final Function<String, @Nullable String> header, final byte[] body) {
        return switch (verifier) {
            case GitLabWebhookSignatureVerifier signature -> signature.verdict(header, body);
            case GitLabWebhookTokenVerifier token -> token.verdict(header, body);
        };
    }
}
