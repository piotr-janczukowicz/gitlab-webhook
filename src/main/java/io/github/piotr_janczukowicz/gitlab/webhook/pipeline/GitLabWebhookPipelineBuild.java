package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookPipelineBuild(
        @Nullable Long id,
        @Nullable String stage,
        @Nullable String name,
        @Nullable String status,

        @Nullable Instant createdAt,
        @Nullable Instant startedAt,
        @Nullable Instant finishedAt,
        @Nullable Double duration,
        @Nullable Double queuedDuration,
        @Nullable String failureReason,
        @Nullable Integer exitCode,
        @Nullable String when,
        @Nullable Boolean manual,
        @Nullable Boolean allowFailure,
        @Nullable GitLabWebhookUser user,
        @Nullable GitLabWebhookPipelineBuildRunner runner,
        @Nullable GitLabWebhookPipelineBuildArtifactsFile artifactsFile,
        @Nullable GitLabWebhookPipelineBuildEnvironment environment) {}
