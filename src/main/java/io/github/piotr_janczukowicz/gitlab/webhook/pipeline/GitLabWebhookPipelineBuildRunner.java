package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookPipelineBuildRunner(
        @Nullable Long id,
        @Nullable String description,
        @Nullable String runnerType,
        @Nullable Boolean active,
        @Nullable Boolean isShared,
        @Nullable List<String> tags) {}
