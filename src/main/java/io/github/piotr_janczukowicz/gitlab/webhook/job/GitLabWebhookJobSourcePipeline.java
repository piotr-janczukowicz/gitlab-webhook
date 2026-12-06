package io.github.piotr_janczukowicz.gitlab.webhook.job;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookJobSourcePipeline(
        @Nullable GitLabWebhookProject project,
        @Nullable Long pipelineId,
        @Nullable Long jobId) {}
