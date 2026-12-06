package io.github.piotr_janczukowicz.gitlab.webhook.job;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookJobCommit(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String sha,
        @Nullable String message,
        @Nullable String authorName,
        @Nullable String authorEmail,
        @Nullable String authorUrl,
        @Nullable String status,
        @Nullable Double duration,
        @Nullable Instant startedAt,
        @Nullable Instant finishedAt,
        @Nullable Instant startedAtIso,
        @Nullable Instant finishedAtIso) {}
