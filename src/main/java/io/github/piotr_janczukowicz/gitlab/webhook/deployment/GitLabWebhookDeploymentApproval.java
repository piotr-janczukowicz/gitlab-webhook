package io.github.piotr_janczukowicz.gitlab.webhook.deployment;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookDeploymentApproval(
        @Nullable Long id,
        @Nullable String status,
        @Nullable String comment,
        @Nullable Instant createdAt,
        @Nullable GitLabWebhookDeploymentApprovalRule approvalRule) {}
