package io.github.piotr_janczukowicz.gitlab.webhook.resourceaccesstoken;

import io.github.piotr_janczukowicz.gitlab.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventName;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import java.time.Instant;
import java.time.LocalDate;

final class ResourceAccessTokenCatalogFixtures {

    private ResourceAccessTokenCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitLabWebhookResourceAccessTokenEvent webhookResourceAccessTokenEvent() {
        return GitLabWebhookResourceAccessTokenEventBuilder.builder()
                .objectKind(GitLabWebhookObjectKind.PUSH)
                .project(CommonCatalogFixtures.webhookProject())
                .objectAttributes(webhookResourceAccessTokenObjectAttributes())
                .eventName(GitLabWebhookEventName.PUSH)
                .group(webhookResourceAccessTokenGroup())
                .build();
    }

    static GitLabWebhookResourceAccessTokenGroup webhookResourceAccessTokenGroup() {
        return GitLabWebhookResourceAccessTokenGroupBuilder.builder()
                .groupName("group_name")
                .groupPath("group_path")
                .groupId(3_000_000_000L)
                .fullPath("full_path")
                .build();
    }

    static GitLabWebhookResourceAccessTokenObjectAttributes webhookResourceAccessTokenObjectAttributes() {
        return GitLabWebhookResourceAccessTokenObjectAttributesBuilder.builder()
                .userId(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .id(3_000_000_000L)
                .name("name")
                .expiresAt(LocalDate.parse("2026-01-01"))
                .lastUsedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }
}
