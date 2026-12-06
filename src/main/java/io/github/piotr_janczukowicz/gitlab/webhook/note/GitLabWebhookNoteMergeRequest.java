package io.github.piotr_janczukowicz.gitlab.webhook.note;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookCommit;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookLabel;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookNoteMergeRequest(
        @Nullable Long id,
        @Nullable String targetBranch,
        @Nullable String sourceBranch,
        @Nullable Long sourceProjectId,
        @Nullable Long authorId,
        @Nullable Long assigneeId,
        @Nullable String title,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Long milestoneId,
        @Nullable String state,
        @Nullable String mergeStatus,
        @Nullable Long targetProjectId,
        @Nullable Integer iid,
        @Nullable String description,
        @Nullable Integer position,
        @Nullable List<GitLabWebhookLabel> labels,
        @Nullable GitLabWebhookProject source,
        @Nullable GitLabWebhookProject target,
        @Nullable GitLabWebhookCommit lastCommit,
        @Nullable Boolean workInProgress,
        @Nullable Boolean draft,
        @Nullable GitLabWebhookUser assignee,
        @Nullable String detailedMergeStatus) {}
