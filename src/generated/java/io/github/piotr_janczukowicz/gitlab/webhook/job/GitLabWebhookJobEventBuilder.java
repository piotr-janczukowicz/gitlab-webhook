package io.github.piotr_janczukowicz.gitlab.webhook.job;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookRepository;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;
import java.time.Instant;

@Generated
public final class GitLabWebhookJobEventBuilder {

    private GitLabWebhookObjectKind objectKind;
    private String ref;
    private Boolean tag;
    private String beforeSha;
    private String sha;
    private Integer retriesCount;
    private Long buildId;
    private String buildName;
    private String buildStage;
    private String buildStatus;
    private Instant buildStatusChangedAt;
    private Instant buildCreatedAt;
    private Instant buildStartedAt;
    private Instant buildFinishedAt;
    private Instant buildCreatedAtIso;
    private Instant buildStartedAtIso;
    private Instant buildFinishedAtIso;
    private Instant buildStatusChangedAtIso;
    private Double buildDuration;
    private Double buildQueuedDuration;
    private Boolean buildAllowFailure;
    private String buildFailureReason;
    private Long pipelineId;
    private GitLabWebhookJobRunner runner;
    private Long projectId;
    private String projectName;
    private GitLabWebhookUser user;
    private GitLabWebhookJobCommit commit;
    private GitLabWebhookRepository repository;
    private GitLabWebhookProject project;
    private GitLabWebhookJobEnvironment environment;
    private GitLabWebhookJobSourcePipeline sourcePipeline;

    private GitLabWebhookJobEventBuilder() {}

    public static GitLabWebhookJobEventBuilder builder() {
        return new GitLabWebhookJobEventBuilder();
    }

    public static GitLabWebhookJobEventBuilder builder(final GitLabWebhookJobEvent from) {
        return new GitLabWebhookJobEventBuilder()
                .objectKind(from.objectKind())
                .ref(from.ref())
                .tag(from.tag())
                .beforeSha(from.beforeSha())
                .sha(from.sha())
                .retriesCount(from.retriesCount())
                .buildId(from.buildId())
                .buildName(from.buildName())
                .buildStage(from.buildStage())
                .buildStatus(from.buildStatus())
                .buildStatusChangedAt(from.buildStatusChangedAt())
                .buildCreatedAt(from.buildCreatedAt())
                .buildStartedAt(from.buildStartedAt())
                .buildFinishedAt(from.buildFinishedAt())
                .buildCreatedAtIso(from.buildCreatedAtIso())
                .buildStartedAtIso(from.buildStartedAtIso())
                .buildFinishedAtIso(from.buildFinishedAtIso())
                .buildStatusChangedAtIso(from.buildStatusChangedAtIso())
                .buildDuration(from.buildDuration())
                .buildQueuedDuration(from.buildQueuedDuration())
                .buildAllowFailure(from.buildAllowFailure())
                .buildFailureReason(from.buildFailureReason())
                .pipelineId(from.pipelineId())
                .runner(from.runner())
                .projectId(from.projectId())
                .projectName(from.projectName())
                .user(from.user())
                .commit(from.commit())
                .repository(from.repository())
                .project(from.project())
                .environment(from.environment())
                .sourcePipeline(from.sourcePipeline());
    }

    public GitLabWebhookJobEventBuilder objectKind(final GitLabWebhookObjectKind objectKind) {
        this.objectKind = objectKind;
        return this;
    }

    public GitLabWebhookJobEventBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabWebhookJobEventBuilder tag(final Boolean tag) {
        this.tag = tag;
        return this;
    }

    public GitLabWebhookJobEventBuilder beforeSha(final String beforeSha) {
        this.beforeSha = beforeSha;
        return this;
    }

    public GitLabWebhookJobEventBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabWebhookJobEventBuilder retriesCount(final Integer retriesCount) {
        this.retriesCount = retriesCount;
        return this;
    }

    public GitLabWebhookJobEventBuilder buildId(final Long buildId) {
        this.buildId = buildId;
        return this;
    }

    public GitLabWebhookJobEventBuilder buildName(final String buildName) {
        this.buildName = buildName;
        return this;
    }

    public GitLabWebhookJobEventBuilder buildStage(final String buildStage) {
        this.buildStage = buildStage;
        return this;
    }

    public GitLabWebhookJobEventBuilder buildStatus(final String buildStatus) {
        this.buildStatus = buildStatus;
        return this;
    }

    public GitLabWebhookJobEventBuilder buildStatusChangedAt(final Instant buildStatusChangedAt) {
        this.buildStatusChangedAt = buildStatusChangedAt;
        return this;
    }

    public GitLabWebhookJobEventBuilder buildCreatedAt(final Instant buildCreatedAt) {
        this.buildCreatedAt = buildCreatedAt;
        return this;
    }

    public GitLabWebhookJobEventBuilder buildStartedAt(final Instant buildStartedAt) {
        this.buildStartedAt = buildStartedAt;
        return this;
    }

    public GitLabWebhookJobEventBuilder buildFinishedAt(final Instant buildFinishedAt) {
        this.buildFinishedAt = buildFinishedAt;
        return this;
    }

    public GitLabWebhookJobEventBuilder buildCreatedAtIso(final Instant buildCreatedAtIso) {
        this.buildCreatedAtIso = buildCreatedAtIso;
        return this;
    }

    public GitLabWebhookJobEventBuilder buildStartedAtIso(final Instant buildStartedAtIso) {
        this.buildStartedAtIso = buildStartedAtIso;
        return this;
    }

    public GitLabWebhookJobEventBuilder buildFinishedAtIso(final Instant buildFinishedAtIso) {
        this.buildFinishedAtIso = buildFinishedAtIso;
        return this;
    }

    public GitLabWebhookJobEventBuilder buildStatusChangedAtIso(final Instant buildStatusChangedAtIso) {
        this.buildStatusChangedAtIso = buildStatusChangedAtIso;
        return this;
    }

    public GitLabWebhookJobEventBuilder buildDuration(final Double buildDuration) {
        this.buildDuration = buildDuration;
        return this;
    }

    public GitLabWebhookJobEventBuilder buildQueuedDuration(final Double buildQueuedDuration) {
        this.buildQueuedDuration = buildQueuedDuration;
        return this;
    }

    public GitLabWebhookJobEventBuilder buildAllowFailure(final Boolean buildAllowFailure) {
        this.buildAllowFailure = buildAllowFailure;
        return this;
    }

    public GitLabWebhookJobEventBuilder buildFailureReason(final String buildFailureReason) {
        this.buildFailureReason = buildFailureReason;
        return this;
    }

    public GitLabWebhookJobEventBuilder pipelineId(final Long pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }

    public GitLabWebhookJobEventBuilder runner(final GitLabWebhookJobRunner runner) {
        this.runner = runner;
        return this;
    }

    public GitLabWebhookJobEventBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWebhookJobEventBuilder projectName(final String projectName) {
        this.projectName = projectName;
        return this;
    }

    public GitLabWebhookJobEventBuilder user(final GitLabWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitLabWebhookJobEventBuilder commit(final GitLabWebhookJobCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitLabWebhookJobEventBuilder repository(final GitLabWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitLabWebhookJobEventBuilder project(final GitLabWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitLabWebhookJobEventBuilder environment(final GitLabWebhookJobEnvironment environment) {
        this.environment = environment;
        return this;
    }

    public GitLabWebhookJobEventBuilder sourcePipeline(final GitLabWebhookJobSourcePipeline sourcePipeline) {
        this.sourcePipeline = sourcePipeline;
        return this;
    }

    public GitLabWebhookJobEvent build() {
        return new GitLabWebhookJobEvent(objectKind, ref, tag, beforeSha, sha, retriesCount, buildId, buildName, buildStage, buildStatus, buildStatusChangedAt, buildCreatedAt, buildStartedAt, buildFinishedAt, buildCreatedAtIso, buildStartedAtIso, buildFinishedAtIso, buildStatusChangedAtIso, buildDuration, buildQueuedDuration, buildAllowFailure, buildFailureReason, pipelineId, runner, projectId, projectName, user, commit, repository, project, environment, sourcePipeline);
    }
}
