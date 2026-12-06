package io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MergeRequestCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMergeRequestChangesIsCopied() {
        final GitLabWebhookMergeRequestChanges fixture = MergeRequestCatalogFixtures.webhookMergeRequestChanges();

        assertThat(GitLabWebhookMergeRequestChangesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMergeRequestChangesMergeStatusIsCopied() {
        final GitLabWebhookMergeRequestChangesMergeStatus fixture =
                MergeRequestCatalogFixtures.webhookMergeRequestChangesMergeStatus();

        assertThat(GitLabWebhookMergeRequestChangesMergeStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMergeRequestChangesPreparedAtIsCopied() {
        final GitLabWebhookMergeRequestChangesPreparedAt fixture =
                MergeRequestCatalogFixtures.webhookMergeRequestChangesPreparedAt();

        assertThat(GitLabWebhookMergeRequestChangesPreparedAtBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMergeRequestChangesUpdatedAtIsCopied() {
        final GitLabWebhookMergeRequestChangesUpdatedAt fixture =
                MergeRequestCatalogFixtures.webhookMergeRequestChangesUpdatedAt();

        assertThat(GitLabWebhookMergeRequestChangesUpdatedAtBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMergeRequestEventIsCopied() {
        final GitLabWebhookMergeRequestEvent fixture = MergeRequestCatalogFixtures.webhookMergeRequestEvent();

        assertThat(GitLabWebhookMergeRequestEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMergeRequestObjectAttributesIsCopied() {
        final GitLabWebhookMergeRequestObjectAttributes fixture =
                MergeRequestCatalogFixtures.webhookMergeRequestObjectAttributes();

        assertThat(GitLabWebhookMergeRequestObjectAttributesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMergeRequestObjectAttributesApprovalRuleIsCopied() {
        final GitLabWebhookMergeRequestObjectAttributesApprovalRule fixture =
                MergeRequestCatalogFixtures.webhookMergeRequestObjectAttributesApprovalRule();

        assertThat(GitLabWebhookMergeRequestObjectAttributesApprovalRuleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMergeRequestObjectAttributesMergeParamsIsCopied() {
        final GitLabWebhookMergeRequestObjectAttributesMergeParams fixture =
                MergeRequestCatalogFixtures.webhookMergeRequestObjectAttributesMergeParams();

        assertThat(GitLabWebhookMergeRequestObjectAttributesMergeParamsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
