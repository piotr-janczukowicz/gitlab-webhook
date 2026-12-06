package io.github.piotr_janczukowicz.gitlab.webhook.emoji;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookDiffPositionLineRange(
        @Nullable GitLabWebhookDiffPositionLine start,
        @Nullable GitLabWebhookDiffPositionLine end) {}
