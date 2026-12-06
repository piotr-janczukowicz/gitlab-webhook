package io.github.piotr_janczukowicz.gitlab.webhook.issue;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class IssueCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueChangesIsCopied() {
        final GitLabWebhookIssueChanges fixture = IssueCatalogFixtures.webhookIssueChanges();

        assertThat(GitLabWebhookIssueChangesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueChangesLabelsIsCopied() {
        final GitLabWebhookIssueChangesLabels fixture = IssueCatalogFixtures.webhookIssueChangesLabels();

        assertThat(GitLabWebhookIssueChangesLabelsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueChangesUpdatedAtIsCopied() {
        final GitLabWebhookIssueChangesUpdatedAt fixture = IssueCatalogFixtures.webhookIssueChangesUpdatedAt();

        assertThat(GitLabWebhookIssueChangesUpdatedAtBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueChangesUpdatedByIdIsCopied() {
        final GitLabWebhookIssueChangesUpdatedById fixture = IssueCatalogFixtures.webhookIssueChangesUpdatedById();

        assertThat(GitLabWebhookIssueChangesUpdatedByIdBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueEventIsCopied() {
        final GitLabWebhookIssueEvent fixture = IssueCatalogFixtures.webhookIssueEvent();

        assertThat(GitLabWebhookIssueEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueObjectAttributesIsCopied() {
        final GitLabWebhookIssueObjectAttributes fixture = IssueCatalogFixtures.webhookIssueObjectAttributes();

        assertThat(GitLabWebhookIssueObjectAttributesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueObjectAttributesEscalationPolicyIsCopied() {
        final GitLabWebhookIssueObjectAttributesEscalationPolicy fixture =
                IssueCatalogFixtures.webhookIssueObjectAttributesEscalationPolicy();

        assertThat(GitLabWebhookIssueObjectAttributesEscalationPolicyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
