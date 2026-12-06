package io.github.piotr_janczukowicz.gitlab.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.OffsetDateTime;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookCommit(
        @Nullable String id,
        @Nullable String message,
        @Nullable String title,

        @Nullable OffsetDateTime timestamp,
        @Nullable String url,
        @Nullable GitLabWebhookCommitAuthor author,
        @Nullable List<String> added,
        @Nullable List<String> modified,
        @Nullable List<String> removed) {}
