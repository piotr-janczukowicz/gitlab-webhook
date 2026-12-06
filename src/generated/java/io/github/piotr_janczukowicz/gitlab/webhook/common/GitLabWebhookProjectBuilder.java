package io.github.piotr_janczukowicz.gitlab.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookProjectBuilder {

    private Long id;
    private String name;
    private String description;
    private String webUrl;
    private String avatarUrl;
    private String gitSshUrl;
    private String gitHttpUrl;
    private String namespace;
    private Integer visibilityLevel;
    private String pathWithNamespace;
    private String defaultBranch;
    private String ciConfigPath;
    private String homepage;
    private String url;
    private String sshUrl;
    private String httpUrl;

    private GitLabWebhookProjectBuilder() {}

    public static GitLabWebhookProjectBuilder builder() {
        return new GitLabWebhookProjectBuilder();
    }

    public static GitLabWebhookProjectBuilder builder(final GitLabWebhookProject from) {
        return new GitLabWebhookProjectBuilder()
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .webUrl(from.webUrl())
                .avatarUrl(from.avatarUrl())
                .gitSshUrl(from.gitSshUrl())
                .gitHttpUrl(from.gitHttpUrl())
                .namespace(from.namespace())
                .visibilityLevel(from.visibilityLevel())
                .pathWithNamespace(from.pathWithNamespace())
                .defaultBranch(from.defaultBranch())
                .ciConfigPath(from.ciConfigPath())
                .homepage(from.homepage())
                .url(from.url())
                .sshUrl(from.sshUrl())
                .httpUrl(from.httpUrl());
    }

    public GitLabWebhookProjectBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookProjectBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookProjectBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWebhookProjectBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabWebhookProjectBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabWebhookProjectBuilder gitSshUrl(final String gitSshUrl) {
        this.gitSshUrl = gitSshUrl;
        return this;
    }

    public GitLabWebhookProjectBuilder gitHttpUrl(final String gitHttpUrl) {
        this.gitHttpUrl = gitHttpUrl;
        return this;
    }

    public GitLabWebhookProjectBuilder namespace(final String namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitLabWebhookProjectBuilder visibilityLevel(final Integer visibilityLevel) {
        this.visibilityLevel = visibilityLevel;
        return this;
    }

    public GitLabWebhookProjectBuilder pathWithNamespace(final String pathWithNamespace) {
        this.pathWithNamespace = pathWithNamespace;
        return this;
    }

    public GitLabWebhookProjectBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitLabWebhookProjectBuilder ciConfigPath(final String ciConfigPath) {
        this.ciConfigPath = ciConfigPath;
        return this;
    }

    public GitLabWebhookProjectBuilder homepage(final String homepage) {
        this.homepage = homepage;
        return this;
    }

    public GitLabWebhookProjectBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWebhookProjectBuilder sshUrl(final String sshUrl) {
        this.sshUrl = sshUrl;
        return this;
    }

    public GitLabWebhookProjectBuilder httpUrl(final String httpUrl) {
        this.httpUrl = httpUrl;
        return this;
    }

    public GitLabWebhookProject build() {
        return new GitLabWebhookProject(id, name, description, webUrl, avatarUrl, gitSshUrl, gitHttpUrl, namespace, visibilityLevel, pathWithNamespace, defaultBranch, ciConfigPath, homepage, url, sshUrl, httpUrl);
    }
}
