package io.github.piotr_janczukowicz.gitlab.webhook.issue;

import io.github.piotr_janczukowicz.gitlab.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

final class IssueCatalogFixtures {

    private IssueCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitLabWebhookIssueChanges webhookIssueChanges() {
        return GitLabWebhookIssueChangesBuilder.builder()
                .updatedById(webhookIssueChangesUpdatedById())
                .updatedAt(webhookIssueChangesUpdatedAt())
                .labels(webhookIssueChangesLabels())
                .build();
    }

    static GitLabWebhookIssueChangesLabels webhookIssueChangesLabels() {
        return GitLabWebhookIssueChangesLabelsBuilder.builder()
                .previous(List.of(CommonCatalogFixtures.webhookLabel()))
                .current(List.of(CommonCatalogFixtures.webhookLabel()))
                .build();
    }

    static GitLabWebhookIssueChangesUpdatedAt webhookIssueChangesUpdatedAt() {
        return GitLabWebhookIssueChangesUpdatedAtBuilder.builder()
                .previous(Instant.parse("2026-01-01T00:00:00Z"))
                .current(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    static GitLabWebhookIssueChangesUpdatedById webhookIssueChangesUpdatedById() {
        return GitLabWebhookIssueChangesUpdatedByIdBuilder.builder()
                .previous(1)
                .current(1)
                .build();
    }

    static GitLabWebhookIssueEvent webhookIssueEvent() {
        return GitLabWebhookIssueEventBuilder.builder()
                .objectKind(GitLabWebhookObjectKind.PUSH)
                .eventType(GitLabWebhookEventType.ISSUE)
                .user(CommonCatalogFixtures.webhookUser())
                .project(CommonCatalogFixtures.webhookProject())
                .objectAttributes(webhookIssueObjectAttributes())
                .repository(CommonCatalogFixtures.webhookRepository())
                .assignees(List.of(CommonCatalogFixtures.webhookUser()))
                .assignee(CommonCatalogFixtures.webhookUser())
                .labels(List.of(CommonCatalogFixtures.webhookLabel()))
                .changes(webhookIssueChanges())
                .build();
    }

    static GitLabWebhookIssueObjectAttributes webhookIssueObjectAttributes() {
        return GitLabWebhookIssueObjectAttributesBuilder.builder()
                .id(3_000_000_000L)
                .title("title")
                .assigneeIds(List.of(3_000_000_000L))
                .assigneeId(3_000_000_000L)
                .authorId(3_000_000_000L)
                .projectId(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedById(3_000_000_000L)
                .lastEditedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastEditedById(3_000_000_000L)
                .relativePosition(1)
                .description("description")
                .milestoneId(3_000_000_000L)
                .stateId(3_000_000_000L)
                .confidential(true)
                .discussionLocked(true)
                .dueDate(LocalDate.parse("2026-01-01"))
                .startDate(LocalDate.parse("2026-01-01"))
                .movedToId(3_000_000_000L)
                .duplicatedToId(3_000_000_000L)
                .timeEstimate(1)
                .totalTimeSpent(1)
                .timeChange(1)
                .humanTotalTimeSpent("human_total_time_spent")
                .humanTimeEstimate("human_time_estimate")
                .humanTimeChange("human_time_change")
                .weight(1)
                .healthStatus("health_status")
                .type("type")
                .iid(1)
                .url("url")
                .state("state")
                .action(GitLabWebhookIssueObjectAttributesAction.OPEN)
                .severity("severity")
                .escalationStatus("escalation_status")
                .escalationPolicy(webhookIssueObjectAttributesEscalationPolicy())
                .labels(List.of(CommonCatalogFixtures.webhookLabel()))
                .build();
    }

    static GitLabWebhookIssueObjectAttributesEscalationPolicy webhookIssueObjectAttributesEscalationPolicy() {
        return GitLabWebhookIssueObjectAttributesEscalationPolicyBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .build();
    }
}
