package io.github.piotr_janczukowicz.gitlab.webhook.member;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventName;
import java.time.Instant;

@Generated
public final class GitLabWebhookMemberEventBuilder {

    private Instant createdAt;
    private Instant updatedAt;
    private String groupName;
    private String groupPath;
    private Long groupId;
    private String userUsername;
    private String userName;
    private String userEmail;
    private Long userId;
    private String groupAccess;
    private String groupPlan;
    private Instant expiresAt;
    private GitLabWebhookEventName eventName;

    private GitLabWebhookMemberEventBuilder() {}

    public static GitLabWebhookMemberEventBuilder builder() {
        return new GitLabWebhookMemberEventBuilder();
    }

    public static GitLabWebhookMemberEventBuilder builder(final GitLabWebhookMemberEvent from) {
        return new GitLabWebhookMemberEventBuilder()
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .groupName(from.groupName())
                .groupPath(from.groupPath())
                .groupId(from.groupId())
                .userUsername(from.userUsername())
                .userName(from.userName())
                .userEmail(from.userEmail())
                .userId(from.userId())
                .groupAccess(from.groupAccess())
                .groupPlan(from.groupPlan())
                .expiresAt(from.expiresAt())
                .eventName(from.eventName());
    }

    public GitLabWebhookMemberEventBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookMemberEventBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWebhookMemberEventBuilder groupName(final String groupName) {
        this.groupName = groupName;
        return this;
    }

    public GitLabWebhookMemberEventBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabWebhookMemberEventBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabWebhookMemberEventBuilder userUsername(final String userUsername) {
        this.userUsername = userUsername;
        return this;
    }

    public GitLabWebhookMemberEventBuilder userName(final String userName) {
        this.userName = userName;
        return this;
    }

    public GitLabWebhookMemberEventBuilder userEmail(final String userEmail) {
        this.userEmail = userEmail;
        return this;
    }

    public GitLabWebhookMemberEventBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabWebhookMemberEventBuilder groupAccess(final String groupAccess) {
        this.groupAccess = groupAccess;
        return this;
    }

    public GitLabWebhookMemberEventBuilder groupPlan(final String groupPlan) {
        this.groupPlan = groupPlan;
        return this;
    }

    public GitLabWebhookMemberEventBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabWebhookMemberEventBuilder eventName(final GitLabWebhookEventName eventName) {
        this.eventName = eventName;
        return this;
    }

    public GitLabWebhookMemberEvent build() {
        return new GitLabWebhookMemberEvent(createdAt, updatedAt, groupName, groupPath, groupId, userUsername, userName, userEmail, userId, groupAccess, groupPlan, expiresAt, eventName);
    }
}
