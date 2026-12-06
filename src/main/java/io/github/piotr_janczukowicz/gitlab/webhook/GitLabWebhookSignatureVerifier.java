package io.github.piotr_janczukowicz.gitlab.webhook;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.webhook.internal.StandardWebhookSignature;
import io.github.piotr_janczukowicz.webhook.internal.Verdict;
import java.time.Clock;
import java.time.Duration;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Checks the signature of a webhook with a signing token ({@code whsec_...}, GitLab 19.1 and later, or 19.0 with its
 * feature flag). GitLab signs {@code {webhook-id}.{webhook-timestamp}.{body}} with HMAC-SHA256 and sends the
 * {@code webhook-id}, {@code webhook-timestamp} and {@code webhook-signature} headers, in the Standard Webhooks form. A
 * delivery passes when one {@code v1,<base64>} entry of the signature header matches and its timestamp is within the
 * tolerance of the clock, so a captured delivery cannot be replayed after the tolerance; within it, a repeat passes
 * unless the service deduplicates on the {@code webhook-id}, which the signature covers. Verify with the body exactly
 * as received.
 *
 * <p>The verifier is thread-safe.
 */
public final class GitLabWebhookSignatureVerifier implements GitLabWebhookVerifier {

    static final String ID_HEADER = "webhook-id";
    static final String TIMESTAMP_HEADER = "webhook-timestamp";
    static final String SIGNATURE_HEADER = "webhook-signature";

    /** How far the timestamp may be from the clock unless another tolerance is given: five minutes. */
    public static final Duration DEFAULT_TOLERANCE = StandardWebhookSignature.DEFAULT_TOLERANCE;

    private static final Logger LOG = LoggerFactory.getLogger(GitLabWebhookSignatureVerifier.class);

    private final StandardWebhookSignature signature;

    private GitLabWebhookSignatureVerifier(final StandardWebhookSignature signature) {
        this.signature = signature;
    }

    /**
     * Verifier for deliveries signed with {@code signingToken}, with the default tolerance and the system clock.
     *
     * @param signingToken the signing token of the webhook, {@code whsec_} and the base64 of the key
     * @return the verifier
     * @throws NullPointerException if {@code signingToken} is {@code null}
     * @throws IllegalArgumentException if the token does not start with {@code whsec_} or holds no base64 key
     */
    public static GitLabWebhookSignatureVerifier of(final String signingToken) {
        return of(signingToken, DEFAULT_TOLERANCE, Clock.systemUTC());
    }

    /**
     * Verifier for deliveries signed with {@code signingToken}.
     *
     * @param signingToken the signing token of the webhook, {@code whsec_} and the base64 of the key
     * @param tolerance how far the timestamp of a delivery may be from the clock, not negative
     * @param clock the clock the timestamp is compared with
     * @return the verifier
     * @throws NullPointerException if an argument is {@code null}
     * @throws IllegalArgumentException if the token does not start with {@code whsec_}, holds no base64 key, or the
     *     tolerance is negative
     */
    public static GitLabWebhookSignatureVerifier of(
            final String signingToken, final Duration tolerance, final Clock clock) {
        return new GitLabWebhookSignatureVerifier(StandardWebhookSignature.of(signingToken, tolerance, clock));
    }

    @Override
    public boolean isValid(final Function<String, @Nullable String> header, final byte[] body) {
        return verdict(header, body).isAccepted(LOG);
    }

    /**
     * The {@code webhook-signature} header GitLab would send for a delivery: {@code v1,<base64>}. Useful to test a
     * webhook receiver.
     *
     * @param webhookId the {@code webhook-id} header
     * @param timestamp the {@code webhook-timestamp} header, seconds since the epoch
     * @param body the request body
     * @return the signature header
     * @throws NullPointerException if an argument is {@code null}
     */
    public String sign(final String webhookId, final String timestamp, final byte[] body) {
        return signature.sign(webhookId, timestamp, body);
    }

    Verdict verdict(final Function<String, @Nullable String> header, final byte[] body) {
        requireNonNull(header, "header");
        return signature.verify(
                header.apply(ID_HEADER), header.apply(TIMESTAMP_HEADER), header.apply(SIGNATURE_HEADER), body);
    }
}
