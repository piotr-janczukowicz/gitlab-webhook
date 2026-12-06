package io.github.piotr_janczukowicz.gitlab.webhook;

import static org.assertj.core.api.Assertions.assertThat;

import com.sun.net.httpserver.HttpServer;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.webhook.AbstractWebhookServerExampleTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import org.junit.jupiter.api.Test;

@UnitTest
class WebhookServerExampleTest extends AbstractWebhookServerExampleTest {

    private static final String SIGNING_TOKEN = "whsec_MfKQ9r8GKYqrTwjUPD8ILPZIo2LaLaSw";
    private static final String ID = "msg_1";

    @Override
    protected HttpServer start(final Consumer<String> out) throws IOException {
        return WebhookServerExample.start(0, SIGNING_TOKEN, out);
    }

    @Override
    protected String path() {
        return "/gitlab/webhook";
    }

    @Override
    protected Map<String, String> headers(final String event, final byte[] body) {
        final String timestamp = Long.toString(Instant.now().getEpochSecond());
        final Map<String, String> headers = new HashMap<>();
        headers.put("X-Gitlab-Event", event);
        headers.put("webhook-id", ID);
        headers.put("webhook-timestamp", timestamp);
        headers.put(
                signatureHeader(),
                GitLabWebhookSignatureVerifier.of(SIGNING_TOKEN).sign(ID, timestamp, body));
        return headers;
    }

    @Override
    protected String signatureHeader() {
        return "webhook-signature";
    }

    @Override
    protected String pushEvent() {
        return "Push Hook";
    }

    @Override
    protected byte[] pushBody() {
        return FileUtils.readBytes(WebhookServerExampleTest.class, "push/webhook-push-event.json");
    }

    @Override
    protected String selectedEvent() {
        return "Note Hook";
    }

    @Override
    protected byte[] selectedBody() {
        return "{\"object_attributes\":{\"noteable_type\":\"Commit\"}}".getBytes(StandardCharsets.UTF_8);
    }

    @Override
    protected String selectedLine() {
        return "GitLabWebhookNoteCommitEvent";
    }

    @Test
    void post_shouldAnswer500_whenTheHandlerFails() throws Exception {
        final int status = postPushWhileTheHandlerFails();

        assertThat(status).isEqualTo(500);
    }
}
