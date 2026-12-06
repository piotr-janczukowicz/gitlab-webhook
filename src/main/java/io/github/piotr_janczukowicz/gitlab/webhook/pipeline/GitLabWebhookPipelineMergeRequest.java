package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookPipelineMergeRequest(
        @Nullable Long id,
        @Nullable Integer iid,
        @Nullable String title,
        @Nullable String sourceBranch,
        @Nullable Long sourceProjectId,
        @Nullable String targetBranch,
        @Nullable Long targetProjectId,
        @Nullable String state,
        @Nullable String mergeStatus,
        @Nullable String detailedMergeStatus,
        @Nullable String url) {}
