package io.github.piotr_janczukowicz.gitlab.webhook.resourcedeploytoken;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabWebhookResourceDeployTokenObjectAttributesBuilder {

    private Long id;
    private String name;
    private String username;
    private Instant expiresAt;
    private Instant createdAt;
    private Boolean revoked;
    private String deployTokenType;

    private GitLabWebhookResourceDeployTokenObjectAttributesBuilder() {}

    public static GitLabWebhookResourceDeployTokenObjectAttributesBuilder builder() {
        return new GitLabWebhookResourceDeployTokenObjectAttributesBuilder();
    }

    public static GitLabWebhookResourceDeployTokenObjectAttributesBuilder builder(final GitLabWebhookResourceDeployTokenObjectAttributes from) {
        return new GitLabWebhookResourceDeployTokenObjectAttributesBuilder()
                .id(from.id())
                .name(from.name())
                .username(from.username())
                .expiresAt(from.expiresAt())
                .createdAt(from.createdAt())
                .revoked(from.revoked())
                .deployTokenType(from.deployTokenType());
    }

    public GitLabWebhookResourceDeployTokenObjectAttributesBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookResourceDeployTokenObjectAttributesBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookResourceDeployTokenObjectAttributesBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabWebhookResourceDeployTokenObjectAttributesBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabWebhookResourceDeployTokenObjectAttributesBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookResourceDeployTokenObjectAttributesBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabWebhookResourceDeployTokenObjectAttributesBuilder deployTokenType(final String deployTokenType) {
        this.deployTokenType = deployTokenType;
        return this;
    }

    public GitLabWebhookResourceDeployTokenObjectAttributes build() {
        return new GitLabWebhookResourceDeployTokenObjectAttributes(id, name, username, expiresAt, createdAt, revoked, deployTokenType);
    }
}
