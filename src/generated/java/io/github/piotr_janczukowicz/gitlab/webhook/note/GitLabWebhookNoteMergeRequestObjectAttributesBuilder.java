package io.github.piotr_janczukowicz.gitlab.webhook.note;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookNoteableType;
import java.time.Instant;

@Generated
public final class GitLabWebhookNoteMergeRequestObjectAttributesBuilder {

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

    private GitLabWebhookNoteMergeRequestObjectAttributesBuilder() {}

    public static GitLabWebhookNoteMergeRequestObjectAttributesBuilder builder() {
        return new GitLabWebhookNoteMergeRequestObjectAttributesBuilder();
    }

    public static GitLabWebhookNoteMergeRequestObjectAttributesBuilder builder(final GitLabWebhookNoteMergeRequestObjectAttributes from) {
        return new GitLabWebhookNoteMergeRequestObjectAttributesBuilder()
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

    public GitLabWebhookNoteMergeRequestObjectAttributesBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookNoteMergeRequestObjectAttributesBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabWebhookNoteMergeRequestObjectAttributesBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitLabWebhookNoteMergeRequestObjectAttributesBuilder noteableType(final GitLabWebhookNoteableType noteableType) {
        this.noteableType = noteableType;
        return this;
    }

    public GitLabWebhookNoteMergeRequestObjectAttributesBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabWebhookNoteMergeRequestObjectAttributesBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookNoteMergeRequestObjectAttributesBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWebhookNoteMergeRequestObjectAttributesBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWebhookNoteMergeRequestObjectAttributesBuilder attachment(final String attachment) {
        this.attachment = attachment;
        return this;
    }

    public GitLabWebhookNoteMergeRequestObjectAttributesBuilder lineCode(final String lineCode) {
        this.lineCode = lineCode;
        return this;
    }

    public GitLabWebhookNoteMergeRequestObjectAttributesBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitLabWebhookNoteMergeRequestObjectAttributesBuilder noteableId(final Long noteableId) {
        this.noteableId = noteableId;
        return this;
    }

    public GitLabWebhookNoteMergeRequestObjectAttributesBuilder system(final Boolean system) {
        this.system = system;
        return this;
    }

    public GitLabWebhookNoteMergeRequestObjectAttributesBuilder stDiff(final String stDiff) {
        this.stDiff = stDiff;
        return this;
    }

    public GitLabWebhookNoteMergeRequestObjectAttributesBuilder action(final GitLabWebhookNoteAction action) {
        this.action = action;
        return this;
    }

    public GitLabWebhookNoteMergeRequestObjectAttributesBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWebhookNoteMergeRequestObjectAttributes build() {
        return new GitLabWebhookNoteMergeRequestObjectAttributes(id, internal, note, noteableType, authorId, createdAt, updatedAt, projectId, attachment, lineCode, commitId, noteableId, system, stDiff, action, url);
    }
}
