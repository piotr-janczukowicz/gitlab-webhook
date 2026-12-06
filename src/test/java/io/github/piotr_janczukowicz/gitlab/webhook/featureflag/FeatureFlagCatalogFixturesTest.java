package io.github.piotr_janczukowicz.gitlab.webhook.featureflag;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class FeatureFlagCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookFeatureFlagEventIsCopied() {
        final GitLabWebhookFeatureFlagEvent fixture = FeatureFlagCatalogFixtures.webhookFeatureFlagEvent();

        assertThat(GitLabWebhookFeatureFlagEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookFeatureFlagObjectAttributesIsCopied() {
        final GitLabWebhookFeatureFlagObjectAttributes fixture =
                FeatureFlagCatalogFixtures.webhookFeatureFlagObjectAttributes();

        assertThat(GitLabWebhookFeatureFlagObjectAttributesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
