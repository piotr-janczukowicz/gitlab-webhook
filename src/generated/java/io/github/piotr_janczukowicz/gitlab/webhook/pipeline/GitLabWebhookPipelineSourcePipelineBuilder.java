package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;

@Generated
public final class GitLabWebhookPipelineSourcePipelineBuilder {

    private GitLabWebhookProject project;
    private Long pipelineId;
    private Long jobId;
    private Long bridgeId;

    private GitLabWebhookPipelineSourcePipelineBuilder() {}

    public static GitLabWebhookPipelineSourcePipelineBuilder builder() {
        return new GitLabWebhookPipelineSourcePipelineBuilder();
    }

    public static GitLabWebhookPipelineSourcePipelineBuilder builder(final GitLabWebhookPipelineSourcePipeline from) {
        return new GitLabWebhookPipelineSourcePipelineBuilder()
                .project(from.project())
                .pipelineId(from.pipelineId())
                .jobId(from.jobId())
                .bridgeId(from.bridgeId());
    }

    public GitLabWebhookPipelineSourcePipelineBuilder project(final GitLabWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitLabWebhookPipelineSourcePipelineBuilder pipelineId(final Long pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }

    public GitLabWebhookPipelineSourcePipelineBuilder jobId(final Long jobId) {
        this.jobId = jobId;
        return this;
    }

    public GitLabWebhookPipelineSourcePipelineBuilder bridgeId(final Long bridgeId) {
        this.bridgeId = bridgeId;
        return this;
    }

    public GitLabWebhookPipelineSourcePipeline build() {
        return new GitLabWebhookPipelineSourcePipeline(project, pipelineId, jobId, bridgeId);
    }
}
