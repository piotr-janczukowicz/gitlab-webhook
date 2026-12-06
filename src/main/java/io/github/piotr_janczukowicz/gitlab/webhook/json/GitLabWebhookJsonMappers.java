package io.github.piotr_janczukowicz.gitlab.webhook.json;

import io.github.piotr_janczukowicz.webhook.internal.WebhookJsonMappers;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import tools.jackson.databind.json.JsonMapper;

/**
 * The mapper that reads GitLab's webhook JSON, as {@link WebhookJsonMappers} builds it. GitLab writes a time in three
 * forms, all of them in one payload: ISO 8601, {@code 2024-05-01 10:15:30 UTC} and {@code 2024-05-01 10:15:30 +0200}.
 * All three are read, and a time is written as ISO 8601, so a re-encoded payload differs in text, not in value, from
 * what GitLab sent.
 */
public final class GitLabWebhookJsonMappers {

    private static final JsonMapper DEFAULTS = WebhookJsonMappers.create(List.of(
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss 'UTC'", Locale.ROOT)
                    .withZone(ZoneOffset.UTC),
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss xx", Locale.ROOT)));

    private GitLabWebhookJsonMappers() {
        throw new UnsupportedOperationException("Utility class");
    }

    /**
     * The shared mapper; it is thread-safe and not to be reconfigured.
     *
     * @return the mapper for webhook payloads
     */
    public static JsonMapper defaults() {
        return DEFAULTS;
    }
}
