package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWebhookPipelineBuildRunnerBuilder {

    private Long id;
    private String description;
    private String runnerType;
    private Boolean active;
    private Boolean isShared;
    private List<String> tags;

    private GitLabWebhookPipelineBuildRunnerBuilder() {}

    public static GitLabWebhookPipelineBuildRunnerBuilder builder() {
        return new GitLabWebhookPipelineBuildRunnerBuilder();
    }

    public static GitLabWebhookPipelineBuildRunnerBuilder builder(final GitLabWebhookPipelineBuildRunner from) {
        return new GitLabWebhookPipelineBuildRunnerBuilder()
                .id(from.id())
                .description(from.description())
                .runnerType(from.runnerType())
                .active(from.active())
                .isShared(from.isShared())
                .tags(from.tags());
    }

    public GitLabWebhookPipelineBuildRunnerBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookPipelineBuildRunnerBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWebhookPipelineBuildRunnerBuilder runnerType(final String runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitLabWebhookPipelineBuildRunnerBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabWebhookPipelineBuildRunnerBuilder isShared(final Boolean isShared) {
        this.isShared = isShared;
        return this;
    }

    public GitLabWebhookPipelineBuildRunnerBuilder tags(final List<String> tags) {
        this.tags = tags;
        return this;
    }

    public GitLabWebhookPipelineBuildRunner build() {
        return new GitLabWebhookPipelineBuildRunner(id, description, runnerType, active, isShared, tags);
    }
}
