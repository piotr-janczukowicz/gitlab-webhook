package io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;

import io.github.piotr_janczukowicz.gitlab.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import java.time.Instant;
import java.util.List;

final class MergeRequestCatalogFixtures {

    private MergeRequestCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitLabWebhookMergeRequestChanges webhookMergeRequestChanges() {
        return GitLabWebhookMergeRequestChangesBuilder.builder()
                .mergeStatus(webhookMergeRequestChangesMergeStatus())
                .updatedAt(webhookMergeRequestChangesUpdatedAt())
                .preparedAt(webhookMergeRequestChangesPreparedAt())
                .build();
    }

    static GitLabWebhookMergeRequestChangesMergeStatus webhookMergeRequestChangesMergeStatus() {
        return GitLabWebhookMergeRequestChangesMergeStatusBuilder.builder()
                .previous("previous")
                .current("current")
                .build();
    }

    static GitLabWebhookMergeRequestChangesPreparedAt webhookMergeRequestChangesPreparedAt() {
        return GitLabWebhookMergeRequestChangesPreparedAtBuilder.builder()
                .previous(Instant.parse("2026-01-01T00:00:00Z"))
                .current(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitLabWebhookMergeRequestChangesUpdatedAt webhookMergeRequestChangesUpdatedAt() {
        return GitLabWebhookMergeRequestChangesUpdatedAtBuilder.builder()
                .previous(Instant.parse("2026-01-01T00:00:00Z"))
                .current(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitLabWebhookMergeRequestEvent webhookMergeRequestEvent() {
        return GitLabWebhookMergeRequestEventBuilder.builder()
                .objectKind(GitLabWebhookObjectKind.PUSH)
                .eventType(GitLabWebhookEventType.ISSUE)
                .user(CommonCatalogFixtures.webhookUser())
                .project(CommonCatalogFixtures.webhookProject())
                .objectAttributes(webhookMergeRequestObjectAttributes())
                .labels(List.of(CommonCatalogFixtures.webhookLabel()))
                .changes(webhookMergeRequestChanges())
                .assignees(List.of(CommonCatalogFixtures.webhookUser()))
                .reviewers(List.of(CommonCatalogFixtures.webhookUser()))
                .build();
    }

    static GitLabWebhookMergeRequestObjectAttributes webhookMergeRequestObjectAttributes() {
        return GitLabWebhookMergeRequestObjectAttributesBuilder.builder()
                .authorId(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .draft(true)
                .headPipelineId(3_000_000_000L)
                .id(3_000_000_000L)
                .iid(1)
                .lastEditedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastEditedById(3_000_000_000L)
                .mergeCommitSha("merge_commit_sha")
                .mergedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .mergeError("merge_error")
                .mergeParams(webhookMergeRequestObjectAttributesMergeParams())
                .mergeStatus("merge_status")
                .mergeUserId(3_000_000_000L)
                .mergeWhenPipelineSucceeds(true)
                .milestoneId(3_000_000_000L)
                .sourceBranch("source_branch")
                .sourceProjectId(3_000_000_000L)
                .squashCommitSha("squash_commit_sha")
                .stateId(3_000_000_000L)
                .targetBranch("target_branch")
                .targetBranchProtected(true)
                .targetProjectId(3_000_000_000L)
                .timeEstimate(1)
                .title("title")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedById(3_000_000_000L)
                .preparedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .assigneeIds(List.of(3_000_000_000L))
                .blockingDiscussionsResolved(true)
                .detailedMergeStatus("detailed_merge_status")
                .firstContribution(true)
                .humanTimeChange("human_time_change")
                .humanTimeEstimate("human_time_estimate")
                .humanTotalTimeSpent("human_total_time_spent")
                .labels(List.of(CommonCatalogFixtures.webhookLabel()))
                .lastCommit(CommonCatalogFixtures.webhookCommit())
                .reviewerIds(List.of(3_000_000_000L))
                .source(CommonCatalogFixtures.webhookProject())
                .state("state")
                .system(true)
                .target(CommonCatalogFixtures.webhookProject())
                .timeChange(1)
                .totalTimeSpent(1)
                .url("url")
                .approvalRules(List.of(webhookMergeRequestObjectAttributesApprovalRule()))
                .addedLines(1)
                .deletedLines(1)
                .changedLines(1)
                .fileCount(1)
                .action(GitLabWebhookMergeRequestObjectAttributesAction.OPEN)
                .actionedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitLabWebhookMergeRequestObjectAttributesApprovalRule webhookMergeRequestObjectAttributesApprovalRule() {
        return GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder.builder()
                .id(3_000_000_000L)
                .approvalsRequired(1)
                .name("name")
                .ruleType("rule_type")
                .reportType("report_type")
                .mergeRequestId(3_000_000_000L)
                .section("section")
                .modifiedFromProjectRule(true)
                .orchestrationPolicyIdx(1)
                .vulnerabilitiesAllowed(1)
                .scanners(List.of("scanner"))
                .severityLevels(List.of("severity_level"))
                .vulnerabilityStates(List.of("vulnerability_state"))
                .securityOrchestrationPolicyConfigurationId(3_000_000_000L)
                .scanResultPolicyId(3_000_000_000L)
                .applicablePostMerge(true)
                .projectId(3_000_000_000L)
                .approvalPolicyRuleId(3_000_000_000L)
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitLabWebhookMergeRequestObjectAttributesMergeParams webhookMergeRequestObjectAttributesMergeParams() {
        return GitLabWebhookMergeRequestObjectAttributesMergeParamsBuilder.builder()
                .forceRemoveSourceBranch(
                        GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch.of(true))
                .build();
    }
}
