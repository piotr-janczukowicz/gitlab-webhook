package io.github.piotr_janczukowicz.gitlab.webhook.release;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookReleaseAssetsLink(
        @Nullable Long id,
        @Nullable String linkType,
        @Nullable String name,
        @Nullable String url) {}
