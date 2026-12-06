package io.github.piotr_janczukowicz.gitlab.webhook;

import io.github.piotr_janczukowicz.webhook.internal.DecodeMessage;
import java.io.Serial;
import org.jspecify.annotations.Nullable;

/**
 * A webhook body that cannot be decoded: it is empty, larger than 25 MiB, the largest body this library accepts, not a
 * JSON object, or over a JSON limit such as the nesting depth. A body that does not fit the record of a known event is
 * not an error: it is kept as an unknown event. The message names the event, without control characters and cut to 100
 * characters, and never contains the body. For a body that is not JSON or repeats a key, the message ends with the byte
 * position as {@code (at byte N)}. The exception has no cause, because the parser's exception quotes the body.
 */
public final class GitLabWebhookDecodeException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    private final @Nullable String eventName;

    /**
     * Creates the exception.
     *
     * @param eventName value of the {@code X-Gitlab-Event} header, or {@code null}
     * @param reason what is wrong with the body, without the body
     * @param cause the underlying failure, which the decoder always leaves {@code null}
     */
    GitLabWebhookDecodeException(
            final @Nullable String eventName, final String reason, final @Nullable Throwable cause) {
        super(DecodeMessage.of(eventName, reason), cause);
        this.eventName = eventName;
    }

    /**
     * The event of the delivery.
     *
     * @return value of the {@code X-Gitlab-Event} header, or {@code null} when there was none
     */
    public @Nullable String eventName() {
        return eventName;
    }
}
