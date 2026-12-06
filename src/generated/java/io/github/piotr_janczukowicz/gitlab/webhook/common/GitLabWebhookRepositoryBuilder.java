package io.github.piotr_janczukowicz.gitlab.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookRepositoryBuilder {

    private String name;
    private String url;
    private String description;
    private String homepage;
    private String gitHttpUrl;
    private String gitSshUrl;
    private Integer visibilityLevel;

    private GitLabWebhookRepositoryBuilder() {}

    public static GitLabWebhookRepositoryBuilder builder() {
        return new GitLabWebhookRepositoryBuilder();
    }

    public static GitLabWebhookRepositoryBuilder builder(final GitLabWebhookRepository from) {
        return new GitLabWebhookRepositoryBuilder()
                .name(from.name())
                .url(from.url())
                .description(from.description())
                .homepage(from.homepage())
                .gitHttpUrl(from.gitHttpUrl())
                .gitSshUrl(from.gitSshUrl())
                .visibilityLevel(from.visibilityLevel());
    }

    public GitLabWebhookRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookRepositoryBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWebhookRepositoryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWebhookRepositoryBuilder homepage(final String homepage) {
        this.homepage = homepage;
        return this;
    }

    public GitLabWebhookRepositoryBuilder gitHttpUrl(final String gitHttpUrl) {
        this.gitHttpUrl = gitHttpUrl;
        return this;
    }

    public GitLabWebhookRepositoryBuilder gitSshUrl(final String gitSshUrl) {
        this.gitSshUrl = gitSshUrl;
        return this;
    }

    public GitLabWebhookRepositoryBuilder visibilityLevel(final Integer visibilityLevel) {
        this.visibilityLevel = visibilityLevel;
        return this;
    }

    public GitLabWebhookRepository build() {
        return new GitLabWebhookRepository(name, url, description, homepage, gitHttpUrl, gitSshUrl, visibilityLevel);
    }
}
