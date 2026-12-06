package io.github.piotr_janczukowicz.gitlab.webhook.wikipage;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.GitLabWebhookEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookWikiPageEvent(
        @Nullable GitLabWebhookObjectKind objectKind,
        @Nullable GitLabWebhookUser user,
        @Nullable GitLabWebhookProject project,
        @Nullable GitLabWebhookWikiPageWiki wiki,
        @Nullable GitLabWebhookWikiPageObjectAttributes objectAttributes)
        implements GitLabWebhookEvent {}
