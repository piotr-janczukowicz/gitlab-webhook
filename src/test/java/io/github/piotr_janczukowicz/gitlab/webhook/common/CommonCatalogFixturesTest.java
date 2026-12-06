package io.github.piotr_janczukowicz.gitlab.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CommonCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitIsCopied() {
        final GitLabWebhookCommit fixture = CommonCatalogFixtures.webhookCommit();

        assertThat(GitLabWebhookCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitAuthorIsCopied() {
        final GitLabWebhookCommitAuthor fixture = CommonCatalogFixtures.webhookCommitAuthor();

        assertThat(GitLabWebhookCommitAuthorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookLabelIsCopied() {
        final GitLabWebhookLabel fixture = CommonCatalogFixtures.webhookLabel();

        assertThat(GitLabWebhookLabelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectIsCopied() {
        final GitLabWebhookProject fixture = CommonCatalogFixtures.webhookProject();

        assertThat(GitLabWebhookProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryIsCopied() {
        final GitLabWebhookRepository fixture = CommonCatalogFixtures.webhookRepository();

        assertThat(GitLabWebhookRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookUserIsCopied() {
        final GitLabWebhookUser fixture = CommonCatalogFixtures.webhookUser();

        assertThat(GitLabWebhookUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
