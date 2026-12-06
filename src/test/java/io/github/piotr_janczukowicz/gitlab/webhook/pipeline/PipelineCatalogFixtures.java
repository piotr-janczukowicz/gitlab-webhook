package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import io.github.piotr_janczukowicz.gitlab.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import java.time.Instant;
import java.util.List;

final class PipelineCatalogFixtures {

    private PipelineCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitLabWebhookPipelineBridge webhookPipelineBridge() {
        return GitLabWebhookPipelineBridgeBuilder.builder()
                .id(3_000_000_000L)
                .stage("stage")
                .name("name")
                .status("status")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .duration(1.5)
                .queuedDuration(1.5)
                .failureReason("failure_reason")
                .exitCode(1)
                .when("when")
                .manual(true)
                .allowFailure(true)
                .user(CommonCatalogFixtures.webhookUser())
                .runner(webhookPipelineBuildRunner())
                .environment(webhookPipelineBuildEnvironment())
                .bridge(true)
                .build();
    }

    static GitLabWebhookPipelineBuild webhookPipelineBuild() {
        return GitLabWebhookPipelineBuildBuilder.builder()
                .id(3_000_000_000L)
                .stage("stage")
                .name("name")
                .status("status")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .duration(1.5)
                .queuedDuration(1.5)
                .failureReason("failure_reason")
                .exitCode(1)
                .when("when")
                .manual(true)
                .allowFailure(true)
                .user(CommonCatalogFixtures.webhookUser())
                .runner(webhookPipelineBuildRunner())
                .artifactsFile(webhookPipelineBuildArtifactsFile())
                .environment(webhookPipelineBuildEnvironment())
                .build();
    }

    static GitLabWebhookPipelineBuildArtifactsFile webhookPipelineBuildArtifactsFile() {
        return GitLabWebhookPipelineBuildArtifactsFileBuilder.builder()
                .filename("filename")
                .size(3_000_000_000L)
                .build();
    }

    static GitLabWebhookPipelineBuildEnvironment webhookPipelineBuildEnvironment() {
        return GitLabWebhookPipelineBuildEnvironmentBuilder.builder()
                .name("name")
                .action(GitLabWebhookPipelineBuildEnvironmentAction.START)
                .deploymentTier("deployment_tier")
                .build();
    }

    static GitLabWebhookPipelineBuildRunner webhookPipelineBuildRunner() {
        return GitLabWebhookPipelineBuildRunnerBuilder.builder()
                .id(3_000_000_000L)
                .description("description")
                .runnerType("runner_type")
                .active(true)
                .isShared(true)
                .tags(List.of("tag"))
                .build();
    }

    static GitLabWebhookPipelineEvent webhookPipelineEvent() {
        return GitLabWebhookPipelineEventBuilder.builder()
                .objectKind(GitLabWebhookObjectKind.PUSH)
                .objectAttributes(webhookPipelineObjectAttributes())
                .mergeRequest(webhookPipelineMergeRequest())
                .user(CommonCatalogFixtures.webhookUser())
                .project(CommonCatalogFixtures.webhookProject())
                .commit(CommonCatalogFixtures.webhookCommit())
                .builds(List.of(webhookPipelineBuild()))
                .bridges(List.of(webhookPipelineBridge()))
                .sourcePipeline(webhookPipelineSourcePipeline())
                .build();
    }

    static GitLabWebhookPipelineMergeRequest webhookPipelineMergeRequest() {
        return GitLabWebhookPipelineMergeRequestBuilder.builder()
                .id(3_000_000_000L)
                .iid(1)
                .title("title")
                .sourceBranch("source_branch")
                .sourceProjectId(3_000_000_000L)
                .targetBranch("target_branch")
                .targetProjectId(3_000_000_000L)
                .state("state")
                .mergeStatus("merge_status")
                .detailedMergeStatus("detailed_merge_status")
                .url("url")
                .build();
    }

    static GitLabWebhookPipelineObjectAttributes webhookPipelineObjectAttributes() {
        return GitLabWebhookPipelineObjectAttributesBuilder.builder()
                .id(3_000_000_000L)
                .iid(1)
                .name("name")
                .ref("ref")
                .tag(true)
                .sha("sha")
                .beforeSha("before_sha")
                .source("source")
                .status("status")
                .detailedStatus("detailed_status")
                .stages(List.of("stage"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .duration(1)
                .queuedDuration(1)
                .protectedRef(true)
                .defaultBranch(true)
                .variables(List.of(webhookPipelineObjectAttributesVariable()))
                .url("url")
                .rootPipelineId(3_000_000_000L)
                .build();
    }

    static GitLabWebhookPipelineObjectAttributesVariable webhookPipelineObjectAttributesVariable() {
        return GitLabWebhookPipelineObjectAttributesVariableBuilder.builder()
                .key("key")
                .value("value")
                .build();
    }

    static GitLabWebhookPipelineSourcePipeline webhookPipelineSourcePipeline() {
        return GitLabWebhookPipelineSourcePipelineBuilder.builder()
                .project(CommonCatalogFixtures.webhookProject())
                .pipelineId(3_000_000_000L)
                .jobId(3_000_000_000L)
                .bridgeId(3_000_000_000L)
                .build();
    }
}
