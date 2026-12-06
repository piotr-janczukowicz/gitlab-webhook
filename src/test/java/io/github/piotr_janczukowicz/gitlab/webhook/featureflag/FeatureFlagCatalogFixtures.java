package io.github.piotr_janczukowicz.gitlab.webhook.featureflag;

import io.github.piotr_janczukowicz.gitlab.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;

final class FeatureFlagCatalogFixtures {

    private FeatureFlagCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitLabWebhookFeatureFlagEvent webhookFeatureFlagEvent() {
        return GitLabWebhookFeatureFlagEventBuilder.builder()
                .objectKind(GitLabWebhookObjectKind.PUSH)
                .project(CommonCatalogFixtures.webhookProject())
                .user(CommonCatalogFixtures.webhookUser())
                .userUrl("user_url")
                .objectAttributes(webhookFeatureFlagObjectAttributes())
                .build();
    }

    static GitLabWebhookFeatureFlagObjectAttributes webhookFeatureFlagObjectAttributes() {
        return GitLabWebhookFeatureFlagObjectAttributesBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .description("description")
                .active(true)
                .build();
    }
}
