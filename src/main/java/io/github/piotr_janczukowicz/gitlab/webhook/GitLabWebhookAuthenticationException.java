package io.github.piotr_janczukowicz.gitlab.webhook;

import java.io.Serial;

/**
 * A webhook delivery whose signature or secret token is missing, wrong or stale, so it does not come from GitLab. The
 * body is not read.
 */
public final class GitLabWebhookAuthenticationException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    /** Creates the exception. */
    GitLabWebhookAuthenticationException() {
        super("The webhook signature or secret token is missing, does not match, or is stale");
    }
}
