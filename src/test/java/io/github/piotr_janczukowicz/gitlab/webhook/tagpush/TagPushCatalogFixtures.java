package io.github.piotr_janczukowicz.gitlab.webhook.tagpush;

import io.github.piotr_janczukowicz.gitlab.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventName;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import java.util.List;
import java.util.Map;

final class TagPushCatalogFixtures {

    private TagPushCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitLabWebhookTagPushEvent webhookTagPushEvent() {
        return GitLabWebhookTagPushEventBuilder.builder()
                .objectKind(GitLabWebhookObjectKind.PUSH)
                .eventName(GitLabWebhookEventName.PUSH)
                .before("before")
                .after("after")
                .ref("ref")
                .refProtected(true)
                .checkoutSha("checkout_sha")
                .message("message")
                .userId(3_000_000_000L)
                .userName("user_name")
                .userUsername("user_username")
                .userEmail("user_email")
                .userAvatar("user_avatar")
                .projectId(3_000_000_000L)
                .project(CommonCatalogFixtures.webhookProject())
                .commits(List.of(CommonCatalogFixtures.webhookCommit()))
                .totalCommitsCount(1)
                .pushOptions(Map.of("key", "value"))
                .repository(CommonCatalogFixtures.webhookRepository())
                .build();
    }
}
