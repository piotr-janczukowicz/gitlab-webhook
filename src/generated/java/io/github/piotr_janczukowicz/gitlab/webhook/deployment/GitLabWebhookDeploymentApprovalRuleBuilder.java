package io.github.piotr_janczukowicz.gitlab.webhook.deployment;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookDeploymentApprovalRuleBuilder {

    private Long id;
    private Long userId;
    private Long groupId;
    private Integer accessLevel;
    private String accessLevelDescription;
    private Integer requiredApprovals;
    private Integer groupInheritanceType;

    private GitLabWebhookDeploymentApprovalRuleBuilder() {}

    public static GitLabWebhookDeploymentApprovalRuleBuilder builder() {
        return new GitLabWebhookDeploymentApprovalRuleBuilder();
    }

    public static GitLabWebhookDeploymentApprovalRuleBuilder builder(final GitLabWebhookDeploymentApprovalRule from) {
        return new GitLabWebhookDeploymentApprovalRuleBuilder()
                .id(from.id())
                .userId(from.userId())
                .groupId(from.groupId())
                .accessLevel(from.accessLevel())
                .accessLevelDescription(from.accessLevelDescription())
                .requiredApprovals(from.requiredApprovals())
                .groupInheritanceType(from.groupInheritanceType());
    }

    public GitLabWebhookDeploymentApprovalRuleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookDeploymentApprovalRuleBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabWebhookDeploymentApprovalRuleBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabWebhookDeploymentApprovalRuleBuilder accessLevel(final Integer accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabWebhookDeploymentApprovalRuleBuilder accessLevelDescription(final String accessLevelDescription) {
        this.accessLevelDescription = accessLevelDescription;
        return this;
    }

    public GitLabWebhookDeploymentApprovalRuleBuilder requiredApprovals(final Integer requiredApprovals) {
        this.requiredApprovals = requiredApprovals;
        return this;
    }

    public GitLabWebhookDeploymentApprovalRuleBuilder groupInheritanceType(final Integer groupInheritanceType) {
        this.groupInheritanceType = groupInheritanceType;
        return this;
    }

    public GitLabWebhookDeploymentApprovalRule build() {
        return new GitLabWebhookDeploymentApprovalRule(id, userId, groupId, accessLevel, accessLevelDescription, requiredApprovals, groupInheritanceType);
    }
}
