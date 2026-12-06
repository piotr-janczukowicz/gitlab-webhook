package io.github.piotr_janczukowicz.gitlab.webhook.project;

import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventName;
import java.time.Instant;
import java.util.List;

final class ProjectCatalogFixtures {

    private ProjectCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitLabWebhookProjectEvent webhookProjectEvent() {
        return GitLabWebhookProjectEventBuilder.builder()
                .eventName(GitLabWebhookEventName.PUSH)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .name("name")
                .path("path")
                .pathWithNamespace("path_with_namespace")
                .projectId(3_000_000_000L)
                .projectNamespaceId(3_000_000_000L)
                .owners(List.of(webhookProjectOwner()))
                .projectVisibility("project_visibility")
                .build();
    }

    static GitLabWebhookProjectOwner webhookProjectOwner() {
        return GitLabWebhookProjectOwnerBuilder.builder()
                .name("name")
                .email("email")
                .build();
    }
}
