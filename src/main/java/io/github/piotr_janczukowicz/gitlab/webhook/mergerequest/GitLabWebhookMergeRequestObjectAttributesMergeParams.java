package io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookMergeRequestObjectAttributesMergeParams(
        @Nullable GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch forceRemoveSourceBranch) {}
