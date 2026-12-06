package io.github.piotr_janczukowicz.gitlab.webhook.project;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookProjectOwnerBuilder {

    private String name;
    private String email;

    private GitLabWebhookProjectOwnerBuilder() {}

    public static GitLabWebhookProjectOwnerBuilder builder() {
        return new GitLabWebhookProjectOwnerBuilder();
    }

    public static GitLabWebhookProjectOwnerBuilder builder(final GitLabWebhookProjectOwner from) {
        return new GitLabWebhookProjectOwnerBuilder()
                .name(from.name())
                .email(from.email());
    }

    public GitLabWebhookProjectOwnerBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookProjectOwnerBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabWebhookProjectOwner build() {
        return new GitLabWebhookProjectOwner(name, email);
    }
}
