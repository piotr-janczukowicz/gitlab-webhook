package io.github.piotr_janczukowicz.gitlab.webhook.job;

import io.github.piotr_janczukowicz.gitlab.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import java.time.Instant;
import java.util.List;

final class JobCatalogFixtures {

    private JobCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitLabWebhookJobCommit webhookJobCommit() {
        return GitLabWebhookJobCommitBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .sha("sha")
                .message("message")
                .authorName("author_name")
                .authorEmail("author_email")
                .authorUrl("author_url")
                .status("status")
                .duration(1.5)
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .startedAtIso(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedAtIso(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitLabWebhookJobEnvironment webhookJobEnvironment() {
        return GitLabWebhookJobEnvironmentBuilder.builder()
                .name("name")
                .action(GitLabWebhookJobEnvironmentAction.START)
                .build();
    }

    static GitLabWebhookJobEvent webhookJobEvent() {
        return GitLabWebhookJobEventBuilder.builder()
                .objectKind(GitLabWebhookObjectKind.PUSH)
                .ref("ref")
                .tag(true)
                .beforeSha("before_sha")
                .sha("sha")
                .retriesCount(1)
                .buildId(3_000_000_000L)
                .buildName("build_name")
                .buildStage("build_stage")
                .buildStatus("build_status")
                .buildStatusChangedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .buildCreatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .buildStartedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .buildFinishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .buildCreatedAtIso(Instant.parse("2026-01-01T00:00:00Z"))
                .buildStartedAtIso(Instant.parse("2026-01-01T00:00:00Z"))
                .buildFinishedAtIso(Instant.parse("2026-01-01T00:00:00Z"))
                .buildStatusChangedAtIso(Instant.parse("2026-01-01T00:00:00Z"))
                .buildDuration(1.5)
                .buildQueuedDuration(1.5)
                .buildAllowFailure(true)
                .buildFailureReason("build_failure_reason")
                .pipelineId(3_000_000_000L)
                .runner(webhookJobRunner())
                .projectId(3_000_000_000L)
                .projectName("project_name")
                .user(CommonCatalogFixtures.webhookUser())
                .commit(webhookJobCommit())
                .repository(CommonCatalogFixtures.webhookRepository())
                .project(CommonCatalogFixtures.webhookProject())
                .environment(webhookJobEnvironment())
                .sourcePipeline(webhookJobSourcePipeline())
                .build();
    }

    static GitLabWebhookJobRunner webhookJobRunner() {
        return GitLabWebhookJobRunnerBuilder.builder()
                .id(3_000_000_000L)
                .description("description")
                .runnerType("runner_type")
                .active(true)
                .isShared(true)
                .tags(List.of("tag"))
                .build();
    }

    static GitLabWebhookJobSourcePipeline webhookJobSourcePipeline() {
        return GitLabWebhookJobSourcePipelineBuilder.builder()
                .project(CommonCatalogFixtures.webhookProject())
                .pipelineId(3_000_000_000L)
                .jobId(3_000_000_000L)
                .build();
    }
}
