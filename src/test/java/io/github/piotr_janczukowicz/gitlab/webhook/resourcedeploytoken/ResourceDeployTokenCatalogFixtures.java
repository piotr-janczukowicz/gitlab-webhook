package io.github.piotr_janczukowicz.gitlab.webhook.resourcedeploytoken;

import io.github.piotr_janczukowicz.gitlab.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventName;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import java.time.Instant;

final class ResourceDeployTokenCatalogFixtures {

    private ResourceDeployTokenCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitLabWebhookResourceDeployTokenEvent webhookResourceDeployTokenEvent() {
        return GitLabWebhookResourceDeployTokenEventBuilder.builder()
                .objectKind(GitLabWebhookObjectKind.PUSH)
                .project(CommonCatalogFixtures.webhookProject())
                .objectAttributes(webhookResourceDeployTokenObjectAttributes())
                .eventName(GitLabWebhookEventName.PUSH)
                .interval("interval")
                .build();
    }

    static GitLabWebhookResourceDeployTokenObjectAttributes webhookResourceDeployTokenObjectAttributes() {
        return GitLabWebhookResourceDeployTokenObjectAttributesBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .username("username")
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .revoked(true)
                .deployTokenType("deploy_token_type")
                .build();
    }
}
