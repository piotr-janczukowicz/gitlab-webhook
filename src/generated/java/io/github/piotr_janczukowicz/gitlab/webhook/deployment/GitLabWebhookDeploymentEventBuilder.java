package io.github.piotr_janczukowicz.gitlab.webhook.deployment;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;
import java.time.Instant;

@Generated
public final class GitLabWebhookDeploymentEventBuilder {

    private GitLabWebhookObjectKind objectKind;
    private String status;
    private Instant statusChangedAt;
    private Long deploymentId;
    private Long deployableId;
    private String deployableUrl;
    private String environment;
    private String environmentTier;
    private String environmentSlug;
    private String environmentExternalUrl;
    private GitLabWebhookProject project;
    private String shortSha;
    private GitLabWebhookUser user;
    private String userUrl;
    private String commitUrl;
    private String commitTitle;
    private String ref;
    private GitLabWebhookDeploymentApprover approver;
    private GitLabWebhookDeploymentApproval approval;

    private GitLabWebhookDeploymentEventBuilder() {}

    public static GitLabWebhookDeploymentEventBuilder builder() {
        return new GitLabWebhookDeploymentEventBuilder();
    }

    public static GitLabWebhookDeploymentEventBuilder builder(final GitLabWebhookDeploymentEvent from) {
        return new GitLabWebhookDeploymentEventBuilder()
                .objectKind(from.objectKind())
                .status(from.status())
                .statusChangedAt(from.statusChangedAt())
                .deploymentId(from.deploymentId())
                .deployableId(from.deployableId())
                .deployableUrl(from.deployableUrl())
                .environment(from.environment())
                .environmentTier(from.environmentTier())
                .environmentSlug(from.environmentSlug())
                .environmentExternalUrl(from.environmentExternalUrl())
                .project(from.project())
                .shortSha(from.shortSha())
                .user(from.user())
                .userUrl(from.userUrl())
                .commitUrl(from.commitUrl())
                .commitTitle(from.commitTitle())
                .ref(from.ref())
                .approver(from.approver())
                .approval(from.approval());
    }

    public GitLabWebhookDeploymentEventBuilder objectKind(final GitLabWebhookObjectKind objectKind) {
        this.objectKind = objectKind;
        return this;
    }

    public GitLabWebhookDeploymentEventBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabWebhookDeploymentEventBuilder statusChangedAt(final Instant statusChangedAt) {
        this.statusChangedAt = statusChangedAt;
        return this;
    }

    public GitLabWebhookDeploymentEventBuilder deploymentId(final Long deploymentId) {
        this.deploymentId = deploymentId;
        return this;
    }

    public GitLabWebhookDeploymentEventBuilder deployableId(final Long deployableId) {
        this.deployableId = deployableId;
        return this;
    }

    public GitLabWebhookDeploymentEventBuilder deployableUrl(final String deployableUrl) {
        this.deployableUrl = deployableUrl;
        return this;
    }

    public GitLabWebhookDeploymentEventBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitLabWebhookDeploymentEventBuilder environmentTier(final String environmentTier) {
        this.environmentTier = environmentTier;
        return this;
    }

    public GitLabWebhookDeploymentEventBuilder environmentSlug(final String environmentSlug) {
        this.environmentSlug = environmentSlug;
        return this;
    }

    public GitLabWebhookDeploymentEventBuilder environmentExternalUrl(final String environmentExternalUrl) {
        this.environmentExternalUrl = environmentExternalUrl;
        return this;
    }

    public GitLabWebhookDeploymentEventBuilder project(final GitLabWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitLabWebhookDeploymentEventBuilder shortSha(final String shortSha) {
        this.shortSha = shortSha;
        return this;
    }

    public GitLabWebhookDeploymentEventBuilder user(final GitLabWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitLabWebhookDeploymentEventBuilder userUrl(final String userUrl) {
        this.userUrl = userUrl;
        return this;
    }

    public GitLabWebhookDeploymentEventBuilder commitUrl(final String commitUrl) {
        this.commitUrl = commitUrl;
        return this;
    }

    public GitLabWebhookDeploymentEventBuilder commitTitle(final String commitTitle) {
        this.commitTitle = commitTitle;
        return this;
    }

    public GitLabWebhookDeploymentEventBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabWebhookDeploymentEventBuilder approver(final GitLabWebhookDeploymentApprover approver) {
        this.approver = approver;
        return this;
    }

    public GitLabWebhookDeploymentEventBuilder approval(final GitLabWebhookDeploymentApproval approval) {
        this.approval = approval;
        return this;
    }

    public GitLabWebhookDeploymentEvent build() {
        return new GitLabWebhookDeploymentEvent(objectKind, status, statusChangedAt, deploymentId, deployableId, deployableUrl, environment, environmentTier, environmentSlug, environmentExternalUrl, project, shortSha, user, userUrl, commitUrl, commitTitle, ref, approver, approval);
    }
}
