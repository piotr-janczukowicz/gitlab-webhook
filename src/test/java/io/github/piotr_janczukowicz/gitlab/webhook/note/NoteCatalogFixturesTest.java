package io.github.piotr_janczukowicz.gitlab.webhook.note;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class NoteCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookNoteCommitEventIsCopied() {
        final GitLabWebhookNoteCommitEvent fixture = NoteCatalogFixtures.webhookNoteCommitEvent();

        assertThat(GitLabWebhookNoteCommitEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookNoteCommitObjectAttributesIsCopied() {
        final GitLabWebhookNoteCommitObjectAttributes fixture = NoteCatalogFixtures.webhookNoteCommitObjectAttributes();

        assertThat(GitLabWebhookNoteCommitObjectAttributesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookNoteCommitObjectAttributesStDiffIsCopied() {
        final GitLabWebhookNoteCommitObjectAttributesStDiff fixture =
                NoteCatalogFixtures.webhookNoteCommitObjectAttributesStDiff();

        assertThat(GitLabWebhookNoteCommitObjectAttributesStDiffBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookNoteIssueIsCopied() {
        final GitLabWebhookNoteIssue fixture = NoteCatalogFixtures.webhookNoteIssue();

        assertThat(GitLabWebhookNoteIssueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookNoteIssueEventIsCopied() {
        final GitLabWebhookNoteIssueEvent fixture = NoteCatalogFixtures.webhookNoteIssueEvent();

        assertThat(GitLabWebhookNoteIssueEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookNoteIssueObjectAttributesIsCopied() {
        final GitLabWebhookNoteIssueObjectAttributes fixture = NoteCatalogFixtures.webhookNoteIssueObjectAttributes();

        assertThat(GitLabWebhookNoteIssueObjectAttributesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookNoteMergeRequestIsCopied() {
        final GitLabWebhookNoteMergeRequest fixture = NoteCatalogFixtures.webhookNoteMergeRequest();

        assertThat(GitLabWebhookNoteMergeRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookNoteMergeRequestEventIsCopied() {
        final GitLabWebhookNoteMergeRequestEvent fixture = NoteCatalogFixtures.webhookNoteMergeRequestEvent();

        assertThat(GitLabWebhookNoteMergeRequestEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookNoteMergeRequestObjectAttributesIsCopied() {
        final GitLabWebhookNoteMergeRequestObjectAttributes fixture =
                NoteCatalogFixtures.webhookNoteMergeRequestObjectAttributes();

        assertThat(GitLabWebhookNoteMergeRequestObjectAttributesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookNoteSnippetIsCopied() {
        final GitLabWebhookNoteSnippet fixture = NoteCatalogFixtures.webhookNoteSnippet();

        assertThat(GitLabWebhookNoteSnippetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookNoteSnippetEventIsCopied() {
        final GitLabWebhookNoteSnippetEvent fixture = NoteCatalogFixtures.webhookNoteSnippetEvent();

        assertThat(GitLabWebhookNoteSnippetEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookNoteSnippetObjectAttributesIsCopied() {
        final GitLabWebhookNoteSnippetObjectAttributes fixture =
                NoteCatalogFixtures.webhookNoteSnippetObjectAttributes();

        assertThat(GitLabWebhookNoteSnippetObjectAttributesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
