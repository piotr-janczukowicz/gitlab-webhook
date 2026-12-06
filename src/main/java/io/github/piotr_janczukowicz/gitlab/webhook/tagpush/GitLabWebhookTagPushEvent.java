package io.github.piotr_janczukowicz.gitlab.webhook.tagpush;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.GitLabWebhookEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookCommit;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventName;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookRepository;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookTagPushEvent(
        @Nullable GitLabWebhookObjectKind objectKind,
        @Nullable GitLabWebhookEventName eventName,
        @Nullable String before,
        @Nullable String after,
        @Nullable String ref,
        @Nullable Boolean refProtected,
        @Nullable String checkoutSha,
        @Nullable String message,
        @Nullable Long userId,
        @Nullable String userName,
        @Nullable String userUsername,
        @Nullable String userEmail,
        @Nullable String userAvatar,
        @Nullable Long projectId,
        @Nullable GitLabWebhookProject project,
        @Nullable List<GitLabWebhookCommit> commits,
        @Nullable Integer totalCommitsCount,

        @Nullable Map<String, Object> pushOptions,
        @Nullable GitLabWebhookRepository repository)
        implements GitLabWebhookEvent {}
