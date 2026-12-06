package io.github.piotr_janczukowicz.gitlab.webhook.deployment;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabWebhookDeploymentApprovalBuilder {

    private Long id;
    private String status;
    private String comment;
    private Instant createdAt;
    private GitLabWebhookDeploymentApprovalRule approvalRule;

    private GitLabWebhookDeploymentApprovalBuilder() {}

    public static GitLabWebhookDeploymentApprovalBuilder builder() {
        return new GitLabWebhookDeploymentApprovalBuilder();
    }

    public static GitLabWebhookDeploymentApprovalBuilder builder(final GitLabWebhookDeploymentApproval from) {
        return new GitLabWebhookDeploymentApprovalBuilder()
                .id(from.id())
                .status(from.status())
                .comment(from.comment())
                .createdAt(from.createdAt())
                .approvalRule(from.approvalRule());
    }

    public GitLabWebhookDeploymentApprovalBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookDeploymentApprovalBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabWebhookDeploymentApprovalBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitLabWebhookDeploymentApprovalBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookDeploymentApprovalBuilder approvalRule(final GitLabWebhookDeploymentApprovalRule approvalRule) {
        this.approvalRule = approvalRule;
        return this;
    }

    public GitLabWebhookDeploymentApproval build() {
        return new GitLabWebhookDeploymentApproval(id, status, comment, createdAt, approvalRule);
    }
}
