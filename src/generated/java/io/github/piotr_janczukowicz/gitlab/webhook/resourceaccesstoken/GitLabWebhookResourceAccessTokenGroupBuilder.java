package io.github.piotr_janczukowicz.gitlab.webhook.resourceaccesstoken;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookResourceAccessTokenGroupBuilder {

    private String groupName;
    private String groupPath;
    private Long groupId;
    private String fullPath;

    private GitLabWebhookResourceAccessTokenGroupBuilder() {}

    public static GitLabWebhookResourceAccessTokenGroupBuilder builder() {
        return new GitLabWebhookResourceAccessTokenGroupBuilder();
    }

    public static GitLabWebhookResourceAccessTokenGroupBuilder builder(final GitLabWebhookResourceAccessTokenGroup from) {
        return new GitLabWebhookResourceAccessTokenGroupBuilder()
                .groupName(from.groupName())
                .groupPath(from.groupPath())
                .groupId(from.groupId())
                .fullPath(from.fullPath());
    }

    public GitLabWebhookResourceAccessTokenGroupBuilder groupName(final String groupName) {
        this.groupName = groupName;
        return this;
    }

    public GitLabWebhookResourceAccessTokenGroupBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabWebhookResourceAccessTokenGroupBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabWebhookResourceAccessTokenGroupBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabWebhookResourceAccessTokenGroup build() {
        return new GitLabWebhookResourceAccessTokenGroup(groupName, groupPath, groupId, fullPath);
    }
}
