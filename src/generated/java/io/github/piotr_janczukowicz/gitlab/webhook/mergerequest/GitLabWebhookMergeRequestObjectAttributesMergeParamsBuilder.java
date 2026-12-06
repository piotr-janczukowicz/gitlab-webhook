package io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookMergeRequestObjectAttributesMergeParamsBuilder {

    private GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch forceRemoveSourceBranch;

    private GitLabWebhookMergeRequestObjectAttributesMergeParamsBuilder() {}

    public static GitLabWebhookMergeRequestObjectAttributesMergeParamsBuilder builder() {
        return new GitLabWebhookMergeRequestObjectAttributesMergeParamsBuilder();
    }

    public static GitLabWebhookMergeRequestObjectAttributesMergeParamsBuilder builder(final GitLabWebhookMergeRequestObjectAttributesMergeParams from) {
        return new GitLabWebhookMergeRequestObjectAttributesMergeParamsBuilder()
                .forceRemoveSourceBranch(from.forceRemoveSourceBranch());
    }

    public GitLabWebhookMergeRequestObjectAttributesMergeParamsBuilder forceRemoveSourceBranch(final GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch forceRemoveSourceBranch) {
        this.forceRemoveSourceBranch = forceRemoveSourceBranch;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesMergeParams build() {
        return new GitLabWebhookMergeRequestObjectAttributesMergeParams(forceRemoveSourceBranch);
    }
}
