package io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookCommit;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookLabel;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookMergeRequestObjectAttributes(
        @Nullable Long authorId,
        @Nullable Instant createdAt,
        @Nullable String description,
        @Nullable Boolean draft,
        @Nullable Long headPipelineId,
        @Nullable Long id,
        @Nullable Integer iid,
        @Nullable Instant lastEditedAt,
        @Nullable Long lastEditedById,
        @Nullable String mergeCommitSha,
        @Nullable Instant mergedAt,
        @Nullable String mergeError,
        @Nullable GitLabWebhookMergeRequestObjectAttributesMergeParams mergeParams,
        @Nullable String mergeStatus,
        @Nullable Long mergeUserId,
        @Nullable Boolean mergeWhenPipelineSucceeds,
        @Nullable Long milestoneId,
        @Nullable String sourceBranch,
        @Nullable Long sourceProjectId,
        @Nullable String squashCommitSha,
        @Nullable Long stateId,
        @Nullable String targetBranch,
        @Nullable Boolean targetBranchProtected,
        @Nullable Long targetProjectId,
        @Nullable Integer timeEstimate,
        @Nullable String title,
        @Nullable Instant updatedAt,
        @Nullable Long updatedById,
        @Nullable Instant preparedAt,
        @Nullable List<Long> assigneeIds,
        @Nullable Boolean blockingDiscussionsResolved,
        @Nullable String detailedMergeStatus,
        @Nullable Boolean firstContribution,
        @Nullable String humanTimeChange,
        @Nullable String humanTimeEstimate,
        @Nullable String humanTotalTimeSpent,
        @Nullable List<GitLabWebhookLabel> labels,
        @Nullable GitLabWebhookCommit lastCommit,
        @Nullable List<Long> reviewerIds,
        @Nullable GitLabWebhookProject source,
        @Nullable String state,
        @Nullable Boolean system,
        @Nullable GitLabWebhookProject target,
        @Nullable Integer timeChange,
        @Nullable Integer totalTimeSpent,
        @Nullable String url,
        @Nullable List<GitLabWebhookMergeRequestObjectAttributesApprovalRule> approvalRules,
        @Nullable Integer addedLines,
        @Nullable Integer deletedLines,
        @Nullable Integer changedLines,
        @Nullable Integer fileCount,
        @Nullable GitLabWebhookMergeRequestObjectAttributesAction action,
        @Nullable Instant actionedAt) {}
