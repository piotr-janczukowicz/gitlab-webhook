package io.github.piotr_janczukowicz.gitlab.webhook.job;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookJobEnvironmentBuilder {

    private String name;
    private GitLabWebhookJobEnvironmentAction action;

    private GitLabWebhookJobEnvironmentBuilder() {}

    public static GitLabWebhookJobEnvironmentBuilder builder() {
        return new GitLabWebhookJobEnvironmentBuilder();
    }

    public static GitLabWebhookJobEnvironmentBuilder builder(final GitLabWebhookJobEnvironment from) {
        return new GitLabWebhookJobEnvironmentBuilder()
                .name(from.name())
                .action(from.action());
    }

    public GitLabWebhookJobEnvironmentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookJobEnvironmentBuilder action(final GitLabWebhookJobEnvironmentAction action) {
        this.action = action;
        return this;
    }

    public GitLabWebhookJobEnvironment build() {
        return new GitLabWebhookJobEnvironment(name, action);
    }
}
