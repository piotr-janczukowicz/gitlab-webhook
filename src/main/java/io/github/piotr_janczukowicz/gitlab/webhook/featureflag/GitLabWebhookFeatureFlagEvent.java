package io.github.piotr_janczukowicz.gitlab.webhook.featureflag;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.GitLabWebhookEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookFeatureFlagEvent(
        @Nullable GitLabWebhookObjectKind objectKind,
        @Nullable GitLabWebhookProject project,
        @Nullable GitLabWebhookUser user,
        @Nullable String userUrl,
        @Nullable GitLabWebhookFeatureFlagObjectAttributes objectAttributes)
        implements GitLabWebhookEvent {}
