package io.github.piotr_janczukowicz.gitlab.webhook.project;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventName;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabWebhookProjectEventBuilder {

    private GitLabWebhookEventName eventName;
    private Instant createdAt;
    private Instant updatedAt;
    private String name;
    private String path;
    private String pathWithNamespace;
    private Long projectId;
    private Long projectNamespaceId;
    private List<GitLabWebhookProjectOwner> owners;
    private String projectVisibility;

    private GitLabWebhookProjectEventBuilder() {}

    public static GitLabWebhookProjectEventBuilder builder() {
        return new GitLabWebhookProjectEventBuilder();
    }

    public static GitLabWebhookProjectEventBuilder builder(final GitLabWebhookProjectEvent from) {
        return new GitLabWebhookProjectEventBuilder()
                .eventName(from.eventName())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .name(from.name())
                .path(from.path())
                .pathWithNamespace(from.pathWithNamespace())
                .projectId(from.projectId())
                .projectNamespaceId(from.projectNamespaceId())
                .owners(from.owners())
                .projectVisibility(from.projectVisibility());
    }

    public GitLabWebhookProjectEventBuilder eventName(final GitLabWebhookEventName eventName) {
        this.eventName = eventName;
        return this;
    }

    public GitLabWebhookProjectEventBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookProjectEventBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWebhookProjectEventBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookProjectEventBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabWebhookProjectEventBuilder pathWithNamespace(final String pathWithNamespace) {
        this.pathWithNamespace = pathWithNamespace;
        return this;
    }

    public GitLabWebhookProjectEventBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWebhookProjectEventBuilder projectNamespaceId(final Long projectNamespaceId) {
        this.projectNamespaceId = projectNamespaceId;
        return this;
    }

    public GitLabWebhookProjectEventBuilder owners(final List<GitLabWebhookProjectOwner> owners) {
        this.owners = owners;
        return this;
    }

    public GitLabWebhookProjectEventBuilder projectVisibility(final String projectVisibility) {
        this.projectVisibility = projectVisibility;
        return this;
    }

    public GitLabWebhookProjectEvent build() {
        return new GitLabWebhookProjectEvent(eventName, createdAt, updatedAt, name, path, pathWithNamespace, projectId, projectNamespaceId, owners, projectVisibility);
    }
}
