package io.github.piotr_janczukowicz.gitlab.webhook.note;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookCommit;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookLabel;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabWebhookNoteMergeRequestBuilder {

    private Long id;
    private String targetBranch;
    private String sourceBranch;
    private Long sourceProjectId;
    private Long authorId;
    private Long assigneeId;
    private String title;
    private Instant createdAt;
    private Instant updatedAt;
    private Long milestoneId;
    private String state;
    private String mergeStatus;
    private Long targetProjectId;
    private Integer iid;
    private String description;
    private Integer position;
    private List<GitLabWebhookLabel> labels;
    private GitLabWebhookProject source;
    private GitLabWebhookProject target;
    private GitLabWebhookCommit lastCommit;
    private Boolean workInProgress;
    private Boolean draft;
    private GitLabWebhookUser assignee;
    private String detailedMergeStatus;

    private GitLabWebhookNoteMergeRequestBuilder() {}

    public static GitLabWebhookNoteMergeRequestBuilder builder() {
        return new GitLabWebhookNoteMergeRequestBuilder();
    }

    public static GitLabWebhookNoteMergeRequestBuilder builder(final GitLabWebhookNoteMergeRequest from) {
        return new GitLabWebhookNoteMergeRequestBuilder()
                .id(from.id())
                .targetBranch(from.targetBranch())
                .sourceBranch(from.sourceBranch())
                .sourceProjectId(from.sourceProjectId())
                .authorId(from.authorId())
                .assigneeId(from.assigneeId())
                .title(from.title())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .milestoneId(from.milestoneId())
                .state(from.state())
                .mergeStatus(from.mergeStatus())
                .targetProjectId(from.targetProjectId())
                .iid(from.iid())
                .description(from.description())
                .position(from.position())
                .labels(from.labels())
                .source(from.source())
                .target(from.target())
                .lastCommit(from.lastCommit())
                .workInProgress(from.workInProgress())
                .draft(from.draft())
                .assignee(from.assignee())
                .detailedMergeStatus(from.detailedMergeStatus());
    }

    public GitLabWebhookNoteMergeRequestBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder sourceBranch(final String sourceBranch) {
        this.sourceBranch = sourceBranch;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder sourceProjectId(final Long sourceProjectId) {
        this.sourceProjectId = sourceProjectId;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder assigneeId(final Long assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder milestoneId(final Long milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder mergeStatus(final String mergeStatus) {
        this.mergeStatus = mergeStatus;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder targetProjectId(final Long targetProjectId) {
        this.targetProjectId = targetProjectId;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder iid(final Integer iid) {
        this.iid = iid;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder labels(final List<GitLabWebhookLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder source(final GitLabWebhookProject source) {
        this.source = source;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder target(final GitLabWebhookProject target) {
        this.target = target;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder lastCommit(final GitLabWebhookCommit lastCommit) {
        this.lastCommit = lastCommit;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder workInProgress(final Boolean workInProgress) {
        this.workInProgress = workInProgress;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder assignee(final GitLabWebhookUser assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitLabWebhookNoteMergeRequestBuilder detailedMergeStatus(final String detailedMergeStatus) {
        this.detailedMergeStatus = detailedMergeStatus;
        return this;
    }

    public GitLabWebhookNoteMergeRequest build() {
        return new GitLabWebhookNoteMergeRequest(id, targetBranch, sourceBranch, sourceProjectId, authorId, assigneeId, title, createdAt, updatedAt, milestoneId, state, mergeStatus, targetProjectId, iid, description, position, labels, source, target, lastCommit, workInProgress, draft, assignee, detailedMergeStatus);
    }
}
