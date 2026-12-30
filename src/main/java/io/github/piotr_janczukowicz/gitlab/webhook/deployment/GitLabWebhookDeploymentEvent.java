package io.github.piotr_janczukowicz.gitlab.webhook.deployment;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.GitLabWebhookEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookDeploymentEvent(
        @Nullable GitLabWebhookObjectKind objectKind,
        @Nullable String status,
        @Nullable Instant statusChangedAt,
        @Nullable Long deploymentId,
        @Nullable Long deployableId,
        @Nullable String deployableUrl,
        @Nullable String environment,
        @Nullable String environmentTier,
        @Nullable String environmentSlug,
        @Nullable String environmentExternalUrl,
        @Nullable GitLabWebhookProject project,
        @Nullable String shortSha,
        @Nullable GitLabWebhookUser user,
        @Nullable String userUrl,
        @Nullable String commitUrl,
        @Nullable String commitTitle,
        @Nullable String ref,
        @Nullable GitLabWebhookDeploymentApprover approver,
        @Nullable GitLabWebhookDeploymentApproval approval)
        implements GitLabWebhookEvent {}
