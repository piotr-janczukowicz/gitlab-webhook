package io.github.piotr_janczukowicz.gitlab.webhook.job;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabWebhookJobCommitBuilder {

    private Long id;
    private String name;
    private String sha;
    private String message;
    private String authorName;
    private String authorEmail;
    private String authorUrl;
    private String status;
    private Double duration;
    private Instant startedAt;
    private Instant finishedAt;
    private Instant startedAtIso;
    private Instant finishedAtIso;

    private GitLabWebhookJobCommitBuilder() {}

    public static GitLabWebhookJobCommitBuilder builder() {
        return new GitLabWebhookJobCommitBuilder();
    }

    public static GitLabWebhookJobCommitBuilder builder(final GitLabWebhookJobCommit from) {
        return new GitLabWebhookJobCommitBuilder()
                .id(from.id())
                .name(from.name())
                .sha(from.sha())
                .message(from.message())
                .authorName(from.authorName())
                .authorEmail(from.authorEmail())
                .authorUrl(from.authorUrl())
                .status(from.status())
                .duration(from.duration())
                .startedAt(from.startedAt())
                .finishedAt(from.finishedAt())
                .startedAtIso(from.startedAtIso())
                .finishedAtIso(from.finishedAtIso());
    }

    public GitLabWebhookJobCommitBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookJobCommitBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookJobCommitBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabWebhookJobCommitBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabWebhookJobCommitBuilder authorName(final String authorName) {
        this.authorName = authorName;
        return this;
    }

    public GitLabWebhookJobCommitBuilder authorEmail(final String authorEmail) {
        this.authorEmail = authorEmail;
        return this;
    }

    public GitLabWebhookJobCommitBuilder authorUrl(final String authorUrl) {
        this.authorUrl = authorUrl;
        return this;
    }

    public GitLabWebhookJobCommitBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabWebhookJobCommitBuilder duration(final Double duration) {
        this.duration = duration;
        return this;
    }

    public GitLabWebhookJobCommitBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitLabWebhookJobCommitBuilder finishedAt(final Instant finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }

    public GitLabWebhookJobCommitBuilder startedAtIso(final Instant startedAtIso) {
        this.startedAtIso = startedAtIso;
        return this;
    }

    public GitLabWebhookJobCommitBuilder finishedAtIso(final Instant finishedAtIso) {
        this.finishedAtIso = finishedAtIso;
        return this;
    }

    public GitLabWebhookJobCommit build() {
        return new GitLabWebhookJobCommit(id, name, sha, message, authorName, authorEmail, authorUrl, status, duration, startedAt, finishedAt, startedAtIso, finishedAtIso);
    }
}
