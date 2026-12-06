package io.github.piotr_janczukowicz.gitlab.webhook.resourceaccesstoken;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ResourceAccessTokenCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookResourceAccessTokenEventIsCopied() {
        final GitLabWebhookResourceAccessTokenEvent fixture =
                ResourceAccessTokenCatalogFixtures.webhookResourceAccessTokenEvent();

        assertThat(GitLabWebhookResourceAccessTokenEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookResourceAccessTokenGroupIsCopied() {
        final GitLabWebhookResourceAccessTokenGroup fixture =
                ResourceAccessTokenCatalogFixtures.webhookResourceAccessTokenGroup();

        assertThat(GitLabWebhookResourceAccessTokenGroupBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookResourceAccessTokenObjectAttributesIsCopied() {
        final GitLabWebhookResourceAccessTokenObjectAttributes fixture =
                ResourceAccessTokenCatalogFixtures.webhookResourceAccessTokenObjectAttributes();

        assertThat(GitLabWebhookResourceAccessTokenObjectAttributesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
