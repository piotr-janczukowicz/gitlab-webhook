package io.github.piotr_janczukowicz.gitlab.webhook.emoji;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookNoteableType;
import java.time.Instant;

@Generated
public final class GitLabWebhookEmojiNoteBuilder {

    private String attachment;
    private Long authorId;
    private GitLabWebhookDiffPosition changePosition;
    private String commitId;
    private Instant createdAt;
    private String discussionId;
    private Long id;
    private String lineCode;
    private String note;
    private Long noteableId;
    private GitLabWebhookNoteableType noteableType;
    private GitLabWebhookDiffPosition originalPosition;
    private GitLabWebhookDiffPosition position;
    private Long projectId;
    private Instant resolvedAt;
    private Long resolvedById;
    private Boolean resolvedByPush;
    private String stDiff;
    private Boolean system;
    private String type;
    private Instant updatedAt;
    private Long updatedById;
    private String description;
    private String url;

    private GitLabWebhookEmojiNoteBuilder() {}

    public static GitLabWebhookEmojiNoteBuilder builder() {
        return new GitLabWebhookEmojiNoteBuilder();
    }

    public static GitLabWebhookEmojiNoteBuilder builder(final GitLabWebhookEmojiNote from) {
        return new GitLabWebhookEmojiNoteBuilder()
                .attachment(from.attachment())
                .authorId(from.authorId())
                .changePosition(from.changePosition())
                .commitId(from.commitId())
                .createdAt(from.createdAt())
                .discussionId(from.discussionId())
                .id(from.id())
                .lineCode(from.lineCode())
                .note(from.note())
                .noteableId(from.noteableId())
                .noteableType(from.noteableType())
                .originalPosition(from.originalPosition())
                .position(from.position())
                .projectId(from.projectId())
                .resolvedAt(from.resolvedAt())
                .resolvedById(from.resolvedById())
                .resolvedByPush(from.resolvedByPush())
                .stDiff(from.stDiff())
                .system(from.system())
                .type(from.type())
                .updatedAt(from.updatedAt())
                .updatedById(from.updatedById())
                .description(from.description())
                .url(from.url());
    }

    public GitLabWebhookEmojiNoteBuilder attachment(final String attachment) {
        this.attachment = attachment;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder changePosition(final GitLabWebhookDiffPosition changePosition) {
        this.changePosition = changePosition;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder discussionId(final String discussionId) {
        this.discussionId = discussionId;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder lineCode(final String lineCode) {
        this.lineCode = lineCode;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder noteableId(final Long noteableId) {
        this.noteableId = noteableId;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder noteableType(final GitLabWebhookNoteableType noteableType) {
        this.noteableType = noteableType;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder originalPosition(final GitLabWebhookDiffPosition originalPosition) {
        this.originalPosition = originalPosition;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder position(final GitLabWebhookDiffPosition position) {
        this.position = position;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder resolvedAt(final Instant resolvedAt) {
        this.resolvedAt = resolvedAt;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder resolvedById(final Long resolvedById) {
        this.resolvedById = resolvedById;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder resolvedByPush(final Boolean resolvedByPush) {
        this.resolvedByPush = resolvedByPush;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder stDiff(final String stDiff) {
        this.stDiff = stDiff;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder system(final Boolean system) {
        this.system = system;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder updatedById(final Long updatedById) {
        this.updatedById = updatedById;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWebhookEmojiNoteBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWebhookEmojiNote build() {
        return new GitLabWebhookEmojiNote(attachment, authorId, changePosition, commitId, createdAt, discussionId, id, lineCode, note, noteableId, noteableType, originalPosition, position, projectId, resolvedAt, resolvedById, resolvedByPush, stDiff, system, type, updatedAt, updatedById, description, url);
    }
}
