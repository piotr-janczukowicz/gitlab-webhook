package io.github.piotr_janczukowicz.gitlab.webhook.subgroup;

import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventName;
import java.time.Instant;

final class SubgroupCatalogFixtures {

    private SubgroupCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitLabWebhookSubgroupEvent webhookSubgroupEvent() {
        return GitLabWebhookSubgroupEventBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .eventName(GitLabWebhookEventName.PUSH)
                .name("name")
                .path("path")
                .fullPath("full_path")
                .groupId(3_000_000_000L)
                .parentGroupId(3_000_000_000L)
                .parentName("parent_name")
                .parentPath("parent_path")
                .parentFullPath("parent_full_path")
                .build();
    }
}
