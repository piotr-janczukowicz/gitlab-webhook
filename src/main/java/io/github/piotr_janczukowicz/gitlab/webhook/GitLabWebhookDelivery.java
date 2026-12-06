package io.github.piotr_janczukowicz.gitlab.webhook;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * A decoded webhook delivery together with its body as GitLab sent it. The typed event is one-way: it drops fields this
 * library version does not know and keeps no raw value of an unknown enum constant. Keep the delivery, not the event,
 * to queue or forward what was received.
 *
 * @param eventName value of the {@code X-Gitlab-Event} header, or {@code null} when there was none
 * @param deliveryId value of the {@code webhook-id} header, or of {@code Idempotency-Key} when GitLab sends no
 *     {@code webhook-id}, or {@code null} when the delivery carries none or was decoded without its headers; GitLab
 *     sends the same id when it delivers the event again. Only a signing token covers the {@code webhook-id}, and only
 *     within its tolerance: deduplicate on it for at least the tolerance. Under a secret token neither the id nor the
 *     event name is covered by anything, so an id is not proof of a repeat
 * @param event the typed event, or an unknown event
 * @param payload the body as a map, with every field and enum value untouched
 * @param fallbackReason why a known event was kept as an unknown one (the failing property and why, never the body), or
 *     {@code null} when the event decoded as its own record; a genuinely new event or selector value has none
 */
public record GitLabWebhookDelivery(
        @Nullable String eventName,
        @Nullable String deliveryId,
        GitLabWebhookEvent event,
        Map<String, Object> payload,
        @Nullable String fallbackReason) {

    public GitLabWebhookDelivery {
        requireNonNull(event, "event");
        requireNonNull(payload, "payload");
    }

    /**
     * Describes the delivery by its event name and the keys of its payload, with no value, so that logging it does not
     * write the body.
     *
     * @return the description
     */
    @Override
    public String toString() {
        return "GitLabWebhookDelivery[eventName=" + eventName + ", payloadKeys=" + payload.keySet() + "]";
    }
}
