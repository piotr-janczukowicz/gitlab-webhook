package io.github.piotr_janczukowicz.gitlab.webhook.release;

import io.github.piotr_janczukowicz.gitlab.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import java.time.Instant;
import java.util.List;

final class ReleaseCatalogFixtures {

    private ReleaseCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitLabWebhookReleaseAssets webhookReleaseAssets() {
        return GitLabWebhookReleaseAssetsBuilder.builder()
                .count(1)
                .links(List.of(webhookReleaseAssetsLink()))
                .sources(List.of(webhookReleaseAssetsSource()))
                .build();
    }

    static GitLabWebhookReleaseAssetsLink webhookReleaseAssetsLink() {
        return GitLabWebhookReleaseAssetsLinkBuilder.builder()
                .id(3_000_000_000L)
                .linkType("link_type")
                .name("name")
                .url("url")
                .build();
    }

    static GitLabWebhookReleaseAssetsSource webhookReleaseAssetsSource() {
        return GitLabWebhookReleaseAssetsSourceBuilder.builder()
                .format("format")
                .url("url")
                .build();
    }

    static GitLabWebhookReleaseEvent webhookReleaseEvent() {
        return GitLabWebhookReleaseEventBuilder.builder()
                .id(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .name("name")
                .releasedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .tag("tag")
                .objectKind(GitLabWebhookObjectKind.PUSH)
                .project(CommonCatalogFixtures.webhookProject())
                .url("url")
                .action(GitLabWebhookReleaseAction.CREATE)
                .assets(webhookReleaseAssets())
                .commit(CommonCatalogFixtures.webhookCommit())
                .build();
    }
}
