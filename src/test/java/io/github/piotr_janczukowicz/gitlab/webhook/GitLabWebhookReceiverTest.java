package io.github.piotr_janczukowicz.gitlab.webhook;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.webhook.push.GitLabWebhookPushEvent;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.webhook.AbstractWebhookReceiverTest;
import io.github.piotr_janczukowicz.testsupport.webhook.WebhookDeliveryView;
import io.github.piotr_janczukowicz.webhook.internal.WebhookDecoding;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWebhookReceiverTest extends AbstractWebhookReceiverTest<GitLabWebhookReceiver, GitLabWebhookVerifier> {

    private static final String SIGNING_TOKEN = "whsec_MfKQ9r8GKYqrTwjUPD8ILPZIo2LaLaSw";
    private static final byte[] BODY = "{\"ref\":\"a\"}".getBytes(StandardCharsets.UTF_8);

    @Override
    protected GitLabWebhookReceiver receiver(final List<GitLabWebhookVerifier> verifiers) {
        return GitLabWebhookReceiver.of(verifiers);
    }

    @Override
    protected GitLabWebhookVerifier verifier() {
        return GitLabWebhookSignatureVerifier.of(SIGNING_TOKEN);
    }

    @Override
    protected GitLabWebhookVerifier otherVerifier() {
        return GitLabWebhookSignatureVerifier.of("whsec_AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
    }

    @Override
    protected Map<String, String> signed(final byte[] body) {
        final String timestamp = Long.toString(Instant.now().getEpochSecond());
        final Map<String, String> headers = new HashMap<>();
        headers.put(GitLabWebhookReceiver.EVENT_HEADER, eventName());
        headers.put(GitLabWebhookSignatureVerifier.ID_HEADER, deliveryId());
        headers.put(GitLabWebhookSignatureVerifier.TIMESTAMP_HEADER, timestamp);
        headers.put(
                GitLabWebhookSignatureVerifier.SIGNATURE_HEADER,
                GitLabWebhookSignatureVerifier.of(SIGNING_TOKEN).sign(deliveryId(), timestamp, body));
        return headers;
    }

    @Override
    protected Object receive(
            final GitLabWebhookReceiver receiver,
            final @Nullable Function<String, @Nullable String> header,
            final byte @Nullable [] body) {
        return receiver.receive(header, body);
    }

    @Override
    protected WebhookDeliveryView receiveDelivery(
            final GitLabWebhookReceiver receiver, final Function<String, @Nullable String> header, final byte[] body) {
        final GitLabWebhookDelivery delivery = receiver.receiveDelivery(header, body);
        return new WebhookDeliveryView(
                delivery.eventName(),
                delivery.deliveryId(),
                delivery.event(),
                delivery.payload(),
                delivery.fallbackReason());
    }

    @Override
    protected byte[] body() {
        return BODY;
    }

    @Override
    protected String eventName() {
        return "Push Hook";
    }

    @Override
    protected String deliveryId() {
        return "msg_1";
    }

    @Override
    protected Class<?> eventType() {
        return GitLabWebhookPushEvent.class;
    }

    @Override
    protected Class<? extends RuntimeException> authenticationException() {
        return GitLabWebhookAuthenticationException.class;
    }

    @Override
    protected Class<? extends RuntimeException> decodeException() {
        return GitLabWebhookDecodeException.class;
    }

    @Override
    protected int maxBodyBytes() {
        return WebhookDecoding.MAX_BODY_BYTES;
    }

    @Test
    void receive_shouldAcceptTheSignature_whenATokenVerifierIsListedBeforeTheSignatureVerifier() {
        final GitLabWebhookReceiver mixed =
                GitLabWebhookReceiver.of(List.of(GitLabWebhookTokenVerifier.of("another"), verifier()));
        final Map<String, String> headers = signed(BODY);

        final GitLabWebhookEvent event = mixed.receive(headers::get, BODY);

        assertThat(event).isInstanceOf(GitLabWebhookPushEvent.class);
    }

    @Test
    void receiveDelivery_shouldKeepTheIdempotencyKey_whenThereIsNoWebhookId() {
        final GitLabWebhookReceiver byToken = GitLabWebhookReceiver.ofSecretToken("s3cret");
        final Map<String, String> headers = Map.of(
                GitLabWebhookTokenVerifier.TOKEN_HEADER,
                "s3cret",
                GitLabWebhookReceiver.IDEMPOTENCY_KEY_HEADER,
                "key_1");

        final GitLabWebhookDelivery delivery = byToken.receiveDelivery(headers::get, BODY);

        assertThat(delivery.deliveryId()).isEqualTo("key_1");
    }

    @Test
    void receive_shouldDecode_whenTheSecretTokenMatches() {
        final GitLabWebhookReceiver byToken = GitLabWebhookReceiver.ofSecretToken("s3cret");
        final Map<String, String> headers = Map.of(
                GitLabWebhookReceiver.EVENT_HEADER, "Push Hook", GitLabWebhookTokenVerifier.TOKEN_HEADER, "s3cret");

        final GitLabWebhookEvent event = byToken.receive(headers::get, BODY);

        assertThat(event).isInstanceOf(GitLabWebhookPushEvent.class);
    }

    @Test
    void receiveDelivery_shouldPreferTheWebhookId_whenBothHeadersAreSent() {
        final GitLabWebhookReceiver byToken = GitLabWebhookReceiver.ofSecretToken("s3cret");
        final Map<String, String> headers = Map.of(
                GitLabWebhookTokenVerifier.TOKEN_HEADER,
                "s3cret",
                GitLabWebhookSignatureVerifier.ID_HEADER,
                "msg_1",
                GitLabWebhookReceiver.IDEMPOTENCY_KEY_HEADER,
                "key_1");

        final GitLabWebhookDelivery delivery = byToken.receiveDelivery(headers::get, BODY);

        assertThat(delivery.deliveryId()).isEqualTo("msg_1");
    }

    @Test
    void receive_shouldAcceptTheToken_whenTheSignatureVerifierBeforeItMeetsATimestampOutOfRange() {
        final GitLabWebhookReceiver migrating =
                GitLabWebhookReceiver.of(List.of(verifier(), GitLabWebhookTokenVerifier.of("s3cret")));
        final Map<String, String> headers = Map.of(
                GitLabWebhookReceiver.EVENT_HEADER,
                "Push Hook",
                GitLabWebhookTokenVerifier.TOKEN_HEADER,
                "s3cret",
                GitLabWebhookSignatureVerifier.ID_HEADER,
                "msg_1",
                GitLabWebhookSignatureVerifier.TIMESTAMP_HEADER,
                "9000000000000000000",
                GitLabWebhookSignatureVerifier.SIGNATURE_HEADER,
                "v1,AAAA");

        final GitLabWebhookEvent event = migrating.receive(headers::get, BODY);

        assertThat(event).isInstanceOf(GitLabWebhookPushEvent.class);
    }

    @Test
    void receive_shouldDecodeTheBody_whenItIsReadFromAStream() throws IOException {
        final GitLabWebhookReceiver receiver = receiver(List.of(verifier()));
        final Map<String, String> headers = signed(body());
        final GitLabWebhookEvent expected = receiver.receive(headers::get, body());

        final GitLabWebhookEvent event = receiver.receive(headers::get, new ByteArrayInputStream(body()));

        assertThat(event).isEqualTo(expected);
    }

    @Test
    void receiveDelivery_shouldKeepTheDeliveryId_whenTheBodyIsReadFromAStream() throws IOException {
        final GitLabWebhookReceiver receiver = receiver(List.of(verifier()));
        final Map<String, String> headers = signed(body());

        final GitLabWebhookDelivery delivery = receiver.receiveDelivery(headers::get, new ByteArrayInputStream(body()));

        assertThat(delivery.deliveryId()).isEqualTo(deliveryId());
    }

    @Test
    void receive_shouldRefuseTheBody_whenTheStreamIsLargerThanTheLimit() {
        final GitLabWebhookReceiver receiver = receiver(List.of(verifier()));
        final Map<String, String> headers = signed(body());
        final InputStream body = new ByteArrayInputStream(new byte[WebhookDecoding.MAX_BODY_BYTES + 1]);

        final Throwable thrown = catchThrowable(() -> receiver.receive(headers::get, body));

        assertThat(thrown).isInstanceOf(GitLabWebhookDecodeException.class).hasMessageContaining("larger than");
    }
}
