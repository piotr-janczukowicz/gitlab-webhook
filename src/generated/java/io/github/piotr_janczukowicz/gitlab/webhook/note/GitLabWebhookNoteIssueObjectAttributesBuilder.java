package io.github.piotr_janczukowicz.gitlab.webhook.note;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookNoteableType;
import java.time.Instant;

@Generated
public final class GitLabWebhookNoteIssueObjectAttributesBuilder {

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

    private GitLabWebhookNoteIssueObjectAttributesBuilder() {}

    public static GitLabWebhookNoteIssueObjectAttributesBuilder builder() {
        return new GitLabWebhookNoteIssueObjectAttributesBuilder();
    }

    public static GitLabWebhookNoteIssueObjectAttributesBuilder builder(final GitLabWebhookNoteIssueObjectAttributes from) {
        return new GitLabWebhookNoteIssueObjectAttributesBuilder()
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

    public GitLabWebhookNoteIssueObjectAttributesBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookNoteIssueObjectAttributesBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabWebhookNoteIssueObjectAttributesBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitLabWebhookNoteIssueObjectAttributesBuilder noteableType(final GitLabWebhookNoteableType noteableType) {
        this.noteableType = noteableType;
        return this;
    }

    public GitLabWebhookNoteIssueObjectAttributesBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabWebhookNoteIssueObjectAttributesBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookNoteIssueObjectAttributesBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWebhookNoteIssueObjectAttributesBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWebhookNoteIssueObjectAttributesBuilder attachment(final String attachment) {
        this.attachment = attachment;
        return this;
    }

    public GitLabWebhookNoteIssueObjectAttributesBuilder lineCode(final String lineCode) {
        this.lineCode = lineCode;
        return this;
    }

    public GitLabWebhookNoteIssueObjectAttributesBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitLabWebhookNoteIssueObjectAttributesBuilder noteableId(final Long noteableId) {
        this.noteableId = noteableId;
        return this;
    }

    public GitLabWebhookNoteIssueObjectAttributesBuilder system(final Boolean system) {
        this.system = system;
        return this;
    }

    public GitLabWebhookNoteIssueObjectAttributesBuilder stDiff(final String stDiff) {
        this.stDiff = stDiff;
        return this;
    }

    public GitLabWebhookNoteIssueObjectAttributesBuilder action(final GitLabWebhookNoteAction action) {
        this.action = action;
        return this;
    }

    public GitLabWebhookNoteIssueObjectAttributesBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWebhookNoteIssueObjectAttributes build() {
        return new GitLabWebhookNoteIssueObjectAttributes(id, internal, note, noteableType, authorId, createdAt, updatedAt, projectId, attachment, lineCode, commitId, noteableId, system, stDiff, action, url);
    }
}
