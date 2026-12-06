package io.github.piotr_janczukowicz.gitlab.webhook.milestone;

import io.github.piotr_janczukowicz.gitlab.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import java.time.Instant;
import java.time.LocalDate;

final class MilestoneCatalogFixtures {

    private MilestoneCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitLabWebhookMilestoneEvent webhookMilestoneEvent() {
        return GitLabWebhookMilestoneEventBuilder.builder()
                .objectKind(GitLabWebhookObjectKind.PUSH)
                .eventType(GitLabWebhookEventType.ISSUE)
                .project(CommonCatalogFixtures.webhookProject())
                .objectAttributes(webhookMilestoneObjectAttributes())
                .action(GitLabWebhookMilestoneAction.CREATE)
                .build();
    }

    static GitLabWebhookMilestoneObjectAttributes webhookMilestoneObjectAttributes() {
        return GitLabWebhookMilestoneObjectAttributesBuilder.builder()
                .id(3_000_000_000L)
                .iid(1)
                .title("title")
                .description("description")
                .state("state")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dueDate(LocalDate.parse("2026-01-01"))
                .startDate(LocalDate.parse("2026-01-01"))
                .groupId(3_000_000_000L)
                .projectId(3_000_000_000L)
                .build();
    }
}
