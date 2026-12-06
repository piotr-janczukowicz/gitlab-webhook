package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PipelineCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPipelineBridgeIsCopied() {
        final GitLabWebhookPipelineBridge fixture = PipelineCatalogFixtures.webhookPipelineBridge();

        assertThat(GitLabWebhookPipelineBridgeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPipelineBuildIsCopied() {
        final GitLabWebhookPipelineBuild fixture = PipelineCatalogFixtures.webhookPipelineBuild();

        assertThat(GitLabWebhookPipelineBuildBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPipelineBuildArtifactsFileIsCopied() {
        final GitLabWebhookPipelineBuildArtifactsFile fixture =
                PipelineCatalogFixtures.webhookPipelineBuildArtifactsFile();

        assertThat(GitLabWebhookPipelineBuildArtifactsFileBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPipelineBuildEnvironmentIsCopied() {
        final GitLabWebhookPipelineBuildEnvironment fixture = PipelineCatalogFixtures.webhookPipelineBuildEnvironment();

        assertThat(GitLabWebhookPipelineBuildEnvironmentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPipelineBuildRunnerIsCopied() {
        final GitLabWebhookPipelineBuildRunner fixture = PipelineCatalogFixtures.webhookPipelineBuildRunner();

        assertThat(GitLabWebhookPipelineBuildRunnerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPipelineEventIsCopied() {
        final GitLabWebhookPipelineEvent fixture = PipelineCatalogFixtures.webhookPipelineEvent();

        assertThat(GitLabWebhookPipelineEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPipelineMergeRequestIsCopied() {
        final GitLabWebhookPipelineMergeRequest fixture = PipelineCatalogFixtures.webhookPipelineMergeRequest();

        assertThat(GitLabWebhookPipelineMergeRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPipelineObjectAttributesIsCopied() {
        final GitLabWebhookPipelineObjectAttributes fixture = PipelineCatalogFixtures.webhookPipelineObjectAttributes();

        assertThat(GitLabWebhookPipelineObjectAttributesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPipelineObjectAttributesVariableIsCopied() {
        final GitLabWebhookPipelineObjectAttributesVariable fixture =
                PipelineCatalogFixtures.webhookPipelineObjectAttributesVariable();

        assertThat(GitLabWebhookPipelineObjectAttributesVariableBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPipelineSourcePipelineIsCopied() {
        final GitLabWebhookPipelineSourcePipeline fixture = PipelineCatalogFixtures.webhookPipelineSourcePipeline();

        assertThat(GitLabWebhookPipelineSourcePipelineBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
