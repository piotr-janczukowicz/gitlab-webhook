package io.github.piotr_janczukowicz.gitlab.webhook.job;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;

@Generated
public final class GitLabWebhookJobSourcePipelineBuilder {

    private GitLabWebhookProject project;
    private Long pipelineId;
    private Long jobId;

    private GitLabWebhookJobSourcePipelineBuilder() {}

    public static GitLabWebhookJobSourcePipelineBuilder builder() {
        return new GitLabWebhookJobSourcePipelineBuilder();
    }

    public static GitLabWebhookJobSourcePipelineBuilder builder(final GitLabWebhookJobSourcePipeline from) {
        return new GitLabWebhookJobSourcePipelineBuilder()
                .project(from.project())
                .pipelineId(from.pipelineId())
                .jobId(from.jobId());
    }

    public GitLabWebhookJobSourcePipelineBuilder project(final GitLabWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitLabWebhookJobSourcePipelineBuilder pipelineId(final Long pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }

    public GitLabWebhookJobSourcePipelineBuilder jobId(final Long jobId) {
        this.jobId = jobId;
        return this;
    }

    public GitLabWebhookJobSourcePipeline build() {
        return new GitLabWebhookJobSourcePipeline(project, pipelineId, jobId);
    }
}
