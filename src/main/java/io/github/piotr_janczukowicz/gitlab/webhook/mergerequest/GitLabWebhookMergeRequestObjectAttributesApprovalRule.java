package io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookMergeRequestObjectAttributesApprovalRule(
        @Nullable Long id,
        @Nullable Integer approvalsRequired,
        @Nullable String name,
        @Nullable String ruleType,
        @Nullable String reportType,
        @Nullable Long mergeRequestId,
        @Nullable String section,
        @Nullable Boolean modifiedFromProjectRule,
        @Nullable Integer orchestrationPolicyIdx,
        @Nullable Integer vulnerabilitiesAllowed,
        @Nullable List<String> scanners,
        @Nullable List<String> severityLevels,
        @Nullable List<String> vulnerabilityStates,
        @Nullable Long securityOrchestrationPolicyConfigurationId,
        @Nullable Long scanResultPolicyId,
        @Nullable Boolean applicablePostMerge,
        @Nullable Long projectId,
        @Nullable Long approvalPolicyRuleId,
        @Nullable Instant updatedAt,
        @Nullable Instant createdAt) {}
