package io.github.piotr_janczukowicz.gitlab.webhook.release;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookReleaseAssetsSourceBuilder {

    private String format;
    private String url;

    private GitLabWebhookReleaseAssetsSourceBuilder() {}

    public static GitLabWebhookReleaseAssetsSourceBuilder builder() {
        return new GitLabWebhookReleaseAssetsSourceBuilder();
    }

    public static GitLabWebhookReleaseAssetsSourceBuilder builder(final GitLabWebhookReleaseAssetsSource from) {
        return new GitLabWebhookReleaseAssetsSourceBuilder()
                .format(from.format())
                .url(from.url());
    }

    public GitLabWebhookReleaseAssetsSourceBuilder format(final String format) {
        this.format = format;
        return this;
    }

    public GitLabWebhookReleaseAssetsSourceBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWebhookReleaseAssetsSource build() {
        return new GitLabWebhookReleaseAssetsSource(format, url);
    }
}
