package io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookMergeRequestChangesBuilder {

    private GitLabWebhookMergeRequestChangesMergeStatus mergeStatus;
    private GitLabWebhookMergeRequestChangesUpdatedAt updatedAt;
    private GitLabWebhookMergeRequestChangesPreparedAt preparedAt;

    private GitLabWebhookMergeRequestChangesBuilder() {}

    public static GitLabWebhookMergeRequestChangesBuilder builder() {
        return new GitLabWebhookMergeRequestChangesBuilder();
    }

    public static GitLabWebhookMergeRequestChangesBuilder builder(final GitLabWebhookMergeRequestChanges from) {
        return new GitLabWebhookMergeRequestChangesBuilder()
                .mergeStatus(from.mergeStatus())
                .updatedAt(from.updatedAt())
                .preparedAt(from.preparedAt());
    }

    public GitLabWebhookMergeRequestChangesBuilder mergeStatus(final GitLabWebhookMergeRequestChangesMergeStatus mergeStatus) {
        this.mergeStatus = mergeStatus;
        return this;
    }

    public GitLabWebhookMergeRequestChangesBuilder updatedAt(final GitLabWebhookMergeRequestChangesUpdatedAt updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWebhookMergeRequestChangesBuilder preparedAt(final GitLabWebhookMergeRequestChangesPreparedAt preparedAt) {
        this.preparedAt = preparedAt;
        return this;
    }

    public GitLabWebhookMergeRequestChanges build() {
        return new GitLabWebhookMergeRequestChanges(mergeStatus, updatedAt, preparedAt);
    }
}
