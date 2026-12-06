package io.github.piotr_janczukowicz.gitlab.webhook.job;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class JobCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookJobCommitIsCopied() {
        final GitLabWebhookJobCommit fixture = JobCatalogFixtures.webhookJobCommit();

        assertThat(GitLabWebhookJobCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookJobEnvironmentIsCopied() {
        final GitLabWebhookJobEnvironment fixture = JobCatalogFixtures.webhookJobEnvironment();

        assertThat(GitLabWebhookJobEnvironmentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookJobEventIsCopied() {
        final GitLabWebhookJobEvent fixture = JobCatalogFixtures.webhookJobEvent();

        assertThat(GitLabWebhookJobEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookJobRunnerIsCopied() {
        final GitLabWebhookJobRunner fixture = JobCatalogFixtures.webhookJobRunner();

        assertThat(GitLabWebhookJobRunnerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookJobSourcePipelineIsCopied() {
        final GitLabWebhookJobSourcePipeline fixture = JobCatalogFixtures.webhookJobSourcePipeline();

        assertThat(GitLabWebhookJobSourcePipelineBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
