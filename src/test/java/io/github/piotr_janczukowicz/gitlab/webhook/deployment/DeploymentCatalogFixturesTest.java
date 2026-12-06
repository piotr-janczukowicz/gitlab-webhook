package io.github.piotr_janczukowicz.gitlab.webhook.deployment;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DeploymentCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentApprovalIsCopied() {
        final GitLabWebhookDeploymentApproval fixture = DeploymentCatalogFixtures.webhookDeploymentApproval();

        assertThat(GitLabWebhookDeploymentApprovalBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentApprovalRuleIsCopied() {
        final GitLabWebhookDeploymentApprovalRule fixture = DeploymentCatalogFixtures.webhookDeploymentApprovalRule();

        assertThat(GitLabWebhookDeploymentApprovalRuleBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentApproverIsCopied() {
        final GitLabWebhookDeploymentApprover fixture = DeploymentCatalogFixtures.webhookDeploymentApprover();

        assertThat(GitLabWebhookDeploymentApproverBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDeploymentEventIsCopied() {
        final GitLabWebhookDeploymentEvent fixture = DeploymentCatalogFixtures.webhookDeploymentEvent();

        assertThat(GitLabWebhookDeploymentEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
