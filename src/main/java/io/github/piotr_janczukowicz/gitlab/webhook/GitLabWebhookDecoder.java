package io.github.piotr_janczukowicz.gitlab.webhook;

import io.github.piotr_janczukowicz.gitlab.webhook.json.GitLabWebhookJsonMappers;
import io.github.piotr_janczukowicz.webhook.internal.DecodedDelivery;
import io.github.piotr_janczukowicz.webhook.internal.WebhookDecoding;
import io.github.piotr_janczukowicz.webhook.internal.WebhookVendor;
import org.jspecify.annotations.Nullable;
import org.slf4j.LoggerFactory;

/**
 * Turns a webhook delivery (the {@code X-Gitlab-Event} header and the raw body) into a typed event.
 *
 * <p>The header picks the family of the event; the confidential issue and comment headers pick the issue and comment
 * families. In a family with a selector, a value of the body, such as {@code object_attributes.noteable_type} of a
 * comment, picks the record. A new event, or a new selector value, that this library version does not know never fails:
 * it decodes to {@link GitLabWebhookUnknownEvent} or to the {@code ...UnknownEvent} of its family, which carry the body
 * as a map. So does a known event whose body does not fit its record, such as a required property that is missing or a
 * value of another JSON type than the record has. The record of such a fallback does not say that the event was known,
 * so each one is logged at {@code WARN} (event, selector and its value, the failing property and why, never the body)
 * and {@link #decodeDelivery} reports it in {@link GitLabWebhookDelivery#fallbackReason()}. Only a body that is empty,
 * larger than 25 MiB, the largest body this library accepts, not a JSON object, or over a JSON limit (such as the
 * nesting depth) throws {@link GitLabWebhookDecodeException}. The header is compared exactly: {@code push hook} is not
 * {@code Push Hook}.
 *
 * <p>The decoder is thread-safe; build it once and share it.
 */
public final class GitLabWebhookDecoder {

    private final WebhookDecoding<GitLabWebhookEvent> decoding;

    private GitLabWebhookDecoder(final WebhookDecoding<GitLabWebhookEvent> decoding) {
        this.decoding = decoding;
    }

    /**
     * Creates a decoder.
     *
     * @return a decoder that shares the webhook mapper
     */
    public static GitLabWebhookDecoder create() {
        return new GitLabWebhookDecoder(decoding());
    }

    /**
     * Decodes one delivery.
     *
     * @param eventHeader value of the {@code X-Gitlab-Event} header, or {@code null}
     * @param body the raw request body
     * @return the typed event, or an unknown event (also for a known event whose body does not fit its record, which is
     *     logged at {@code WARN})
     * @throws NullPointerException if {@code body} is {@code null}
     * @throws GitLabWebhookDecodeException if the body is empty, too large, not a JSON object, or over a JSON limit
     */
    public GitLabWebhookEvent decode(final @Nullable String eventHeader, final byte[] body) {
        return decoding.decode(eventHeader, body).event();
    }

    /**
     * Decodes one delivery and keeps its body next to the typed event, for a service that queues or forwards what it
     * received (the typed event alone drops unknown fields and the raw value of an unknown enum constant).
     *
     * @param eventHeader value of the {@code X-Gitlab-Event} header, or {@code null}
     * @param body the raw request body
     * @return the typed event with the body as a map and no delivery id; {@link GitLabWebhookDelivery#fallbackReason()}
     *     tells why a known event was kept as an unknown one
     * @throws NullPointerException if {@code body} is {@code null}
     * @throws GitLabWebhookDecodeException if the body is empty, too large, not a JSON object, or over a JSON limit
     */
    public GitLabWebhookDelivery decodeDelivery(final @Nullable String eventHeader, final byte[] body) {
        final DecodedDelivery<GitLabWebhookEvent> decoded = decoding.decode(eventHeader, body);
        return new GitLabWebhookDelivery(
                eventHeader, null, decoded.event(), decoded.payload(), decoded.fallbackReason());
    }

    static WebhookDecoding<GitLabWebhookEvent> decoding() {
        final WebhookVendor<GitLabWebhookEvent> vendor = new WebhookVendor<>(
                GitLabWebhookUnknownEvent::new,
                GitLabWebhookDecodeException::new,
                LoggerFactory.getLogger(GitLabWebhookDecoder.class));
        return new WebhookDecoding<>(
                GitLabWebhookJsonMappers.defaults(),
                GitLabWebhookFamilies.BY_EVENT,
                vendor,
                WebhookDecoding.MAX_BODY_BYTES);
    }
}
