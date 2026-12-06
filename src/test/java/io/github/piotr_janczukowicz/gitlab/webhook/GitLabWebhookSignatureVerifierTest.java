package io.github.piotr_janczukowicz.gitlab.webhook;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.webhook.AbstractWebhookVerifierTest;
import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Map;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWebhookSignatureVerifierTest extends AbstractWebhookVerifierTest<GitLabWebhookSignatureVerifier> {

    private static final String TOKEN = "whsec_MfKQ9r8GKYqrTwjUPD8ILPZIo2LaLaSw";
    private static final String ID = "msg_p5jXN8AQM9LWM0D4loKWxJek";
    private static final String TIMESTAMP = "1614265330";
    private static final byte[] BODY = "{\"test\": 2432232314}".getBytes(StandardCharsets.UTF_8);
    private static final String SIGNATURE = "v1,g0hM9SsE+OTPJTGt/tmIKtSyZlE3uFJELVlNIOLJ1OE=";
    private static final Clock SENT = Clock.fixed(Instant.ofEpochSecond(1_614_265_330L), ZoneOffset.UTC);

    @Override
    protected GitLabWebhookSignatureVerifier verifier() {
        return GitLabWebhookSignatureVerifier.of(TOKEN, GitLabWebhookSignatureVerifier.DEFAULT_TOLERANCE, SENT);
    }

    @Override
    protected GitLabWebhookSignatureVerifier otherVerifier() {
        return GitLabWebhookSignatureVerifier.of(
                "whsec_AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", GitLabWebhookSignatureVerifier.DEFAULT_TOLERANCE, SENT);
    }

    @Override
    protected Map<String, String> headers() {
        return headers(SIGNATURE);
    }

    @Override
    protected byte[] body() {
        return BODY;
    }

    @Override
    protected boolean isValid(
            final GitLabWebhookSignatureVerifier verifier,
            final @Nullable Function<String, @Nullable String> header,
            final byte @Nullable [] body) {
        return verifier.isValid(header, body);
    }

    @Override
    protected void ofNullSecret() {
        GitLabWebhookSignatureVerifier.of(null);
    }

    @Override
    protected String secretName() {
        return "signingToken";
    }

    private static Map<String, String> headers(final String signature) {
        return Map.of(
                GitLabWebhookSignatureVerifier.ID_HEADER,
                ID,
                GitLabWebhookSignatureVerifier.TIMESTAMP_HEADER,
                TIMESTAMP,
                GitLabWebhookSignatureVerifier.SIGNATURE_HEADER,
                signature);
    }

    @Test
    void isValid_shouldRefuse_whenTheBodyWasChangedAfterItWasSigned() {
        final Map<String, String> headers = headers(SIGNATURE);
        final byte[] changed = "{\"test\": 2432232315}".getBytes(StandardCharsets.UTF_8);

        final boolean valid = verifier().isValid(headers::get, changed);

        assertThat(valid).isFalse();
    }

    @Test
    void isValid_shouldRefuse_whenTheDeliveryIsOlderThanTheTolerance() {
        final GitLabWebhookSignatureVerifier verifier = GitLabWebhookSignatureVerifier.of(TOKEN);
        final Map<String, String> headers = headers(SIGNATURE);

        final boolean valid = verifier.isValid(headers::get, BODY);

        assertThat(valid).isFalse();
    }

    @Test
    void sign_shouldGiveTheSignatureGitLabSends_whenTheDeliveryIsSigned() {
        final GitLabWebhookSignatureVerifier verifier = GitLabWebhookSignatureVerifier.of(TOKEN);

        final String signature = verifier.sign(ID, TIMESTAMP, BODY);

        assertThat(signature).isEqualTo(SIGNATURE);
    }

    @Test
    void of_shouldRefuse_whenTheTokenHasNoWhsecPrefix() {
        final Throwable thrown =
                catchThrowable(() -> GitLabWebhookSignatureVerifier.of("MfKQ9r8GKYqrTwjUPD8ILPZIo2LaLaSw"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("whsec_");
    }
}
