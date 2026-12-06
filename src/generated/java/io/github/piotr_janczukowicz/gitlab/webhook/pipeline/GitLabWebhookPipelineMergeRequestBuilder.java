package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookPipelineMergeRequestBuilder {

    private Long id;
    private Integer iid;
    private String title;
    private String sourceBranch;
    private Long sourceProjectId;
    private String targetBranch;
    private Long targetProjectId;
    private String state;
    private String mergeStatus;
    private String detailedMergeStatus;
    private String url;

    private GitLabWebhookPipelineMergeRequestBuilder() {}

    public static GitLabWebhookPipelineMergeRequestBuilder builder() {
        return new GitLabWebhookPipelineMergeRequestBuilder();
    }

    public static GitLabWebhookPipelineMergeRequestBuilder builder(final GitLabWebhookPipelineMergeRequest from) {
        return new GitLabWebhookPipelineMergeRequestBuilder()
                .id(from.id())
                .iid(from.iid())
                .title(from.title())
                .sourceBranch(from.sourceBranch())
                .sourceProjectId(from.sourceProjectId())
                .targetBranch(from.targetBranch())
                .targetProjectId(from.targetProjectId())
                .state(from.state())
                .mergeStatus(from.mergeStatus())
                .detailedMergeStatus(from.detailedMergeStatus())
                .url(from.url());
    }

    public GitLabWebhookPipelineMergeRequestBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookPipelineMergeRequestBuilder iid(final Integer iid) {
        this.iid = iid;
        return this;
    }

    public GitLabWebhookPipelineMergeRequestBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWebhookPipelineMergeRequestBuilder sourceBranch(final String sourceBranch) {
        this.sourceBranch = sourceBranch;
        return this;
    }

    public GitLabWebhookPipelineMergeRequestBuilder sourceProjectId(final Long sourceProjectId) {
        this.sourceProjectId = sourceProjectId;
        return this;
    }

    public GitLabWebhookPipelineMergeRequestBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabWebhookPipelineMergeRequestBuilder targetProjectId(final Long targetProjectId) {
        this.targetProjectId = targetProjectId;
        return this;
    }

    public GitLabWebhookPipelineMergeRequestBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabWebhookPipelineMergeRequestBuilder mergeStatus(final String mergeStatus) {
        this.mergeStatus = mergeStatus;
        return this;
    }

    public GitLabWebhookPipelineMergeRequestBuilder detailedMergeStatus(final String detailedMergeStatus) {
        this.detailedMergeStatus = detailedMergeStatus;
        return this;
    }

    public GitLabWebhookPipelineMergeRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWebhookPipelineMergeRequest build() {
        return new GitLabWebhookPipelineMergeRequest(id, iid, title, sourceBranch, sourceProjectId, targetBranch, targetProjectId, state, mergeStatus, detailedMergeStatus, url);
    }
}
