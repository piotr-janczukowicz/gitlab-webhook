package io.github.piotr_janczukowicz.gitlab.webhook.release;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ReleaseCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookReleaseAssetsIsCopied() {
        final GitLabWebhookReleaseAssets fixture = ReleaseCatalogFixtures.webhookReleaseAssets();

        assertThat(GitLabWebhookReleaseAssetsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookReleaseAssetsLinkIsCopied() {
        final GitLabWebhookReleaseAssetsLink fixture = ReleaseCatalogFixtures.webhookReleaseAssetsLink();

        assertThat(GitLabWebhookReleaseAssetsLinkBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookReleaseAssetsSourceIsCopied() {
        final GitLabWebhookReleaseAssetsSource fixture = ReleaseCatalogFixtures.webhookReleaseAssetsSource();

        assertThat(GitLabWebhookReleaseAssetsSourceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookReleaseEventIsCopied() {
        final GitLabWebhookReleaseEvent fixture = ReleaseCatalogFixtures.webhookReleaseEvent();

        assertThat(GitLabWebhookReleaseEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
