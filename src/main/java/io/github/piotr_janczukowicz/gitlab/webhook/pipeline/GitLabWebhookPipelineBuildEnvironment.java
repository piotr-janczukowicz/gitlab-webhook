package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookPipelineBuildEnvironment(
        @Nullable String name,
        @Nullable GitLabWebhookPipelineBuildEnvironmentAction action,
        @Nullable String deploymentTier) {}
