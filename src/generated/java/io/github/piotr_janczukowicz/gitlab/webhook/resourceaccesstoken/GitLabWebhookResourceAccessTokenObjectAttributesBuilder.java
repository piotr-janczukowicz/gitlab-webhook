package io.github.piotr_janczukowicz.gitlab.webhook.resourceaccesstoken;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabWebhookResourceAccessTokenObjectAttributesBuilder {

    private Long userId;
    private Instant createdAt;
    private Long id;
    private String name;
    private LocalDate expiresAt;
    private Instant lastUsedAt;

    private GitLabWebhookResourceAccessTokenObjectAttributesBuilder() {}

    public static GitLabWebhookResourceAccessTokenObjectAttributesBuilder builder() {
        return new GitLabWebhookResourceAccessTokenObjectAttributesBuilder();
    }

    public static GitLabWebhookResourceAccessTokenObjectAttributesBuilder builder(final GitLabWebhookResourceAccessTokenObjectAttributes from) {
        return new GitLabWebhookResourceAccessTokenObjectAttributesBuilder()
                .userId(from.userId())
                .createdAt(from.createdAt())
                .id(from.id())
                .name(from.name())
                .expiresAt(from.expiresAt())
                .lastUsedAt(from.lastUsedAt());
    }

    public GitLabWebhookResourceAccessTokenObjectAttributesBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabWebhookResourceAccessTokenObjectAttributesBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookResourceAccessTokenObjectAttributesBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookResourceAccessTokenObjectAttributesBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookResourceAccessTokenObjectAttributesBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabWebhookResourceAccessTokenObjectAttributesBuilder lastUsedAt(final Instant lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
        return this;
    }

    public GitLabWebhookResourceAccessTokenObjectAttributes build() {
        return new GitLabWebhookResourceAccessTokenObjectAttributes(userId, createdAt, id, name, expiresAt, lastUsedAt);
    }
}
