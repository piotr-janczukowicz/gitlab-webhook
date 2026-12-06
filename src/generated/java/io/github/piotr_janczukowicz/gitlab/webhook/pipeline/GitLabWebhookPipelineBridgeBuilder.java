package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;
import java.time.Instant;

@Generated
public final class GitLabWebhookPipelineBridgeBuilder {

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
    private GitLabWebhookPipelineBuildEnvironment environment;
    private Boolean bridge;

    private GitLabWebhookPipelineBridgeBuilder() {}

    public static GitLabWebhookPipelineBridgeBuilder builder() {
        return new GitLabWebhookPipelineBridgeBuilder();
    }

    public static GitLabWebhookPipelineBridgeBuilder builder(final GitLabWebhookPipelineBridge from) {
        return new GitLabWebhookPipelineBridgeBuilder()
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
                .environment(from.environment())
                .bridge(from.bridge());
    }

    public GitLabWebhookPipelineBridgeBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookPipelineBridgeBuilder stage(final String stage) {
        this.stage = stage;
        return this;
    }

    public GitLabWebhookPipelineBridgeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookPipelineBridgeBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabWebhookPipelineBridgeBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookPipelineBridgeBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitLabWebhookPipelineBridgeBuilder finishedAt(final Instant finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }

    public GitLabWebhookPipelineBridgeBuilder duration(final Double duration) {
        this.duration = duration;
        return this;
    }

    public GitLabWebhookPipelineBridgeBuilder queuedDuration(final Double queuedDuration) {
        this.queuedDuration = queuedDuration;
        return this;
    }

    public GitLabWebhookPipelineBridgeBuilder failureReason(final String failureReason) {
        this.failureReason = failureReason;
        return this;
    }

    public GitLabWebhookPipelineBridgeBuilder exitCode(final Integer exitCode) {
        this.exitCode = exitCode;
        return this;
    }

    public GitLabWebhookPipelineBridgeBuilder when(final String when) {
        this.when = when;
        return this;
    }

    public GitLabWebhookPipelineBridgeBuilder manual(final Boolean manual) {
        this.manual = manual;
        return this;
    }

    public GitLabWebhookPipelineBridgeBuilder allowFailure(final Boolean allowFailure) {
        this.allowFailure = allowFailure;
        return this;
    }

    public GitLabWebhookPipelineBridgeBuilder user(final GitLabWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitLabWebhookPipelineBridgeBuilder runner(final GitLabWebhookPipelineBuildRunner runner) {
        this.runner = runner;
        return this;
    }

    public GitLabWebhookPipelineBridgeBuilder environment(final GitLabWebhookPipelineBuildEnvironment environment) {
        this.environment = environment;
        return this;
    }

    public GitLabWebhookPipelineBridgeBuilder bridge(final Boolean bridge) {
        this.bridge = bridge;
        return this;
    }

    public GitLabWebhookPipelineBridge build() {
        return new GitLabWebhookPipelineBridge(id, stage, name, status, createdAt, startedAt, finishedAt, duration, queuedDuration, failureReason, exitCode, when, manual, allowFailure, user, runner, environment, bridge);
    }
}
