package io.github.piotr_janczukowicz.gitlab.webhook.resourcedeploytoken;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ResourceDeployTokenCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookResourceDeployTokenEventIsCopied() {
        final GitLabWebhookResourceDeployTokenEvent fixture =
                ResourceDeployTokenCatalogFixtures.webhookResourceDeployTokenEvent();

        assertThat(GitLabWebhookResourceDeployTokenEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookResourceDeployTokenObjectAttributesIsCopied() {
        final GitLabWebhookResourceDeployTokenObjectAttributes fixture =
                ResourceDeployTokenCatalogFixtures.webhookResourceDeployTokenObjectAttributes();

        assertThat(GitLabWebhookResourceDeployTokenObjectAttributesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
