package io.github.piotr_janczukowicz.gitlab.webhook.release;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookReleaseAssetsSource(
        @Nullable String format, @Nullable String url) {}
