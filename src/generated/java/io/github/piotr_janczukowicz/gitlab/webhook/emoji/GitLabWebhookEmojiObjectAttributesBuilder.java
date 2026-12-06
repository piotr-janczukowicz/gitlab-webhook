package io.github.piotr_janczukowicz.gitlab.webhook.emoji;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabWebhookEmojiObjectAttributesBuilder {

    private Long userId;
    private Instant createdAt;
    private Long id;
    private String name;
    private String awardableType;
    private Long awardableId;
    private Instant updatedAt;
    private GitLabWebhookEmojiObjectAttributesAction action;
    private String awardedOnUrl;

    private GitLabWebhookEmojiObjectAttributesBuilder() {}

    public static GitLabWebhookEmojiObjectAttributesBuilder builder() {
        return new GitLabWebhookEmojiObjectAttributesBuilder();
    }

    public static GitLabWebhookEmojiObjectAttributesBuilder builder(final GitLabWebhookEmojiObjectAttributes from) {
        return new GitLabWebhookEmojiObjectAttributesBuilder()
                .userId(from.userId())
                .createdAt(from.createdAt())
                .id(from.id())
                .name(from.name())
                .awardableType(from.awardableType())
                .awardableId(from.awardableId())
                .updatedAt(from.updatedAt())
                .action(from.action())
                .awardedOnUrl(from.awardedOnUrl());
    }

    public GitLabWebhookEmojiObjectAttributesBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabWebhookEmojiObjectAttributesBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookEmojiObjectAttributesBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookEmojiObjectAttributesBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookEmojiObjectAttributesBuilder awardableType(final String awardableType) {
        this.awardableType = awardableType;
        return this;
    }

    public GitLabWebhookEmojiObjectAttributesBuilder awardableId(final Long awardableId) {
        this.awardableId = awardableId;
        return this;
    }

    public GitLabWebhookEmojiObjectAttributesBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWebhookEmojiObjectAttributesBuilder action(final GitLabWebhookEmojiObjectAttributesAction action) {
        this.action = action;
        return this;
    }

    public GitLabWebhookEmojiObjectAttributesBuilder awardedOnUrl(final String awardedOnUrl) {
        this.awardedOnUrl = awardedOnUrl;
        return this;
    }

    public GitLabWebhookEmojiObjectAttributes build() {
        return new GitLabWebhookEmojiObjectAttributes(userId, createdAt, id, name, awardableType, awardableId, updatedAt, action, awardedOnUrl);
    }
}
