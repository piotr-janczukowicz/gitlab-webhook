package io.github.piotr_janczukowicz.gitlab.webhook.resourceaccesstoken;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.GitLabWebhookEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventName;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookResourceAccessTokenEvent(
        @Nullable GitLabWebhookObjectKind objectKind,
        @Nullable GitLabWebhookProject project,
        @Nullable GitLabWebhookResourceAccessTokenObjectAttributes objectAttributes,
        @Nullable GitLabWebhookEventName eventName,
        @Nullable GitLabWebhookResourceAccessTokenGroup group)
        implements GitLabWebhookEvent {}
