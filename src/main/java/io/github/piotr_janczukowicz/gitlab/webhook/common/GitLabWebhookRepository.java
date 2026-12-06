package io.github.piotr_janczukowicz.gitlab.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookRepository(
        @Nullable String name,
        @Nullable String url,
        @Nullable String description,
        @Nullable String homepage,
        @Nullable String gitHttpUrl,
        @Nullable String gitSshUrl,
        @Nullable Integer visibilityLevel) {}
