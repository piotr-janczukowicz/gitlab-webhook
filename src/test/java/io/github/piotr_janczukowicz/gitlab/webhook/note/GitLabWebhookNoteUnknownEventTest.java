package io.github.piotr_janczukowicz.gitlab.webhook.note;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWebhookNoteUnknownEventTest {

    @Test
    void constructor_shouldKeepNoteableTypeAndPayload() {
        final GitLabWebhookNoteUnknownEvent event = new GitLabWebhookNoteUnknownEvent("future", Map.of("key", "value"));

        assertThat(event.noteableType()).isEqualTo("future");
        assertThat(event.payload()).containsEntry("key", "value");
    }

    @Test
    void constructor_shouldRefuseNull_whenPayloadIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabWebhookNoteUnknownEvent("future", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
    }

    @Test
    void toString_shouldNameTheKeysAndNoValue_whenPayloadHoldsValues() {
        final GitLabWebhookNoteUnknownEvent event =
                new GitLabWebhookNoteUnknownEvent("future", Map.of("key", "secret-value"));

        assertThat(event.toString())
                .contains("GitLabWebhookNoteUnknownEvent", "future", "key")
                .doesNotContain("secret-value");
    }
}
