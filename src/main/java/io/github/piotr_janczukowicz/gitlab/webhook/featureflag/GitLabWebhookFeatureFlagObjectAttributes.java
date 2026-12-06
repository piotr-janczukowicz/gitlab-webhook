package io.github.piotr_janczukowicz.gitlab.webhook.featureflag;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookFeatureFlagObjectAttributes(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String description,
        @Nullable Boolean active) {}
