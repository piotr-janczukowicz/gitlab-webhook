package io.github.piotr_janczukowicz.gitlab.webhook.milestone;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MilestoneCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMilestoneEventIsCopied() {
        final GitLabWebhookMilestoneEvent fixture = MilestoneCatalogFixtures.webhookMilestoneEvent();

        assertThat(GitLabWebhookMilestoneEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMilestoneObjectAttributesIsCopied() {
        final GitLabWebhookMilestoneObjectAttributes fixture =
                MilestoneCatalogFixtures.webhookMilestoneObjectAttributes();

        assertThat(GitLabWebhookMilestoneObjectAttributesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
