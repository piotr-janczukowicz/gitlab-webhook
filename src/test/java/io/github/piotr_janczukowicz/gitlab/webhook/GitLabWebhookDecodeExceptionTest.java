package io.github.piotr_janczukowicz.gitlab.webhook;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWebhookDecodeExceptionTest {

    @Test
    void constructor_shouldReplaceControlCharacters_whenTheEventNameHasThem() {
        final GitLabWebhookDecodeException exception =
                new GitLabWebhookDecodeException("note\nhook", "the body is empty", null);

        final String message = exception.getMessage();

        assertSoftly(softly -> {
            softly.assertThat(message).isEqualTo("Cannot decode webhook event 'note hook': the body is empty");
            softly.assertThat(exception.eventName()).isEqualTo("note\nhook");
        });
    }

    @Test
    void constructor_shouldCutTheEventNameToOneHundredCharactersAndMarkIt_whenItIsLonger() {
        final String name = "e".repeat(101);

        final GitLabWebhookDecodeException exception =
                new GitLabWebhookDecodeException(name, "the body is empty", null);

        assertSoftly(softly -> {
            softly.assertThat(exception.getMessage())
                    .isEqualTo(
                            "Cannot decode webhook event '" + "e".repeat(100) + "... [truncated]': the body is empty");
            softly.assertThat(exception.eventName()).isEqualTo(name);
        });
    }
}
