package io.github.piotr_janczukowicz.gitlab.webhook;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/**
 * Checks that a webhook delivery comes from GitLab: by the signature of a signing token
 * ({@link GitLabWebhookSignatureVerifier}) or by the secret token in plain text ({@link GitLabWebhookTokenVerifier}).
 */
public sealed interface GitLabWebhookVerifier permits GitLabWebhookSignatureVerifier, GitLabWebhookTokenVerifier {

    /**
     * Whether the delivery passes this check.
     *
     * @param header the value of a request header by its name, as GitLab documents it, or {@code null} when absent; the
     *     lookup decides whether names compare without regard to case
     * @param body the raw request body, exactly as received
     * @return {@code true} only for a delivery that passes
     * @throws NullPointerException if an argument is {@code null}
     */
    boolean isValid(Function<String, @Nullable String> header, byte[] body);
}
