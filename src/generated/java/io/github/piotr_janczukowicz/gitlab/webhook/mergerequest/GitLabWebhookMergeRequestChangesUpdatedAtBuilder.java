package io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabWebhookMergeRequestChangesUpdatedAtBuilder {

    private Instant previous;
    private Instant current;

    private GitLabWebhookMergeRequestChangesUpdatedAtBuilder() {}

    public static GitLabWebhookMergeRequestChangesUpdatedAtBuilder builder() {
        return new GitLabWebhookMergeRequestChangesUpdatedAtBuilder();
    }

    public static GitLabWebhookMergeRequestChangesUpdatedAtBuilder builder(final GitLabWebhookMergeRequestChangesUpdatedAt from) {
        return new GitLabWebhookMergeRequestChangesUpdatedAtBuilder()
                .previous(from.previous())
                .current(from.current());
    }

    public GitLabWebhookMergeRequestChangesUpdatedAtBuilder previous(final Instant previous) {
        this.previous = previous;
        return this;
    }

    public GitLabWebhookMergeRequestChangesUpdatedAtBuilder current(final Instant current) {
        this.current = current;
        return this;
    }

    public GitLabWebhookMergeRequestChangesUpdatedAt build() {
        return new GitLabWebhookMergeRequestChangesUpdatedAt(previous, current);
    }
}
