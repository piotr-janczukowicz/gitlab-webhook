package io.github.piotr_janczukowicz.gitlab.webhook;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.LinkedHashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWebhookUnknownEventTest {

    @Test
    void constructor_shouldRefuseNull_whenPayloadIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabWebhookUnknownEvent("Push Hook", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
    }

    @Test
    void toString_shouldNameTheEventAndThePayloadKeysWithoutValues_whenThePayloadHoldsASecret() {
        final Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("zen", "ghp_SECRETVALUE1234567890");
        payload.put("hook", Map.of("secret", "ghp_NESTEDSECRET1234567890"));

        final String text = new GitLabWebhookUnknownEvent("ping", payload).toString();

        assertThat(text)
                .isEqualTo("GitLabWebhookUnknownEvent[eventName=ping, payloadKeys=[zen, hook]]")
                .doesNotContain("SECRET");
    }
}
