package io.github.piotr_janczukowicz.gitlab.webhook.job;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWebhookJobRunnerBuilder {

    private Long id;
    private String description;
    private String runnerType;
    private Boolean active;
    private Boolean isShared;
    private List<String> tags;

    private GitLabWebhookJobRunnerBuilder() {}

    public static GitLabWebhookJobRunnerBuilder builder() {
        return new GitLabWebhookJobRunnerBuilder();
    }

    public static GitLabWebhookJobRunnerBuilder builder(final GitLabWebhookJobRunner from) {
        return new GitLabWebhookJobRunnerBuilder()
                .id(from.id())
                .description(from.description())
                .runnerType(from.runnerType())
                .active(from.active())
                .isShared(from.isShared())
                .tags(from.tags());
    }

    public GitLabWebhookJobRunnerBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookJobRunnerBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWebhookJobRunnerBuilder runnerType(final String runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitLabWebhookJobRunnerBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabWebhookJobRunnerBuilder isShared(final Boolean isShared) {
        this.isShared = isShared;
        return this;
    }

    public GitLabWebhookJobRunnerBuilder tags(final List<String> tags) {
        this.tags = tags;
        return this;
    }

    public GitLabWebhookJobRunner build() {
        return new GitLabWebhookJobRunner(id, description, runnerType, active, isShared, tags);
    }
}
