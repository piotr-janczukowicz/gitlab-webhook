package io.github.piotr_janczukowicz.gitlab.webhook.emoji;

import io.github.piotr_janczukowicz.gitlab.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookNoteableType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

final class EmojiCatalogFixtures {

    private EmojiCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitLabWebhookDiffPosition webhookDiffPosition() {
        return GitLabWebhookDiffPositionBuilder.builder()
                .baseSha("base_sha")
                .startSha("start_sha")
                .headSha("head_sha")
                .oldPath("old_path")
                .newPath("new_path")
                .positionType("position_type")
                .oldLine(1)
                .newLine(1)
                .lineRange(webhookDiffPositionLineRange())
                .width(GitLabWebhookDiffPositionCoordinate.of(2L))
                .height(GitLabWebhookDiffPositionCoordinate.of(2L))
                .x(GitLabWebhookDiffPositionCoordinate.of(2L))
                .y(GitLabWebhookDiffPositionCoordinate.of(2L))
                .build();
    }

    static GitLabWebhookDiffPositionLine webhookDiffPositionLine() {
        return GitLabWebhookDiffPositionLineBuilder.builder()
                .lineCode("line_code")
                .type("type")
                .oldLine(1)
                .newLine(1)
                .build();
    }

    static GitLabWebhookDiffPositionLineRange webhookDiffPositionLineRange() {
        return GitLabWebhookDiffPositionLineRangeBuilder.builder()
                .start(webhookDiffPositionLine())
                .end(webhookDiffPositionLine())
                .build();
    }

    static GitLabWebhookEmojiEvent webhookEmojiEvent() {
        return GitLabWebhookEmojiEventBuilder.builder()
                .objectKind(GitLabWebhookObjectKind.PUSH)
                .eventType(GitLabWebhookEventType.ISSUE)
                .user(CommonCatalogFixtures.webhookUser())
                .projectId(3_000_000_000L)
                .project(CommonCatalogFixtures.webhookProject())
                .objectAttributes(webhookEmojiObjectAttributes())
                .note(webhookEmojiNote())
                .issue(webhookEmojiIssue())
                .build();
    }

    static GitLabWebhookEmojiIssue webhookEmojiIssue() {
        return GitLabWebhookEmojiIssueBuilder.builder()
                .authorId(3_000_000_000L)
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .confidential(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .discussionLocked(true)
                .dueDate(LocalDate.parse("2026-01-01"))
                .id(3_000_000_000L)
                .iid(1)
                .lastEditedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastEditedById(3_000_000_000L)
                .milestoneId(3_000_000_000L)
                .movedToId(3_000_000_000L)
                .duplicatedToId(3_000_000_000L)
                .projectId(3_000_000_000L)
                .relativePosition(1)
                .stateId(3_000_000_000L)
                .timeEstimate(1)
                .title("title")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedById(3_000_000_000L)
                .weight(1)
                .healthStatus("health_status")
                .url("url")
                .totalTimeSpent(1)
                .timeChange(1)
                .humanTotalTimeSpent("human_total_time_spent")
                .humanTimeChange("human_time_change")
                .humanTimeEstimate("human_time_estimate")
                .assigneeIds(List.of(3_000_000_000L))
                .assigneeId(3_000_000_000L)
                .labels(List.of(CommonCatalogFixtures.webhookLabel()))
                .state("state")
                .severity("severity")
                .build();
    }

    static GitLabWebhookEmojiNote webhookEmojiNote() {
        return GitLabWebhookEmojiNoteBuilder.builder()
                .attachment("attachment")
                .authorId(3_000_000_000L)
                .changePosition(webhookDiffPosition())
                .commitId("commit_id")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .discussionId("discussion_id")
                .id(3_000_000_000L)
                .lineCode("line_code")
                .note("note")
                .noteableId(3_000_000_000L)
                .noteableType(GitLabWebhookNoteableType.COMMIT)
                .originalPosition(webhookDiffPosition())
                .position(webhookDiffPosition())
                .projectId(3_000_000_000L)
                .resolvedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .resolvedById(3_000_000_000L)
                .resolvedByPush(true)
                .stDiff("st_diff")
                .system(true)
                .type("type")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedById(3_000_000_000L)
                .description("description")
                .url("url")
                .build();
    }

    static GitLabWebhookEmojiObjectAttributes webhookEmojiObjectAttributes() {
        return GitLabWebhookEmojiObjectAttributesBuilder.builder()
                .userId(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .id(3_000_000_000L)
                .name("name")
                .awardableType("awardable_type")
                .awardableId(3_000_000_000L)
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .action(GitLabWebhookEmojiObjectAttributesAction.AWARD)
                .awardedOnUrl("awarded_on_url")
                .build();
    }
}
