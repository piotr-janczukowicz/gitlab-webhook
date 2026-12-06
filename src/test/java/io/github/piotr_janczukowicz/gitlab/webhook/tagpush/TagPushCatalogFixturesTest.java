package io.github.piotr_janczukowicz.gitlab.webhook.tagpush;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class TagPushCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTagPushEventIsCopied() {
        final GitLabWebhookTagPushEvent fixture = TagPushCatalogFixtures.webhookTagPushEvent();

        assertThat(GitLabWebhookTagPushEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
