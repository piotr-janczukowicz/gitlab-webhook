package io.github.piotr_janczukowicz.gitlab.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookUser(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String username,
        @Nullable String avatarUrl,
        @Nullable String email,
        @Nullable String state,
        @Nullable Boolean reRequested) {}
