package io.github.piotr_janczukowicz.gitlab.webhook;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.webhook.issue.GitLabWebhookIssueEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.note.GitLabWebhookNoteCommitEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.note.GitLabWebhookNoteMergeRequestEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.note.GitLabWebhookNoteUnknownEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.push.GitLabWebhookPushEvent;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.webhook.AbstractWebhookDecoderTest;
import io.github.piotr_janczukowicz.testsupport.webhook.WebhookDeliveryView;
import io.github.piotr_janczukowicz.webhook.internal.WebhookDecoding;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWebhookDecoderTest extends AbstractWebhookDecoderTest {

    private final GitLabWebhookDecoder decoder = GitLabWebhookDecoder.create();

    @Override
    protected Object decode(final @Nullable String eventHeader, final byte @Nullable [] body) {
        return decoder.decode(eventHeader, body);
    }

    @Override
    protected WebhookDeliveryView decodeDelivery(final String eventHeader, final byte[] body) {
        final GitLabWebhookDelivery delivery = decoder.decodeDelivery(eventHeader, body);
        return new WebhookDeliveryView(
                delivery.eventName(),
                delivery.deliveryId(),
                delivery.event(),
                delivery.payload(),
                delivery.fallbackReason());
    }

    @Override
    protected String knownEvent() {
        return "Push Hook";
    }

    @Override
    protected byte[] knownBody() {
        return bytes("{\"object_kind\":\"push\",\"ref\":\"refs/heads/main\",\"total_commits_count\":2}");
    }

    @Override
    protected Class<?> knownType() {
        return GitLabWebhookPushEvent.class;
    }

    @Override
    protected String selectedEvent() {
        return "Note Hook";
    }

    @Override
    protected String selectorValue() {
        return "Commit";
    }

    @Override
    protected byte[] selectedBody(final String selectorValue) {
        return bytes("{\"object_attributes\":{\"noteable_type\":\"" + selectorValue + "\",\"note\":\"x\"}}");
    }

    @Override
    protected Class<?> selectedType() {
        return GitLabWebhookNoteCommitEvent.class;
    }

    @Override
    protected Object familyUnknown(final String selectorValue, final Map<String, Object> payload) {
        return new GitLabWebhookNoteUnknownEvent(selectorValue, payload);
    }

    @Override
    protected byte[] unfitBody() {
        return bytes("{\"total_commits_count\":\"many\"}");
    }

    @Override
    protected String unfitReason() {
        return "a value has the wrong type, expected Integer at total_commits_count";
    }

    @Override
    protected Object unknown(final @Nullable String eventHeader, final Map<String, Object> payload) {
        return new GitLabWebhookUnknownEvent(eventHeader, payload);
    }

    @Override
    protected Class<? extends RuntimeException> decodeException() {
        return GitLabWebhookDecodeException.class;
    }

    @Override
    protected int maxBodyBytes() {
        return WebhookDecoding.MAX_BODY_BYTES;
    }

    private static byte[] bytes(final String json) {
        return json.getBytes(StandardCharsets.UTF_8);
    }

    @Test
    void decode_shouldReadTheCommitCount_whenThePushBodyHasIt() {
        final GitLabWebhookEvent event = decoder.decode(knownEvent(), knownBody());

        assertThat(event)
                .isInstanceOfSatisfying(
                        GitLabWebhookPushEvent.class,
                        push -> assertThat(push.totalCommitsCount()).isEqualTo(2));
    }

    @Test
    void decode_shouldReadTheMergeRequestRecord_whenTheNoteableTypeIsAMergeRequest() {
        final byte[] body = bytes("{\"object_attributes\":{\"noteable_type\":\"MergeRequest\",\"note\":\"x\"}}");

        final GitLabWebhookEvent event = decoder.decode("Note Hook", body);

        assertThat(event).isInstanceOf(GitLabWebhookNoteMergeRequestEvent.class);
    }

    @Test
    void decode_shouldReadTheNoteFamily_whenTheHeaderIsTheConfidentialNoteHook() {
        final byte[] body = bytes("{\"object_attributes\":{\"noteable_type\":\"Commit\"}}");

        final GitLabWebhookEvent event = decoder.decode("Confidential Note Hook", body);

        assertThat(event).isInstanceOf(GitLabWebhookNoteCommitEvent.class);
    }

    @Test
    void decode_shouldReadTheIssueFamily_whenTheHeaderIsTheConfidentialIssueHook() {
        final byte[] body = bytes("{\"object_kind\":\"issue\",\"event_type\":\"confidential_issue\"}");

        final GitLabWebhookEvent event = decoder.decode("Confidential Issue Hook", body);

        assertThat(event).isInstanceOf(GitLabWebhookIssueEvent.class);
    }

    @Test
    void decode_shouldReadEveryTimeFormOfGitLab_whenARecordHasTimes() {
        final byte[] body = bytes("{\"object_attributes\":{\"noteable_type\":\"Commit\","
                + "\"created_at\":\"2015-05-17 18:08:09 UTC\",\"updated_at\":\"2015-05-17T18:08:09Z\"}}");

        final GitLabWebhookEvent event = decoder.decode("Note Hook", body);

        assertThat(event).isInstanceOfSatisfying(GitLabWebhookNoteCommitEvent.class, note -> {
            assertThat(note.objectAttributes().createdAt()).isEqualTo(Instant.parse("2015-05-17T18:08:09Z"));
            assertThat(note.objectAttributes().updatedAt()).isEqualTo(Instant.parse("2015-05-17T18:08:09Z"));
        });
    }
}
