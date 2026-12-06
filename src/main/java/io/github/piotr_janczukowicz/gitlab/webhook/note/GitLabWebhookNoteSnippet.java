package io.github.piotr_janczukowicz.gitlab.webhook.note;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookNoteSnippet(
        @Nullable Long id,
        @Nullable String title,
        @Nullable String description,
        @Nullable String content,
        @Nullable Long authorId,
        @Nullable Long projectId,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable String fileName,
        @Nullable String type,
        @Nullable Integer visibilityLevel,
        @Nullable String url) {}
