package io.github.piotr_janczukowicz.gitlab.webhook.note;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabWebhookNoteSnippetBuilder {

    private Long id;
    private String title;
    private String description;
    private String content;
    private Long authorId;
    private Long projectId;
    private Instant createdAt;
    private Instant updatedAt;
    private String fileName;
    private String type;
    private Integer visibilityLevel;
    private String url;

    private GitLabWebhookNoteSnippetBuilder() {}

    public static GitLabWebhookNoteSnippetBuilder builder() {
        return new GitLabWebhookNoteSnippetBuilder();
    }

    public static GitLabWebhookNoteSnippetBuilder builder(final GitLabWebhookNoteSnippet from) {
        return new GitLabWebhookNoteSnippetBuilder()
                .id(from.id())
                .title(from.title())
                .description(from.description())
                .content(from.content())
                .authorId(from.authorId())
                .projectId(from.projectId())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .fileName(from.fileName())
                .type(from.type())
                .visibilityLevel(from.visibilityLevel())
                .url(from.url());
    }

    public GitLabWebhookNoteSnippetBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookNoteSnippetBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWebhookNoteSnippetBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWebhookNoteSnippetBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabWebhookNoteSnippetBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabWebhookNoteSnippetBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWebhookNoteSnippetBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookNoteSnippetBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWebhookNoteSnippetBuilder fileName(final String fileName) {
        this.fileName = fileName;
        return this;
    }

    public GitLabWebhookNoteSnippetBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabWebhookNoteSnippetBuilder visibilityLevel(final Integer visibilityLevel) {
        this.visibilityLevel = visibilityLevel;
        return this;
    }

    public GitLabWebhookNoteSnippetBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWebhookNoteSnippet build() {
        return new GitLabWebhookNoteSnippet(id, title, description, content, authorId, projectId, createdAt, updatedAt, fileName, type, visibilityLevel, url);
    }
}
