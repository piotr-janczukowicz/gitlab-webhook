package io.github.piotr_janczukowicz.gitlab.webhook.job;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookJobEnvironment(
        @Nullable String name, @Nullable GitLabWebhookJobEnvironmentAction action) {}
