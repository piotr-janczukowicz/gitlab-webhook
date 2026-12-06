package io.github.piotr_janczukowicz.gitlab.webhook;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.webhook.AbstractWebhookVerifierTest;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabWebhookTokenVerifierTest extends AbstractWebhookVerifierTest<GitLabWebhookTokenVerifier> {

    private static final byte[] BODY = {'{', '}'};

    @Override
    protected GitLabWebhookTokenVerifier verifier() {
        return GitLabWebhookTokenVerifier.of("s3cret-token");
    }

    @Override
    protected GitLabWebhookTokenVerifier otherVerifier() {
        return GitLabWebhookTokenVerifier.of("another-token");
    }

    @Override
    protected Map<String, String> headers() {
        return headers("s3cret-token");
    }

    @Override
    protected byte[] body() {
        return BODY;
    }

    @Override
    protected boolean isValid(
            final GitLabWebhookTokenVerifier verifier,
            final @Nullable Function<String, @Nullable String> header,
            final byte @Nullable [] body) {
        return verifier.isValid(header, body);
    }

    @Override
    protected void ofNullSecret() {
        GitLabWebhookTokenVerifier.of(null);
    }

    @Override
    protected String secretName() {
        return "secretToken";
    }

    private static Map<String, String> headers(final String token) {
        final Map<String, String> headers = new HashMap<>();
        headers.put(GitLabWebhookTokenVerifier.TOKEN_HEADER, token);
        return headers;
    }

    @Test
    void isValid_shouldAccept_whenTheHeaderIsTheTokenWithoutItsLineBreaks() {
        final GitLabWebhookTokenVerifier verifier = GitLabWebhookTokenVerifier.of("s3cret\r\n-token\n");
        final Map<String, String> headers = headers("s3cret-token");

        final boolean valid = verifier.isValid(headers::get, BODY);

        assertThat(valid).isTrue();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "s3cret", "s3cret-token-and-more", "S3CRET-TOKEN"})
    void isValid_shouldRefuse_whenTheHeaderIsAnotherToken(final String header) {
        final Map<String, String> headers = headers(header);

        final boolean valid = verifier().isValid(headers::get, BODY);

        assertThat(valid).isFalse();
    }

    @Test
    void of_shouldRefuse_whenTheTokenIsOnlyLineBreaks() {
        final Throwable thrown = catchThrowable(() -> GitLabWebhookTokenVerifier.of("\r\n"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("secretToken");
    }
}
