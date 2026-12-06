package io.github.piotr_janczukowicz.gitlab.webhook.note;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookNoteableType;
import java.time.Instant;

@Generated
public final class GitLabWebhookNoteSnippetObjectAttributesBuilder {

    private Long id;
    private Boolean internal;
    private String note;
    private GitLabWebhookNoteableType noteableType;
    private Long authorId;
    private Instant createdAt;
    private Instant updatedAt;
    private Long projectId;
    private String attachment;
    private String lineCode;
    private String commitId;
    private Long noteableId;
    private Boolean system;
    private String stDiff;
    private GitLabWebhookNoteAction action;
    private String url;

    private GitLabWebhookNoteSnippetObjectAttributesBuilder() {}

    public static GitLabWebhookNoteSnippetObjectAttributesBuilder builder() {
        return new GitLabWebhookNoteSnippetObjectAttributesBuilder();
    }

    public static GitLabWebhookNoteSnippetObjectAttributesBuilder builder(final GitLabWebhookNoteSnippetObjectAttributes from) {
        return new GitLabWebhookNoteSnippetObjectAttributesBuilder()
                .id(from.id())
                .internal(from.internal())
                .note(from.note())
                .noteableType(from.noteableType())
                .authorId(from.authorId())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .projectId(from.projectId())
                .attachment(from.attachment())
                .lineCode(from.lineCode())
                .commitId(from.commitId())
                .noteableId(from.noteableId())
                .system(from.system())
                .stDiff(from.stDiff())
                .action(from.action())
                .url(from.url());
    }

    public GitLabWebhookNoteSnippetObjectAttributesBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookNoteSnippetObjectAttributesBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabWebhookNoteSnippetObjectAttributesBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitLabWebhookNoteSnippetObjectAttributesBuilder noteableType(final GitLabWebhookNoteableType noteableType) {
        this.noteableType = noteableType;
        return this;
    }

    public GitLabWebhookNoteSnippetObjectAttributesBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabWebhookNoteSnippetObjectAttributesBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookNoteSnippetObjectAttributesBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWebhookNoteSnippetObjectAttributesBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWebhookNoteSnippetObjectAttributesBuilder attachment(final String attachment) {
        this.attachment = attachment;
        return this;
    }

    public GitLabWebhookNoteSnippetObjectAttributesBuilder lineCode(final String lineCode) {
        this.lineCode = lineCode;
        return this;
    }

    public GitLabWebhookNoteSnippetObjectAttributesBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitLabWebhookNoteSnippetObjectAttributesBuilder noteableId(final Long noteableId) {
        this.noteableId = noteableId;
        return this;
    }

    public GitLabWebhookNoteSnippetObjectAttributesBuilder system(final Boolean system) {
        this.system = system;
        return this;
    }

    public GitLabWebhookNoteSnippetObjectAttributesBuilder stDiff(final String stDiff) {
        this.stDiff = stDiff;
        return this;
    }

    public GitLabWebhookNoteSnippetObjectAttributesBuilder action(final GitLabWebhookNoteAction action) {
        this.action = action;
        return this;
    }

    public GitLabWebhookNoteSnippetObjectAttributesBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWebhookNoteSnippetObjectAttributes build() {
        return new GitLabWebhookNoteSnippetObjectAttributes(id, internal, note, noteableType, authorId, createdAt, updatedAt, projectId, attachment, lineCode, commitId, noteableId, system, stDiff, action, url);
    }
}
