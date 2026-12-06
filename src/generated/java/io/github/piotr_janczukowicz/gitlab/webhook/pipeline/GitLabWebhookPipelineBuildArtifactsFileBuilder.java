package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookPipelineBuildArtifactsFileBuilder {

    private String filename;
    private Long size;

    private GitLabWebhookPipelineBuildArtifactsFileBuilder() {}

    public static GitLabWebhookPipelineBuildArtifactsFileBuilder builder() {
        return new GitLabWebhookPipelineBuildArtifactsFileBuilder();
    }

    public static GitLabWebhookPipelineBuildArtifactsFileBuilder builder(final GitLabWebhookPipelineBuildArtifactsFile from) {
        return new GitLabWebhookPipelineBuildArtifactsFileBuilder()
                .filename(from.filename())
                .size(from.size());
    }

    public GitLabWebhookPipelineBuildArtifactsFileBuilder filename(final String filename) {
        this.filename = filename;
        return this;
    }

    public GitLabWebhookPipelineBuildArtifactsFileBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitLabWebhookPipelineBuildArtifactsFile build() {
        return new GitLabWebhookPipelineBuildArtifactsFile(filename, size);
    }
}
