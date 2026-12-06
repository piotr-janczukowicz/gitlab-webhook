package io.github.piotr_janczukowicz.gitlab.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookLabel(
        @Nullable Long id,
        @Nullable String title,
        @Nullable String color,
        @Nullable Long projectId,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Boolean template,
        @Nullable String description,
        @Nullable String type,
        @Nullable Long groupId) {}
