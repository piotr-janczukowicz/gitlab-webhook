package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookPipelineBuildEnvironmentBuilder {

    private String name;
    private GitLabWebhookPipelineBuildEnvironmentAction action;
    private String deploymentTier;

    private GitLabWebhookPipelineBuildEnvironmentBuilder() {}

    public static GitLabWebhookPipelineBuildEnvironmentBuilder builder() {
        return new GitLabWebhookPipelineBuildEnvironmentBuilder();
    }

    public static GitLabWebhookPipelineBuildEnvironmentBuilder builder(final GitLabWebhookPipelineBuildEnvironment from) {
        return new GitLabWebhookPipelineBuildEnvironmentBuilder()
                .name(from.name())
                .action(from.action())
                .deploymentTier(from.deploymentTier());
    }

    public GitLabWebhookPipelineBuildEnvironmentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookPipelineBuildEnvironmentBuilder action(final GitLabWebhookPipelineBuildEnvironmentAction action) {
        this.action = action;
        return this;
    }

    public GitLabWebhookPipelineBuildEnvironmentBuilder deploymentTier(final String deploymentTier) {
        this.deploymentTier = deploymentTier;
        return this;
    }

    public GitLabWebhookPipelineBuildEnvironment build() {
        return new GitLabWebhookPipelineBuildEnvironment(name, action, deploymentTier);
    }
}
