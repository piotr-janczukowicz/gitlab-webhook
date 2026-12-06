package io.github.piotr_janczukowicz.gitlab.webhook.job;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookJobRunner(
        @Nullable Long id,
        @Nullable String description,
        @Nullable String runnerType,
        @Nullable Boolean active,
        @Nullable Boolean isShared,
        @Nullable List<String> tags) {}
