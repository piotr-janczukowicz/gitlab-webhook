package io.github.piotr_janczukowicz.gitlab.webhook.emoji;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookDiffPosition(
        @Nullable String baseSha,
        @Nullable String startSha,
        @Nullable String headSha,
        @Nullable String oldPath,
        @Nullable String newPath,
        @Nullable String positionType,
        @Nullable Integer oldLine,
        @Nullable Integer newLine,
        @Nullable GitLabWebhookDiffPositionLineRange lineRange,
        @Nullable GitLabWebhookDiffPositionCoordinate width,
        @Nullable GitLabWebhookDiffPositionCoordinate height,
        @Nullable GitLabWebhookDiffPositionCoordinate x,
        @Nullable GitLabWebhookDiffPositionCoordinate y) {}
