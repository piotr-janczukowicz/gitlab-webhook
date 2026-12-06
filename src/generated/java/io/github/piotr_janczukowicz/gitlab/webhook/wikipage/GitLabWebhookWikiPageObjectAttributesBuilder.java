package io.github.piotr_janczukowicz.gitlab.webhook.wikipage;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookWikiPageObjectAttributesBuilder {

    private String title;
    private String content;
    private String format;
    private String message;
    private String slug;
    private String url;
    private GitLabWebhookWikiPageObjectAttributesAction action;
    private String diffUrl;
    private String versionId;

    private GitLabWebhookWikiPageObjectAttributesBuilder() {}

    public static GitLabWebhookWikiPageObjectAttributesBuilder builder() {
        return new GitLabWebhookWikiPageObjectAttributesBuilder();
    }

    public static GitLabWebhookWikiPageObjectAttributesBuilder builder(final GitLabWebhookWikiPageObjectAttributes from) {
        return new GitLabWebhookWikiPageObjectAttributesBuilder()
                .title(from.title())
                .content(from.content())
                .format(from.format())
                .message(from.message())
                .slug(from.slug())
                .url(from.url())
                .action(from.action())
                .diffUrl(from.diffUrl())
                .versionId(from.versionId());
    }

    public GitLabWebhookWikiPageObjectAttributesBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWebhookWikiPageObjectAttributesBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabWebhookWikiPageObjectAttributesBuilder format(final String format) {
        this.format = format;
        return this;
    }

    public GitLabWebhookWikiPageObjectAttributesBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabWebhookWikiPageObjectAttributesBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitLabWebhookWikiPageObjectAttributesBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWebhookWikiPageObjectAttributesBuilder action(final GitLabWebhookWikiPageObjectAttributesAction action) {
        this.action = action;
        return this;
    }

    public GitLabWebhookWikiPageObjectAttributesBuilder diffUrl(final String diffUrl) {
        this.diffUrl = diffUrl;
        return this;
    }

    public GitLabWebhookWikiPageObjectAttributesBuilder versionId(final String versionId) {
        this.versionId = versionId;
        return this;
    }

    public GitLabWebhookWikiPageObjectAttributes build() {
        return new GitLabWebhookWikiPageObjectAttributes(title, content, format, message, slug, url, action, diffUrl, versionId);
    }
}
