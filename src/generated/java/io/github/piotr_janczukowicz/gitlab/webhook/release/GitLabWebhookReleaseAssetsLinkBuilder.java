package io.github.piotr_janczukowicz.gitlab.webhook.release;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookReleaseAssetsLinkBuilder {

    private Long id;
    private String linkType;
    private String name;
    private String url;

    private GitLabWebhookReleaseAssetsLinkBuilder() {}

    public static GitLabWebhookReleaseAssetsLinkBuilder builder() {
        return new GitLabWebhookReleaseAssetsLinkBuilder();
    }

    public static GitLabWebhookReleaseAssetsLinkBuilder builder(final GitLabWebhookReleaseAssetsLink from) {
        return new GitLabWebhookReleaseAssetsLinkBuilder()
                .id(from.id())
                .linkType(from.linkType())
                .name(from.name())
                .url(from.url());
    }

    public GitLabWebhookReleaseAssetsLinkBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookReleaseAssetsLinkBuilder linkType(final String linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabWebhookReleaseAssetsLinkBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookReleaseAssetsLinkBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWebhookReleaseAssetsLink build() {
        return new GitLabWebhookReleaseAssetsLink(id, linkType, name, url);
    }
}
