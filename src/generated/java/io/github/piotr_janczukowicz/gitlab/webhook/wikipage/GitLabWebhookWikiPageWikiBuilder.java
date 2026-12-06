package io.github.piotr_janczukowicz.gitlab.webhook.wikipage;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookWikiPageWikiBuilder {

    private String webUrl;
    private String gitSshUrl;
    private String gitHttpUrl;
    private String pathWithNamespace;
    private String defaultBranch;

    private GitLabWebhookWikiPageWikiBuilder() {}

    public static GitLabWebhookWikiPageWikiBuilder builder() {
        return new GitLabWebhookWikiPageWikiBuilder();
    }

    public static GitLabWebhookWikiPageWikiBuilder builder(final GitLabWebhookWikiPageWiki from) {
        return new GitLabWebhookWikiPageWikiBuilder()
                .webUrl(from.webUrl())
                .gitSshUrl(from.gitSshUrl())
                .gitHttpUrl(from.gitHttpUrl())
                .pathWithNamespace(from.pathWithNamespace())
                .defaultBranch(from.defaultBranch());
    }

    public GitLabWebhookWikiPageWikiBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabWebhookWikiPageWikiBuilder gitSshUrl(final String gitSshUrl) {
        this.gitSshUrl = gitSshUrl;
        return this;
    }

    public GitLabWebhookWikiPageWikiBuilder gitHttpUrl(final String gitHttpUrl) {
        this.gitHttpUrl = gitHttpUrl;
        return this;
    }

    public GitLabWebhookWikiPageWikiBuilder pathWithNamespace(final String pathWithNamespace) {
        this.pathWithNamespace = pathWithNamespace;
        return this;
    }

    public GitLabWebhookWikiPageWikiBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitLabWebhookWikiPageWiki build() {
        return new GitLabWebhookWikiPageWiki(webUrl, gitSshUrl, gitHttpUrl, pathWithNamespace, defaultBranch);
    }
}
