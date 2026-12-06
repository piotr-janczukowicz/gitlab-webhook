package io.github.piotr_janczukowicz.gitlab.webhook.release;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.GitLabWebhookEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookCommit;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookReleaseEvent(
        @Nullable Long id,
        @Nullable Instant createdAt,
        @Nullable String description,
        @Nullable String name,
        @Nullable Instant releasedAt,
        @Nullable String tag,
        @Nullable GitLabWebhookObjectKind objectKind,
        @Nullable GitLabWebhookProject project,
        @Nullable String url,
        @Nullable GitLabWebhookReleaseAction action,
        @Nullable GitLabWebhookReleaseAssets assets,
        @Nullable GitLabWebhookCommit commit)
        implements GitLabWebhookEvent {}
