package io.github.piotr_janczukowicz.gitlab.webhook.emoji;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class EmojiCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiffPositionIsCopied() {
        final GitLabWebhookDiffPosition fixture = EmojiCatalogFixtures.webhookDiffPosition();

        assertThat(GitLabWebhookDiffPositionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiffPositionLineIsCopied() {
        final GitLabWebhookDiffPositionLine fixture = EmojiCatalogFixtures.webhookDiffPositionLine();

        assertThat(GitLabWebhookDiffPositionLineBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookDiffPositionLineRangeIsCopied() {
        final GitLabWebhookDiffPositionLineRange fixture = EmojiCatalogFixtures.webhookDiffPositionLineRange();

        assertThat(GitLabWebhookDiffPositionLineRangeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookEmojiEventIsCopied() {
        final GitLabWebhookEmojiEvent fixture = EmojiCatalogFixtures.webhookEmojiEvent();

        assertThat(GitLabWebhookEmojiEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookEmojiIssueIsCopied() {
        final GitLabWebhookEmojiIssue fixture = EmojiCatalogFixtures.webhookEmojiIssue();

        assertThat(GitLabWebhookEmojiIssueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookEmojiNoteIsCopied() {
        final GitLabWebhookEmojiNote fixture = EmojiCatalogFixtures.webhookEmojiNote();

        assertThat(GitLabWebhookEmojiNoteBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookEmojiObjectAttributesIsCopied() {
        final GitLabWebhookEmojiObjectAttributes fixture = EmojiCatalogFixtures.webhookEmojiObjectAttributes();

        assertThat(GitLabWebhookEmojiObjectAttributesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
