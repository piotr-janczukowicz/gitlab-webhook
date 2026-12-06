package io.github.piotr_janczukowicz.gitlab.webhook.note;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookLabel;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookNoteIssue(
        @Nullable Long id,
        @Nullable String title,
        @Nullable List<@Nullable Long> assigneeIds,
        @Nullable Long assigneeId,
        @Nullable Long authorId,
        @Nullable Long projectId,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Integer position,
        @Nullable String branchName,
        @Nullable String description,
        @Nullable Long milestoneId,
        @Nullable String state,
        @Nullable Integer iid,
        @Nullable List<GitLabWebhookLabel> labels) {}
