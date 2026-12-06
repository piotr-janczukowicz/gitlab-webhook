package io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.GitLabWebhookEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookLabel;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookMergeRequestEvent(
        @Nullable GitLabWebhookObjectKind objectKind,
        @Nullable GitLabWebhookEventType eventType,
        @Nullable GitLabWebhookUser user,
        @Nullable GitLabWebhookProject project,
        @Nullable GitLabWebhookMergeRequestObjectAttributes objectAttributes,
        @Nullable List<GitLabWebhookLabel> labels,
        @Nullable GitLabWebhookMergeRequestChanges changes,
        @Nullable List<GitLabWebhookUser> assignees,
        @Nullable List<GitLabWebhookUser> reviewers)
        implements GitLabWebhookEvent {}
