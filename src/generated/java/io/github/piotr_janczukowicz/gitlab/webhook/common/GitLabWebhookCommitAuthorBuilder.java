package io.github.piotr_janczukowicz.gitlab.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookCommitAuthorBuilder {

    private String name;
    private String email;

    private GitLabWebhookCommitAuthorBuilder() {}

    public static GitLabWebhookCommitAuthorBuilder builder() {
        return new GitLabWebhookCommitAuthorBuilder();
    }

    public static GitLabWebhookCommitAuthorBuilder builder(final GitLabWebhookCommitAuthor from) {
        return new GitLabWebhookCommitAuthorBuilder()
                .name(from.name())
                .email(from.email());
    }

    public GitLabWebhookCommitAuthorBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookCommitAuthorBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabWebhookCommitAuthor build() {
        return new GitLabWebhookCommitAuthor(name, email);
    }
}
