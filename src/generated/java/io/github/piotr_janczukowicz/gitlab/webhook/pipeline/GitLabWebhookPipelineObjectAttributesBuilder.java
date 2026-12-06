package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabWebhookPipelineObjectAttributesBuilder {

    private Long id;
    private Integer iid;
    private String name;
    private String ref;
    private Boolean tag;
    private String sha;
    private String beforeSha;
    private String source;
    private String status;
    private String detailedStatus;
    private List<String> stages;
    private Instant createdAt;
    private Instant finishedAt;
    private Integer duration;
    private Integer queuedDuration;
    private Boolean protectedRef;
    private Boolean defaultBranch;
    private List<GitLabWebhookPipelineObjectAttributesVariable> variables;
    private String url;
    private Long rootPipelineId;

    private GitLabWebhookPipelineObjectAttributesBuilder() {}

    public static GitLabWebhookPipelineObjectAttributesBuilder builder() {
        return new GitLabWebhookPipelineObjectAttributesBuilder();
    }

    public static GitLabWebhookPipelineObjectAttributesBuilder builder(final GitLabWebhookPipelineObjectAttributes from) {
        return new GitLabWebhookPipelineObjectAttributesBuilder()
                .id(from.id())
                .iid(from.iid())
                .name(from.name())
                .ref(from.ref())
                .tag(from.tag())
                .sha(from.sha())
                .beforeSha(from.beforeSha())
                .source(from.source())
                .status(from.status())
                .detailedStatus(from.detailedStatus())
                .stages(from.stages())
                .createdAt(from.createdAt())
                .finishedAt(from.finishedAt())
                .duration(from.duration())
                .queuedDuration(from.queuedDuration())
                .protectedRef(from.protectedRef())
                .defaultBranch(from.defaultBranch())
                .variables(from.variables())
                .url(from.url())
                .rootPipelineId(from.rootPipelineId());
    }

    public GitLabWebhookPipelineObjectAttributesBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesBuilder iid(final Integer iid) {
        this.iid = iid;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesBuilder tag(final Boolean tag) {
        this.tag = tag;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesBuilder beforeSha(final String beforeSha) {
        this.beforeSha = beforeSha;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesBuilder detailedStatus(final String detailedStatus) {
        this.detailedStatus = detailedStatus;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesBuilder stages(final List<String> stages) {
        this.stages = stages;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesBuilder finishedAt(final Instant finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesBuilder duration(final Integer duration) {
        this.duration = duration;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesBuilder queuedDuration(final Integer queuedDuration) {
        this.queuedDuration = queuedDuration;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesBuilder protectedRef(final Boolean protectedRef) {
        this.protectedRef = protectedRef;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesBuilder defaultBranch(final Boolean defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesBuilder variables(final List<GitLabWebhookPipelineObjectAttributesVariable> variables) {
        this.variables = variables;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesBuilder rootPipelineId(final Long rootPipelineId) {
        this.rootPipelineId = rootPipelineId;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributes build() {
        return new GitLabWebhookPipelineObjectAttributes(id, iid, name, ref, tag, sha, beforeSha, source, status, detailedStatus, stages, createdAt, finishedAt, duration, queuedDuration, protectedRef, defaultBranch, variables, url, rootPipelineId);
    }
}
