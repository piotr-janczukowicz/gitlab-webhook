package io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookMergeRequestChangesMergeStatusBuilder {

    private String previous;
    private String current;

    private GitLabWebhookMergeRequestChangesMergeStatusBuilder() {}

    public static GitLabWebhookMergeRequestChangesMergeStatusBuilder builder() {
        return new GitLabWebhookMergeRequestChangesMergeStatusBuilder();
    }

    public static GitLabWebhookMergeRequestChangesMergeStatusBuilder builder(final GitLabWebhookMergeRequestChangesMergeStatus from) {
        return new GitLabWebhookMergeRequestChangesMergeStatusBuilder()
                .previous(from.previous())
                .current(from.current());
    }

    public GitLabWebhookMergeRequestChangesMergeStatusBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public GitLabWebhookMergeRequestChangesMergeStatusBuilder current(final String current) {
        this.current = current;
        return this;
    }

    public GitLabWebhookMergeRequestChangesMergeStatus build() {
        return new GitLabWebhookMergeRequestChangesMergeStatus(previous, current);
    }
}
