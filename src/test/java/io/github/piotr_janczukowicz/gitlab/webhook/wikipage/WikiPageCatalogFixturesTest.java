package io.github.piotr_janczukowicz.gitlab.webhook.wikipage;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class WikiPageCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWikiPageEventIsCopied() {
        final GitLabWebhookWikiPageEvent fixture = WikiPageCatalogFixtures.webhookWikiPageEvent();

        assertThat(GitLabWebhookWikiPageEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWikiPageObjectAttributesIsCopied() {
        final GitLabWebhookWikiPageObjectAttributes fixture = WikiPageCatalogFixtures.webhookWikiPageObjectAttributes();

        assertThat(GitLabWebhookWikiPageObjectAttributesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWikiPageWikiIsCopied() {
        final GitLabWebhookWikiPageWiki fixture = WikiPageCatalogFixtures.webhookWikiPageWiki();

        assertThat(GitLabWebhookWikiPageWikiBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
