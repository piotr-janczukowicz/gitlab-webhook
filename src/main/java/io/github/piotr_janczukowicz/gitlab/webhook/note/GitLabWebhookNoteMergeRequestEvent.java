package io.github.piotr_janczukowicz.gitlab.webhook.note;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookRepository;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookNoteMergeRequestEvent(
        @Nullable GitLabWebhookObjectKind objectKind,
        @Nullable GitLabWebhookEventType eventType,
        @Nullable GitLabWebhookUser user,
        @Nullable Long projectId,
        @Nullable GitLabWebhookProject project,
        @Nullable GitLabWebhookRepository repository,
        @Nullable GitLabWebhookNoteMergeRequestObjectAttributes objectAttributes,
        @Nullable GitLabWebhookNoteMergeRequest mergeRequest)
        implements GitLabWebhookNoteEvent {}
