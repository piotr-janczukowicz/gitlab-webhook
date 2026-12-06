package io.github.piotr_janczukowicz.gitlab.webhook.member;

import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventName;
import java.time.Instant;

final class MemberCatalogFixtures {

    private MemberCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitLabWebhookMemberEvent webhookMemberEvent() {
        return GitLabWebhookMemberEventBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .groupName("group_name")
                .groupPath("group_path")
                .groupId(3_000_000_000L)
                .userUsername("user_username")
                .userName("user_name")
                .userEmail("user_email")
                .userId(3_000_000_000L)
                .groupAccess("group_access")
                .groupPlan("group_plan")
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .eventName(GitLabWebhookEventName.PUSH)
                .build();
    }
}
