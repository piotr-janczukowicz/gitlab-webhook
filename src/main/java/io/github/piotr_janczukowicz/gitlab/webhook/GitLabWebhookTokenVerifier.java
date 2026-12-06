package io.github.piotr_janczukowicz.gitlab.webhook;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.webhook.internal.SecretToken;
import io.github.piotr_janczukowicz.webhook.internal.Verdict;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Checks the secret token of a webhook: GitLab sends it in plain text in the {@code X-Gitlab-Token} header, with its
 * line breaks removed. The comparison takes the same time whatever the input. GitLab calls the secret token the weaker
 * scheme: prefer {@link GitLabWebhookSignatureVerifier} for a new webhook. The token is the only thing a delivery
 * proves: it carries no time, and the event header and the idempotency key are not covered by anything, so a captured
 * delivery stays valid for as long as the token does.
 *
 * <p>The verifier is thread-safe.
 */
public final class GitLabWebhookTokenVerifier implements GitLabWebhookVerifier {

    static final String TOKEN_HEADER = "X-Gitlab-Token";

    private static final Logger LOG = LoggerFactory.getLogger(GitLabWebhookTokenVerifier.class);

    private final SecretToken token;

    private GitLabWebhookTokenVerifier(final SecretToken token) {
        this.token = token;
    }

    /**
     * Verifier for deliveries of a webhook with the secret token {@code secretToken}.
     *
     * @param secretToken the secret token of the webhook, as it was set; its line breaks are removed, as GitLab removes
     *     them before it sends the token
     * @return the verifier
     * @throws NullPointerException if {@code secretToken} is {@code null}
     * @throws IllegalArgumentException if {@code secretToken} is empty without its line breaks
     */
    public static GitLabWebhookTokenVerifier of(final String secretToken) {
        requireNonNull(secretToken, "secretToken");
        final String sent = secretToken.replace("\r", "").replace("\n", "");
        if (sent.isEmpty()) {
            throw new IllegalArgumentException("secretToken must not be empty");
        }
        return new GitLabWebhookTokenVerifier(SecretToken.of(sent));
    }

    @Override
    public boolean isValid(final Function<String, @Nullable String> header, final byte[] body) {
        return verdict(header, body).isAccepted(LOG);
    }

    Verdict verdict(final Function<String, @Nullable String> header, final byte[] body) {
        requireNonNull(header, "header");
        requireNonNull(body, "body");
        return token.verify(header.apply(TOKEN_HEADER));
    }
}
