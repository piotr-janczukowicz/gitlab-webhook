package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;
import java.time.Instant;

@Generated
public final class GitLabWebhookPipelineBuildBuilder {

    private Long id;
    private String stage;
    private String name;
    private String status;
    private Instant createdAt;
    private Instant startedAt;
    private Instant finishedAt;
    private Double duration;
    private Double queuedDuration;
    private String failureReason;
    private Integer exitCode;
    private String when;
    private Boolean manual;
    private Boolean allowFailure;
    private GitLabWebhookUser user;
    private GitLabWebhookPipelineBuildRunner runner;
    private GitLabWebhookPipelineBuildArtifactsFile artifactsFile;
    private GitLabWebhookPipelineBuildEnvironment environment;

    private GitLabWebhookPipelineBuildBuilder() {}

    public static GitLabWebhookPipelineBuildBuilder builder() {
        return new GitLabWebhookPipelineBuildBuilder();
    }

    public static GitLabWebhookPipelineBuildBuilder builder(final GitLabWebhookPipelineBuild from) {
        return new GitLabWebhookPipelineBuildBuilder()
                .id(from.id())
                .stage(from.stage())
                .name(from.name())
                .status(from.status())
                .createdAt(from.createdAt())
                .startedAt(from.startedAt())
                .finishedAt(from.finishedAt())
                .duration(from.duration())
                .queuedDuration(from.queuedDuration())
                .failureReason(from.failureReason())
                .exitCode(from.exitCode())
                .when(from.when())
                .manual(from.manual())
                .allowFailure(from.allowFailure())
                .user(from.user())
                .runner(from.runner())
                .artifactsFile(from.artifactsFile())
                .environment(from.environment());
    }

    public GitLabWebhookPipelineBuildBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookPipelineBuildBuilder stage(final String stage) {
        this.stage = stage;
        return this;
    }

    public GitLabWebhookPipelineBuildBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookPipelineBuildBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabWebhookPipelineBuildBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookPipelineBuildBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitLabWebhookPipelineBuildBuilder finishedAt(final Instant finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }

    public GitLabWebhookPipelineBuildBuilder duration(final Double duration) {
        this.duration = duration;
        return this;
    }

    public GitLabWebhookPipelineBuildBuilder queuedDuration(final Double queuedDuration) {
        this.queuedDuration = queuedDuration;
        return this;
    }

    public GitLabWebhookPipelineBuildBuilder failureReason(final String failureReason) {
        this.failureReason = failureReason;
        return this;
    }

    public GitLabWebhookPipelineBuildBuilder exitCode(final Integer exitCode) {
        this.exitCode = exitCode;
        return this;
    }

    public GitLabWebhookPipelineBuildBuilder when(final String when) {
        this.when = when;
        return this;
    }

    public GitLabWebhookPipelineBuildBuilder manual(final Boolean manual) {
        this.manual = manual;
        return this;
    }

    public GitLabWebhookPipelineBuildBuilder allowFailure(final Boolean allowFailure) {
        this.allowFailure = allowFailure;
        return this;
    }

    public GitLabWebhookPipelineBuildBuilder user(final GitLabWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitLabWebhookPipelineBuildBuilder runner(final GitLabWebhookPipelineBuildRunner runner) {
        this.runner = runner;
        return this;
    }

    public GitLabWebhookPipelineBuildBuilder artifactsFile(final GitLabWebhookPipelineBuildArtifactsFile artifactsFile) {
        this.artifactsFile = artifactsFile;
        return this;
    }

    public GitLabWebhookPipelineBuildBuilder environment(final GitLabWebhookPipelineBuildEnvironment environment) {
        this.environment = environment;
        return this;
    }

    public GitLabWebhookPipelineBuild build() {
        return new GitLabWebhookPipelineBuild(id, stage, name, status, createdAt, startedAt, finishedAt, duration, queuedDuration, failureReason, exitCode, when, manual, allowFailure, user, runner, artifactsFile, environment);
    }
}
