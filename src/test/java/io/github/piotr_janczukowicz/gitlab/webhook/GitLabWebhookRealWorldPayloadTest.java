package io.github.piotr_janczukowicz.gitlab.webhook;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventType;
import io.github.piotr_janczukowicz.gitlab.webhook.issue.GitLabWebhookIssueEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.job.GitLabWebhookJobEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.mergerequest.GitLabWebhookMergeRequestEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.milestone.GitLabWebhookMilestoneEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.push.GitLabWebhookPushEvent;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.time.Instant;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ObjectNode;

@UnitTest
class GitLabWebhookRealWorldPayloadTest {

    private static final JsonMapper TREE = JsonMapper.builder().build();
    private static final long BEYOND_INT = 12_345_678_901L;

    private final GitLabWebhookDecoder decoder = GitLabWebhookDecoder.create();

    private static ObjectNode fixture(final String path) {
        return (ObjectNode) TREE.readTree(FileUtils.readBytes(GitLabWebhookRealWorldPayloadTest.class, path));
    }

    private static byte[] bytes(final ObjectNode node) {
        return TREE.writeValueAsBytes(node);
    }

    @Test
    void decode_shouldKeepLargeIdsAndCommitOffset_whenPushLooksLikeProduction() {
        final ObjectNode push = fixture("push/webhook-push-event.json");
        push.put("project_id", BEYOND_INT);
        ((ObjectNode) push.get("commits").get(0)).put("timestamp", "2019-05-15T15:20:33-04:00");
        push.putObject("added_by_gitlab_later").put("key", "value");

        final GitLabWebhookEvent event = decoder.decode("Push Hook", bytes(push));

        assertThat(event)
                .isInstanceOfSatisfying(
                        GitLabWebhookPushEvent.class,
                        decoded -> assertSoftly(softly -> {
                            softly.assertThat(decoded.projectId()).isEqualTo(BEYOND_INT);
                            softly.assertThat(decoded.commits()
                                            .getFirst()
                                            .timestamp()
                                            .getOffset()
                                            .getTotalSeconds())
                                    .isEqualTo(-4 * 3600);
                        }));
    }

    @Test
    void decode_shouldReadBothTimeFormsAndAnIdBeyondTheIntRange_whenJobFinished() {
        final ObjectNode job = fixture("job/webhook-job-event.json");
        job.put("build_id", BEYOND_INT)
                .put("build_finished_at", "2024-05-01 10:15:30 UTC")
                .put("build_finished_at_iso", "2024-05-01T10:15:30Z");

        final GitLabWebhookEvent event = decoder.decode("Job Hook", bytes(job));

        assertThat(event)
                .isInstanceOfSatisfying(
                        GitLabWebhookJobEvent.class,
                        decoded -> assertSoftly(softly -> {
                            softly.assertThat(decoded.buildId()).isEqualTo(BEYOND_INT);
                            softly.assertThat(decoded.buildFinishedAt())
                                    .isEqualTo(Instant.parse("2024-05-01T10:15:30Z"));
                            softly.assertThat(decoded.buildFinishedAtIso()).isEqualTo(decoded.buildFinishedAt());
                        }));
    }

    @Test
    void decodeDelivery_shouldMapAnEnumValueFromTheFuture_whenIssueOpened() {
        final ObjectNode issue = fixture("issue/webhook-issue-event.json");
        issue.put("event_type", "future_type");

        final GitLabWebhookDelivery delivery = decoder.decodeDelivery("Issue Hook", bytes(issue));

        assertThat(delivery.event())
                .isInstanceOfSatisfying(
                        GitLabWebhookIssueEvent.class,
                        decoded -> assertSoftly(softly -> {
                            softly.assertThat(decoded.eventType()).isEqualTo(GitLabWebhookEventType.UNRECOGNIZED);
                            softly.assertThat(delivery.payload()).containsEntry("event_type", "future_type");
                        }));
    }

    @Test
    void decode_shouldKnowTheDeleteAction_whenMilestoneDeleted() {
        final ObjectNode milestone = fixture("milestone/webhook-milestone-event.json");
        milestone.put("action", "delete");

        final GitLabWebhookEvent event = decoder.decode("Milestone Hook", bytes(milestone));

        assertThat(event)
                .isInstanceOfSatisfying(
                        GitLabWebhookMilestoneEvent.class,
                        decoded -> assertThat(decoded.action().value()).isEqualTo("delete"));
    }

    @Test
    void decodeDelivery_shouldKeepTheEvent_whenTheMergeParamFlagIsABoolean() {
        final ObjectNode request = fixture("mergerequest/webhook-merge-request-event.json");
        ((ObjectNode) request.get("object_attributes").get("merge_params")).put("force_remove_source_branch", true);

        final GitLabWebhookDelivery delivery = decoder.decodeDelivery("Merge Request Hook", bytes(request));

        assertThat(delivery.fallbackReason()).isNull();
        assertThat(delivery.event()).isInstanceOf(GitLabWebhookMergeRequestEvent.class);
    }

    @Test
    void decodeDelivery_shouldKeepTheEvent_whenTheMergeParamFlagIsText() {
        final ObjectNode request = fixture("mergerequest/webhook-merge-request-event.json");
        ((ObjectNode) request.get("object_attributes").get("merge_params")).put("force_remove_source_branch", "1");

        final GitLabWebhookDelivery delivery = decoder.decodeDelivery("Merge Request Hook", bytes(request));

        assertThat(delivery.fallbackReason()).isNull();
        assertThat(delivery.event()).isInstanceOf(GitLabWebhookMergeRequestEvent.class);
    }
}
