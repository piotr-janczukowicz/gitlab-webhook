package io.github.piotr_janczukowicz.gitlab.webhook.emoji;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.GitLabWebhookEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookEmojiEvent(
        @Nullable GitLabWebhookObjectKind objectKind,
        @Nullable GitLabWebhookEventType eventType,
        @Nullable GitLabWebhookUser user,
        @Nullable Long projectId,
        @Nullable GitLabWebhookProject project,
        @Nullable GitLabWebhookEmojiObjectAttributes objectAttributes,
        @Nullable GitLabWebhookEmojiNote note,
        @Nullable GitLabWebhookEmojiIssue issue)
        implements GitLabWebhookEvent {}
