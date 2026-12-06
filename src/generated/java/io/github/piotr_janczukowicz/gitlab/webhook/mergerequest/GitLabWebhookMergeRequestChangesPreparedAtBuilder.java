package io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabWebhookMergeRequestChangesPreparedAtBuilder {

    private Instant previous;
    private Instant current;

    private GitLabWebhookMergeRequestChangesPreparedAtBuilder() {}

    public static GitLabWebhookMergeRequestChangesPreparedAtBuilder builder() {
        return new GitLabWebhookMergeRequestChangesPreparedAtBuilder();
    }

    public static GitLabWebhookMergeRequestChangesPreparedAtBuilder builder(final GitLabWebhookMergeRequestChangesPreparedAt from) {
        return new GitLabWebhookMergeRequestChangesPreparedAtBuilder()
                .previous(from.previous())
                .current(from.current());
    }

    public GitLabWebhookMergeRequestChangesPreparedAtBuilder previous(final Instant previous) {
        this.previous = previous;
        return this;
    }

    public GitLabWebhookMergeRequestChangesPreparedAtBuilder current(final Instant current) {
        this.current = current;
        return this;
    }

    public GitLabWebhookMergeRequestChangesPreparedAt build() {
        return new GitLabWebhookMergeRequestChangesPreparedAt(previous, current);
    }
}
