package io.github.piotr_janczukowicz.gitlab.webhook.job;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.GitLabWebhookEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookRepository;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookJobEvent(
        @Nullable GitLabWebhookObjectKind objectKind,
        @Nullable String ref,
        @Nullable Boolean tag,
        @Nullable String beforeSha,
        @Nullable String sha,
        @Nullable Integer retriesCount,
        @Nullable Long buildId,
        @Nullable String buildName,
        @Nullable String buildStage,
        @Nullable String buildStatus,
        @Nullable Instant buildStatusChangedAt,
        @Nullable Instant buildCreatedAt,
        @Nullable Instant buildStartedAt,
        @Nullable Instant buildFinishedAt,
        @Nullable Instant buildCreatedAtIso,
        @Nullable Instant buildStartedAtIso,
        @Nullable Instant buildFinishedAtIso,
        @Nullable Instant buildStatusChangedAtIso,
        @Nullable Double buildDuration,
        @Nullable Double buildQueuedDuration,
        @Nullable Boolean buildAllowFailure,
        @Nullable String buildFailureReason,
        @Nullable Long pipelineId,
        @Nullable GitLabWebhookJobRunner runner,
        @Nullable Long projectId,
        @Nullable String projectName,
        @Nullable GitLabWebhookUser user,
        @Nullable GitLabWebhookJobCommit commit,
        @Nullable GitLabWebhookRepository repository,
        @Nullable GitLabWebhookProject project,
        @Nullable GitLabWebhookJobEnvironment environment,
        @Nullable GitLabWebhookJobSourcePipeline sourcePipeline)
        implements GitLabWebhookEvent {}
