package io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder {

    private Long id;
    private Integer approvalsRequired;
    private String name;
    private String ruleType;
    private String reportType;
    private Long mergeRequestId;
    private String section;
    private Boolean modifiedFromProjectRule;
    private Integer orchestrationPolicyIdx;
    private Integer vulnerabilitiesAllowed;
    private List<String> scanners;
    private List<String> severityLevels;
    private List<String> vulnerabilityStates;
    private Long securityOrchestrationPolicyConfigurationId;
    private Long scanResultPolicyId;
    private Boolean applicablePostMerge;
    private Long projectId;
    private Long approvalPolicyRuleId;
    private Instant updatedAt;
    private Instant createdAt;

    private GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder() {}

    public static GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder builder() {
        return new GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder();
    }

    public static GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder builder(final GitLabWebhookMergeRequestObjectAttributesApprovalRule from) {
        return new GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder()
                .id(from.id())
                .approvalsRequired(from.approvalsRequired())
                .name(from.name())
                .ruleType(from.ruleType())
                .reportType(from.reportType())
                .mergeRequestId(from.mergeRequestId())
                .section(from.section())
                .modifiedFromProjectRule(from.modifiedFromProjectRule())
                .orchestrationPolicyIdx(from.orchestrationPolicyIdx())
                .vulnerabilitiesAllowed(from.vulnerabilitiesAllowed())
                .scanners(from.scanners())
                .severityLevels(from.severityLevels())
                .vulnerabilityStates(from.vulnerabilityStates())
                .securityOrchestrationPolicyConfigurationId(from.securityOrchestrationPolicyConfigurationId())
                .scanResultPolicyId(from.scanResultPolicyId())
                .applicablePostMerge(from.applicablePostMerge())
                .projectId(from.projectId())
                .approvalPolicyRuleId(from.approvalPolicyRuleId())
                .updatedAt(from.updatedAt())
                .createdAt(from.createdAt());
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder approvalsRequired(final Integer approvalsRequired) {
        this.approvalsRequired = approvalsRequired;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder ruleType(final String ruleType) {
        this.ruleType = ruleType;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder reportType(final String reportType) {
        this.reportType = reportType;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder mergeRequestId(final Long mergeRequestId) {
        this.mergeRequestId = mergeRequestId;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder section(final String section) {
        this.section = section;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder modifiedFromProjectRule(final Boolean modifiedFromProjectRule) {
        this.modifiedFromProjectRule = modifiedFromProjectRule;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder orchestrationPolicyIdx(final Integer orchestrationPolicyIdx) {
        this.orchestrationPolicyIdx = orchestrationPolicyIdx;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder vulnerabilitiesAllowed(final Integer vulnerabilitiesAllowed) {
        this.vulnerabilitiesAllowed = vulnerabilitiesAllowed;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder scanners(final List<String> scanners) {
        this.scanners = scanners;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder severityLevels(final List<String> severityLevels) {
        this.severityLevels = severityLevels;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder vulnerabilityStates(final List<String> vulnerabilityStates) {
        this.vulnerabilityStates = vulnerabilityStates;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder securityOrchestrationPolicyConfigurationId(final Long securityOrchestrationPolicyConfigurationId) {
        this.securityOrchestrationPolicyConfigurationId = securityOrchestrationPolicyConfigurationId;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder scanResultPolicyId(final Long scanResultPolicyId) {
        this.scanResultPolicyId = scanResultPolicyId;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder applicablePostMerge(final Boolean applicablePostMerge) {
        this.applicablePostMerge = applicablePostMerge;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder approvalPolicyRuleId(final Long approvalPolicyRuleId) {
        this.approvalPolicyRuleId = approvalPolicyRuleId;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesApprovalRule build() {
        return new GitLabWebhookMergeRequestObjectAttributesApprovalRule(id, approvalsRequired, name, ruleType, reportType, mergeRequestId, section, modifiedFromProjectRule, orchestrationPolicyIdx, vulnerabilitiesAllowed, scanners, severityLevels, vulnerabilityStates, securityOrchestrationPolicyConfigurationId, scanResultPolicyId, applicablePostMerge, projectId, approvalPolicyRuleId, updatedAt, createdAt);
    }
}
