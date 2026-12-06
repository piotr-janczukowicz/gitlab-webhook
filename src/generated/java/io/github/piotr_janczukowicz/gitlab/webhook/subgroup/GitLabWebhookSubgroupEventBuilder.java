package io.github.piotr_janczukowicz.gitlab.webhook.subgroup;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventName;
import java.time.Instant;

@Generated
public final class GitLabWebhookSubgroupEventBuilder {

    private Instant createdAt;
    private Instant updatedAt;
    private GitLabWebhookEventName eventName;
    private String name;
    private String path;
    private String fullPath;
    private Long groupId;
    private Long parentGroupId;
    private String parentName;
    private String parentPath;
    private String parentFullPath;

    private GitLabWebhookSubgroupEventBuilder() {}

    public static GitLabWebhookSubgroupEventBuilder builder() {
        return new GitLabWebhookSubgroupEventBuilder();
    }

    public static GitLabWebhookSubgroupEventBuilder builder(final GitLabWebhookSubgroupEvent from) {
        return new GitLabWebhookSubgroupEventBuilder()
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .eventName(from.eventName())
                .name(from.name())
                .path(from.path())
                .fullPath(from.fullPath())
                .groupId(from.groupId())
                .parentGroupId(from.parentGroupId())
                .parentName(from.parentName())
                .parentPath(from.parentPath())
                .parentFullPath(from.parentFullPath());
    }

    public GitLabWebhookSubgroupEventBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookSubgroupEventBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWebhookSubgroupEventBuilder eventName(final GitLabWebhookEventName eventName) {
        this.eventName = eventName;
        return this;
    }

    public GitLabWebhookSubgroupEventBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookSubgroupEventBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabWebhookSubgroupEventBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabWebhookSubgroupEventBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabWebhookSubgroupEventBuilder parentGroupId(final Long parentGroupId) {
        this.parentGroupId = parentGroupId;
        return this;
    }

    public GitLabWebhookSubgroupEventBuilder parentName(final String parentName) {
        this.parentName = parentName;
        return this;
    }

    public GitLabWebhookSubgroupEventBuilder parentPath(final String parentPath) {
        this.parentPath = parentPath;
        return this;
    }

    public GitLabWebhookSubgroupEventBuilder parentFullPath(final String parentFullPath) {
        this.parentFullPath = parentFullPath;
        return this;
    }

    public GitLabWebhookSubgroupEvent build() {
        return new GitLabWebhookSubgroupEvent(createdAt, updatedAt, eventName, name, path, fullPath, groupId, parentGroupId, parentName, parentPath, parentFullPath);
    }
}
