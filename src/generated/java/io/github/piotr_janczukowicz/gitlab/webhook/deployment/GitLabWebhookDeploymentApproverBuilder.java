package io.github.piotr_janczukowicz.gitlab.webhook.deployment;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookDeploymentApproverBuilder {

    private Long id;
    private String name;
    private String username;
    private String avatarUrl;
    private String email;

    private GitLabWebhookDeploymentApproverBuilder() {}

    public static GitLabWebhookDeploymentApproverBuilder builder() {
        return new GitLabWebhookDeploymentApproverBuilder();
    }

    public static GitLabWebhookDeploymentApproverBuilder builder(final GitLabWebhookDeploymentApprover from) {
        return new GitLabWebhookDeploymentApproverBuilder()
                .id(from.id())
                .name(from.name())
                .username(from.username())
                .avatarUrl(from.avatarUrl())
                .email(from.email());
    }

    public GitLabWebhookDeploymentApproverBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookDeploymentApproverBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookDeploymentApproverBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabWebhookDeploymentApproverBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabWebhookDeploymentApproverBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabWebhookDeploymentApprover build() {
        return new GitLabWebhookDeploymentApprover(id, name, username, avatarUrl, email);
    }
}
