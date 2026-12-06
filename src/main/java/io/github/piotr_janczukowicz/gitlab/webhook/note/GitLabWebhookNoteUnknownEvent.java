package io.github.piotr_janczukowicz.gitlab.webhook.note;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabWebhookNoteUnknownEvent(@Nullable String noteableType, Map<String, Object> payload)
        implements GitLabWebhookNoteEvent {
    public GitLabWebhookNoteUnknownEvent {
        requireNonNull(payload, "payload");
    }

    /**
     * Describes the event by its noteableType and the keys of its payload, with no value, so that logging it does not
     * write the body.
     *
     * @return the description
     */
    @Override
    public String toString() {
        return "GitLabWebhookNoteUnknownEvent[noteableType=" + noteableType + ", payloadKeys=" + payload.keySet() + "]";
    }
}
