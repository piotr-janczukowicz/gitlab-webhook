package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookPipelineObjectAttributes(
        @Nullable Long id,
        @Nullable Integer iid,
        @Nullable String name,
        @Nullable String ref,
        @Nullable Boolean tag,
        @Nullable String sha,
        @Nullable String beforeSha,
        @Nullable String source,
        @Nullable String status,
        @Nullable String detailedStatus,
        @Nullable List<String> stages,
        @Nullable Instant createdAt,
        @Nullable Instant finishedAt,
        @Nullable Integer duration,
        @Nullable Integer queuedDuration,
        @Nullable Boolean protectedRef,
        @Nullable Boolean defaultBranch,
        @Nullable List<GitLabWebhookPipelineObjectAttributesVariable> variables,
        @Nullable String url,
        @Nullable Long rootPipelineId) {}
