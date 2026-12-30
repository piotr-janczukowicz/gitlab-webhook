package io.github.piotr_janczukowicz.gitlab.webhook.resourcedeploytoken;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookResourceDeployTokenObjectAttributes(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String username,
        @Nullable Instant expiresAt,
        @Nullable Instant createdAt,
        @Nullable Boolean revoked,
        @Nullable String deployTokenType) {}
