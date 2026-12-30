package io.github.piotr_janczukowicz.gitlab.webhook.deployment;

import io.github.piotr_janczukowicz.gitlab.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import java.time.Instant;

final class DeploymentCatalogFixtures {

    private DeploymentCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitLabWebhookDeploymentApproval webhookDeploymentApproval() {
        return GitLabWebhookDeploymentApprovalBuilder.builder()
                .id(3_000_000_000L)
                .status("status")
                .comment("comment")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .approvalRule(webhookDeploymentApprovalRule())
                .build();
    }

    static GitLabWebhookDeploymentApprovalRule webhookDeploymentApprovalRule() {
        return GitLabWebhookDeploymentApprovalRuleBuilder.builder()
                .id(3_000_000_000L)
                .userId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .accessLevel(1)
                .accessLevelDescription("access_level_description")
                .requiredApprovals(1)
                .groupInheritanceType(1)
                .build();
    }

    static GitLabWebhookDeploymentApprover webhookDeploymentApprover() {
        return GitLabWebhookDeploymentApproverBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .username("username")
                .avatarUrl("avatar_url")
                .email("email")
                .build();
    }

    static GitLabWebhookDeploymentEvent webhookDeploymentEvent() {
        return GitLabWebhookDeploymentEventBuilder.builder()
                .objectKind(GitLabWebhookObjectKind.PUSH)
                .status("status")
                .statusChangedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .deploymentId(3_000_000_000L)
                .deployableId(3_000_000_000L)
                .deployableUrl("deployable_url")
                .environment("environment")
                .environmentTier("environment_tier")
                .environmentSlug("environment_slug")
                .environmentExternalUrl("environment_external_url")
                .project(CommonCatalogFixtures.webhookProject())
                .shortSha("short_sha")
                .user(CommonCatalogFixtures.webhookUser())
                .userUrl("user_url")
                .commitUrl("commit_url")
                .commitTitle("commit_title")
                .ref("ref")
                .approver(webhookDeploymentApprover())
                .approval(webhookDeploymentApproval())
                .build();
    }
}
