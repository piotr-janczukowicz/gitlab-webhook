package io.github.piotr_janczukowicz.gitlab.webhook.release;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWebhookReleaseAssetsBuilder {

    private Integer count;
    private List<GitLabWebhookReleaseAssetsLink> links;
    private List<GitLabWebhookReleaseAssetsSource> sources;

    private GitLabWebhookReleaseAssetsBuilder() {}

    public static GitLabWebhookReleaseAssetsBuilder builder() {
        return new GitLabWebhookReleaseAssetsBuilder();
    }

    public static GitLabWebhookReleaseAssetsBuilder builder(final GitLabWebhookReleaseAssets from) {
        return new GitLabWebhookReleaseAssetsBuilder()
                .count(from.count())
                .links(from.links())
                .sources(from.sources());
    }

    public GitLabWebhookReleaseAssetsBuilder count(final Integer count) {
        this.count = count;
        return this;
    }

    public GitLabWebhookReleaseAssetsBuilder links(final List<GitLabWebhookReleaseAssetsLink> links) {
        this.links = links;
        return this;
    }

    public GitLabWebhookReleaseAssetsBuilder sources(final List<GitLabWebhookReleaseAssetsSource> sources) {
        this.sources = sources;
        return this;
    }

    public GitLabWebhookReleaseAssets build() {
        return new GitLabWebhookReleaseAssets(count, links, sources);
    }
}
