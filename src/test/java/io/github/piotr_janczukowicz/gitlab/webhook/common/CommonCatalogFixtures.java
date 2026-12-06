package io.github.piotr_janczukowicz.gitlab.webhook.common;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.List;

public final class CommonCatalogFixtures {

    private CommonCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabWebhookCommit webhookCommit() {
        return GitLabWebhookCommitBuilder.builder()
                .id("id")
                .message("message")
                .title("title")
                .timestamp(OffsetDateTime.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .author(webhookCommitAuthor())
                .added(List.of("added"))
                .modified(List.of("modified"))
                .removed(List.of("removed"))
                .build();
    }

    public static GitLabWebhookCommitAuthor webhookCommitAuthor() {
        return GitLabWebhookCommitAuthorBuilder.builder()
                .name("name")
                .email("email")
                .build();
    }

    public static GitLabWebhookLabel webhookLabel() {
        return GitLabWebhookLabelBuilder.builder()
                .id(3_000_000_000L)
                .title("title")
                .color("color")
                .projectId(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .template(true)
                .description("description")
                .type("type")
                .groupId(3_000_000_000L)
                .build();
    }

    public static GitLabWebhookProject webhookProject() {
        return GitLabWebhookProjectBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .description("description")
                .webUrl("web_url")
                .avatarUrl("avatar_url")
                .gitSshUrl("git_ssh_url")
                .gitHttpUrl("git_http_url")
                .namespace("namespace")
                .visibilityLevel(1)
                .pathWithNamespace("path_with_namespace")
                .defaultBranch("default_branch")
                .ciConfigPath("ci_config_path")
                .homepage("homepage")
                .url("url")
                .sshUrl("ssh_url")
                .httpUrl("http_url")
                .build();
    }

    public static GitLabWebhookRepository webhookRepository() {
        return GitLabWebhookRepositoryBuilder.builder()
                .name("name")
                .url("url")
                .description("description")
                .homepage("homepage")
                .gitHttpUrl("git_http_url")
                .gitSshUrl("git_ssh_url")
                .visibilityLevel(1)
                .build();
    }

    public static GitLabWebhookUser webhookUser() {
        return GitLabWebhookUserBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .username("username")
                .avatarUrl("avatar_url")
                .email("email")
                .state("state")
                .reRequested(true)
                .build();
    }
}
