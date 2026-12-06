package io.github.piotr_janczukowicz.gitlab.webhook.member;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.GitLabWebhookEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventName;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookMemberEvent(
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable String groupName,
        @Nullable String groupPath,
        @Nullable Long groupId,
        @Nullable String userUsername,
        @Nullable String userName,
        @Nullable String userEmail,
        @Nullable Long userId,
        @Nullable String groupAccess,
        @Nullable String groupPlan,
        @Nullable Instant expiresAt,
        @Nullable GitLabWebhookEventName eventName)
        implements GitLabWebhookEvent {}
