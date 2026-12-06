package io.github.piotr_janczukowicz.gitlab.webhook.note;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookNoteableType;
import java.time.Instant;

@Generated
public final class GitLabWebhookNoteCommitObjectAttributesBuilder {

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
    private GitLabWebhookNoteCommitObjectAttributesStDiff stDiff;
    private GitLabWebhookNoteAction action;
    private String url;

    private GitLabWebhookNoteCommitObjectAttributesBuilder() {}

    public static GitLabWebhookNoteCommitObjectAttributesBuilder builder() {
        return new GitLabWebhookNoteCommitObjectAttributesBuilder();
    }

    public static GitLabWebhookNoteCommitObjectAttributesBuilder builder(final GitLabWebhookNoteCommitObjectAttributes from) {
        return new GitLabWebhookNoteCommitObjectAttributesBuilder()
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

    public GitLabWebhookNoteCommitObjectAttributesBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesBuilder noteableType(final GitLabWebhookNoteableType noteableType) {
        this.noteableType = noteableType;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesBuilder attachment(final String attachment) {
        this.attachment = attachment;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesBuilder lineCode(final String lineCode) {
        this.lineCode = lineCode;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesBuilder noteableId(final Long noteableId) {
        this.noteableId = noteableId;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesBuilder system(final Boolean system) {
        this.system = system;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesBuilder stDiff(final GitLabWebhookNoteCommitObjectAttributesStDiff stDiff) {
        this.stDiff = stDiff;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesBuilder action(final GitLabWebhookNoteAction action) {
        this.action = action;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributes build() {
        return new GitLabWebhookNoteCommitObjectAttributes(id, internal, note, noteableType, authorId, createdAt, updatedAt, projectId, attachment, lineCode, commitId, noteableId, system, stDiff, action, url);
    }
}
