package io.github.piotr_janczukowicz.gitlab.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookUserBuilder {

    private Long id;
    private String name;
    private String username;
    private String avatarUrl;
    private String email;
    private String state;
    private Boolean reRequested;

    private GitLabWebhookUserBuilder() {}

    public static GitLabWebhookUserBuilder builder() {
        return new GitLabWebhookUserBuilder();
    }

    public static GitLabWebhookUserBuilder builder(final GitLabWebhookUser from) {
        return new GitLabWebhookUserBuilder()
                .id(from.id())
                .name(from.name())
                .username(from.username())
                .avatarUrl(from.avatarUrl())
                .email(from.email())
                .state(from.state())
                .reRequested(from.reRequested());
    }

    public GitLabWebhookUserBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookUserBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookUserBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabWebhookUserBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabWebhookUserBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabWebhookUserBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabWebhookUserBuilder reRequested(final Boolean reRequested) {
        this.reRequested = reRequested;
        return this;
    }

    public GitLabWebhookUser build() {
        return new GitLabWebhookUser(id, name, username, avatarUrl, email, state, reRequested);
    }
}
