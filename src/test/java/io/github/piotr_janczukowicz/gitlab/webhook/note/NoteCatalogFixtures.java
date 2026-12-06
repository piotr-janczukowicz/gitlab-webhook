package io.github.piotr_janczukowicz.gitlab.webhook.note;

import io.github.piotr_janczukowicz.gitlab.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookNoteableType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import java.time.Instant;
import java.util.List;

final class NoteCatalogFixtures {

    private NoteCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitLabWebhookNoteCommitEvent webhookNoteCommitEvent() {
        return GitLabWebhookNoteCommitEventBuilder.builder()
                .objectKind(GitLabWebhookObjectKind.PUSH)
                .eventType(GitLabWebhookEventType.ISSUE)
                .user(CommonCatalogFixtures.webhookUser())
                .projectId(3_000_000_000L)
                .project(CommonCatalogFixtures.webhookProject())
                .repository(CommonCatalogFixtures.webhookRepository())
                .objectAttributes(webhookNoteCommitObjectAttributes())
                .commit(CommonCatalogFixtures.webhookCommit())
                .build();
    }

    static GitLabWebhookNoteCommitObjectAttributes webhookNoteCommitObjectAttributes() {
        return GitLabWebhookNoteCommitObjectAttributesBuilder.builder()
                .id(3_000_000_000L)
                .internal(true)
                .note("note")
                .noteableType(GitLabWebhookNoteableType.COMMIT)
                .authorId(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .projectId(3_000_000_000L)
                .attachment("attachment")
                .lineCode("line_code")
                .commitId("commit_id")
                .noteableId(3_000_000_000L)
                .system(true)
                .stDiff(webhookNoteCommitObjectAttributesStDiff())
                .action(GitLabWebhookNoteAction.CREATE)
                .url("url")
                .build();
    }

    static GitLabWebhookNoteCommitObjectAttributesStDiff webhookNoteCommitObjectAttributesStDiff() {
        return GitLabWebhookNoteCommitObjectAttributesStDiffBuilder.builder()
                .diff("diff")
                .newPath("new_path")
                .oldPath("old_path")
                .aMode("a_mode")
                .bMode("b_mode")
                .newFile(true)
                .renamedFile(true)
                .deletedFile(true)
                .build();
    }

    static GitLabWebhookNoteIssue webhookNoteIssue() {
        return GitLabWebhookNoteIssueBuilder.builder()
                .id(3_000_000_000L)
                .title("title")
                .assigneeIds(List.of(3_000_000_000L))
                .assigneeId(3_000_000_000L)
                .authorId(3_000_000_000L)
                .projectId(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .position(1)
                .branchName("branch_name")
                .description("description")
                .milestoneId(3_000_000_000L)
                .state("state")
                .iid(1)
                .labels(List.of(CommonCatalogFixtures.webhookLabel()))
                .build();
    }

    static GitLabWebhookNoteIssueEvent webhookNoteIssueEvent() {
        return GitLabWebhookNoteIssueEventBuilder.builder()
                .objectKind(GitLabWebhookObjectKind.PUSH)
                .eventType(GitLabWebhookEventType.ISSUE)
                .user(CommonCatalogFixtures.webhookUser())
                .projectId(3_000_000_000L)
                .project(CommonCatalogFixtures.webhookProject())
                .repository(CommonCatalogFixtures.webhookRepository())
                .objectAttributes(webhookNoteIssueObjectAttributes())
                .issue(webhookNoteIssue())
                .build();
    }

    static GitLabWebhookNoteIssueObjectAttributes webhookNoteIssueObjectAttributes() {
        return GitLabWebhookNoteIssueObjectAttributesBuilder.builder()
                .id(3_000_000_000L)
                .internal(true)
                .note("note")
                .noteableType(GitLabWebhookNoteableType.COMMIT)
                .authorId(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .projectId(3_000_000_000L)
                .attachment("attachment")
                .lineCode("line_code")
                .commitId("commit_id")
                .noteableId(3_000_000_000L)
                .system(true)
                .stDiff("st_diff")
                .action(GitLabWebhookNoteAction.CREATE)
                .url("url")
                .build();
    }

    static GitLabWebhookNoteMergeRequest webhookNoteMergeRequest() {
        return GitLabWebhookNoteMergeRequestBuilder.builder()
                .id(3_000_000_000L)
                .targetBranch("target_branch")
                .sourceBranch("source_branch")
                .sourceProjectId(3_000_000_000L)
                .authorId(3_000_000_000L)
                .assigneeId(3_000_000_000L)
                .title("title")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .milestoneId(3_000_000_000L)
                .state("state")
                .mergeStatus("merge_status")
                .targetProjectId(3_000_000_000L)
                .iid(1)
                .description("description")
                .position(1)
                .labels(List.of(CommonCatalogFixtures.webhookLabel()))
                .source(CommonCatalogFixtures.webhookProject())
                .target(CommonCatalogFixtures.webhookProject())
                .lastCommit(CommonCatalogFixtures.webhookCommit())
                .workInProgress(true)
                .draft(true)
                .assignee(CommonCatalogFixtures.webhookUser())
                .detailedMergeStatus("detailed_merge_status")
                .build();
    }

    static GitLabWebhookNoteMergeRequestEvent webhookNoteMergeRequestEvent() {
        return GitLabWebhookNoteMergeRequestEventBuilder.builder()
                .objectKind(GitLabWebhookObjectKind.PUSH)
                .eventType(GitLabWebhookEventType.ISSUE)
                .user(CommonCatalogFixtures.webhookUser())
                .projectId(3_000_000_000L)
                .project(CommonCatalogFixtures.webhookProject())
                .repository(CommonCatalogFixtures.webhookRepository())
                .objectAttributes(webhookNoteMergeRequestObjectAttributes())
                .mergeRequest(webhookNoteMergeRequest())
                .build();
    }

    static GitLabWebhookNoteMergeRequestObjectAttributes webhookNoteMergeRequestObjectAttributes() {
        return GitLabWebhookNoteMergeRequestObjectAttributesBuilder.builder()
                .id(3_000_000_000L)
                .internal(true)
                .note("note")
                .noteableType(GitLabWebhookNoteableType.COMMIT)
                .authorId(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .projectId(3_000_000_000L)
                .attachment("attachment")
                .lineCode("line_code")
                .commitId("commit_id")
                .noteableId(3_000_000_000L)
                .system(true)
                .stDiff("st_diff")
                .action(GitLabWebhookNoteAction.CREATE)
                .url("url")
                .build();
    }

    static GitLabWebhookNoteSnippet webhookNoteSnippet() {
        return GitLabWebhookNoteSnippetBuilder.builder()
                .id(3_000_000_000L)
                .title("title")
                .description("description")
                .content("content")
                .authorId(3_000_000_000L)
                .projectId(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .fileName("file_name")
                .type("type")
                .visibilityLevel(1)
                .url("url")
                .build();
    }

    static GitLabWebhookNoteSnippetEvent webhookNoteSnippetEvent() {
        return GitLabWebhookNoteSnippetEventBuilder.builder()
                .objectKind(GitLabWebhookObjectKind.PUSH)
                .eventType(GitLabWebhookEventType.ISSUE)
                .user(CommonCatalogFixtures.webhookUser())
                .projectId(3_000_000_000L)
                .project(CommonCatalogFixtures.webhookProject())
                .repository(CommonCatalogFixtures.webhookRepository())
                .objectAttributes(webhookNoteSnippetObjectAttributes())
                .snippet(webhookNoteSnippet())
                .build();
    }

    static GitLabWebhookNoteSnippetObjectAttributes webhookNoteSnippetObjectAttributes() {
        return GitLabWebhookNoteSnippetObjectAttributesBuilder.builder()
                .id(3_000_000_000L)
                .internal(true)
                .note("note")
                .noteableType(GitLabWebhookNoteableType.COMMIT)
                .authorId(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .projectId(3_000_000_000L)
                .attachment("attachment")
                .lineCode("line_code")
                .commitId("commit_id")
                .noteableId(3_000_000_000L)
                .system(true)
                .stDiff("st_diff")
                .action(GitLabWebhookNoteAction.CREATE)
                .url("url")
                .build();
    }
}
