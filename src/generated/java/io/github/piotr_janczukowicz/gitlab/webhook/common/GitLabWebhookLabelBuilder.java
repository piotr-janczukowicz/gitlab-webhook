package io.github.piotr_janczukowicz.gitlab.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabWebhookLabelBuilder {

    private Long id;
    private String title;
    private String color;
    private Long projectId;
    private Instant createdAt;
    private Instant updatedAt;
    private Boolean template;
    private String description;
    private String type;
    private Long groupId;

    private GitLabWebhookLabelBuilder() {}

    public static GitLabWebhookLabelBuilder builder() {
        return new GitLabWebhookLabelBuilder();
    }

    public static GitLabWebhookLabelBuilder builder(final GitLabWebhookLabel from) {
        return new GitLabWebhookLabelBuilder()
                .id(from.id())
                .title(from.title())
                .color(from.color())
                .projectId(from.projectId())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .template(from.template())
                .description(from.description())
                .type(from.type())
                .groupId(from.groupId());
    }

    public GitLabWebhookLabelBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookLabelBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWebhookLabelBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabWebhookLabelBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWebhookLabelBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookLabelBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWebhookLabelBuilder template(final Boolean template) {
        this.template = template;
        return this;
    }

    public GitLabWebhookLabelBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWebhookLabelBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabWebhookLabelBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabWebhookLabel build() {
        return new GitLabWebhookLabel(id, title, color, projectId, createdAt, updatedAt, template, description, type, groupId);
    }
}
