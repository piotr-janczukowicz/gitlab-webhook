package io.github.piotr_janczukowicz.gitlab.webhook.push;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PushCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPushEventIsCopied() {
        final GitLabWebhookPushEvent fixture = PushCatalogFixtures.webhookPushEvent();

        assertThat(GitLabWebhookPushEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
