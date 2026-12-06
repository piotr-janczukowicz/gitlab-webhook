package io.github.piotr_janczukowicz.gitlab.webhook.issue;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.GitLabWebhookEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookLabel;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookRepository;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookIssueEvent(
        @Nullable GitLabWebhookObjectKind objectKind,
        @Nullable GitLabWebhookEventType eventType,
        @Nullable GitLabWebhookUser user,
        @Nullable GitLabWebhookProject project,
        @Nullable GitLabWebhookIssueObjectAttributes objectAttributes,
        @Nullable GitLabWebhookRepository repository,
        @Nullable List<GitLabWebhookUser> assignees,
        @Nullable GitLabWebhookUser assignee,
        @Nullable List<GitLabWebhookLabel> labels,
        @Nullable GitLabWebhookIssueChanges changes)
        implements GitLabWebhookEvent {}
