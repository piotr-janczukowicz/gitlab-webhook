package io.github.piotr_janczukowicz.gitlab.webhook.issue;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookLabel;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookIssueObjectAttributes(
        @Nullable Long id,
        @Nullable String title,
        @Nullable List<Long> assigneeIds,
        @Nullable Long assigneeId,
        @Nullable Long authorId,
        @Nullable Long projectId,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Long updatedById,
        @Nullable Instant lastEditedAt,
        @Nullable Long lastEditedById,
        @Nullable Integer relativePosition,
        @Nullable String description,
        @Nullable Long milestoneId,
        @Nullable Long stateId,
        @Nullable Boolean confidential,
        @Nullable Boolean discussionLocked,
        @Nullable LocalDate dueDate,
        @Nullable LocalDate startDate,
        @Nullable Long movedToId,
        @Nullable Long duplicatedToId,
        @Nullable Integer timeEstimate,
        @Nullable Integer totalTimeSpent,
        @Nullable Integer timeChange,
        @Nullable String humanTotalTimeSpent,
        @Nullable String humanTimeEstimate,
        @Nullable String humanTimeChange,
        @Nullable Integer weight,
        @Nullable String healthStatus,
        @Nullable String type,
        @Nullable Integer iid,
        @Nullable String url,
        @Nullable String state,
        @Nullable GitLabWebhookIssueObjectAttributesAction action,
        @Nullable String severity,
        @Nullable String escalationStatus,
        @Nullable GitLabWebhookIssueObjectAttributesEscalationPolicy escalationPolicy,
        @Nullable List<GitLabWebhookLabel> labels) {}
