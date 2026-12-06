package io.github.piotr_janczukowicz.gitlab.webhook.emoji;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookLabel;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookEmojiIssue(
        @Nullable Long authorId,
        @Nullable Instant closedAt,
        @Nullable Boolean confidential,
        @Nullable Instant createdAt,
        @Nullable String description,
        @Nullable Boolean discussionLocked,
        @Nullable LocalDate dueDate,
        @Nullable Long id,
        @Nullable Integer iid,
        @Nullable Instant lastEditedAt,
        @Nullable Long lastEditedById,
        @Nullable Long milestoneId,
        @Nullable Long movedToId,
        @Nullable Long duplicatedToId,
        @Nullable Long projectId,
        @Nullable Integer relativePosition,
        @Nullable Long stateId,
        @Nullable Integer timeEstimate,
        @Nullable String title,
        @Nullable Instant updatedAt,
        @Nullable Long updatedById,
        @Nullable Integer weight,
        @Nullable String healthStatus,
        @Nullable String url,
        @Nullable Integer totalTimeSpent,
        @Nullable Integer timeChange,
        @Nullable String humanTotalTimeSpent,
        @Nullable String humanTimeChange,
        @Nullable String humanTimeEstimate,
        @Nullable List<Long> assigneeIds,
        @Nullable Long assigneeId,
        @Nullable List<GitLabWebhookLabel> labels,
        @Nullable String state,
        @Nullable String severity) {}
