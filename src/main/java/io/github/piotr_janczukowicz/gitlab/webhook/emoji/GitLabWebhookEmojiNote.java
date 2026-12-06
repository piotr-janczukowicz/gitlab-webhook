package io.github.piotr_janczukowicz.gitlab.webhook.emoji;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookNoteableType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookEmojiNote(
        @Nullable String attachment,
        @Nullable Long authorId,
        @Nullable GitLabWebhookDiffPosition changePosition,
        @Nullable String commitId,
        @Nullable Instant createdAt,
        @Nullable String discussionId,
        @Nullable Long id,
        @Nullable String lineCode,
        @Nullable String note,
        @Nullable Long noteableId,
        @Nullable GitLabWebhookNoteableType noteableType,
        @Nullable GitLabWebhookDiffPosition originalPosition,
        @Nullable GitLabWebhookDiffPosition position,
        @Nullable Long projectId,
        @Nullable Instant resolvedAt,
        @Nullable Long resolvedById,
        @Nullable Boolean resolvedByPush,
        @Nullable String stDiff,
        @Nullable Boolean system,
        @Nullable String type,
        @Nullable Instant updatedAt,
        @Nullable Long updatedById,
        @Nullable String description,
        @Nullable String url) {}
