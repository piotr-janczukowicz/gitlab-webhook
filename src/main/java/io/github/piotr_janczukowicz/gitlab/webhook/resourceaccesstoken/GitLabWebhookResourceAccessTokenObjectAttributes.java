package io.github.piotr_janczukowicz.gitlab.webhook.resourceaccesstoken;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookResourceAccessTokenObjectAttributes(
        @Nullable Long userId,
        @Nullable Instant createdAt,
        @Nullable Long id,
        @Nullable String name,
        @Nullable LocalDate expiresAt,
        @Nullable Instant lastUsedAt) {}
