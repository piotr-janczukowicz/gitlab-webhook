package io.github.piotr_janczukowicz.gitlab.webhook.subgroup;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.GitLabWebhookEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventName;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookSubgroupEvent(
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable GitLabWebhookEventName eventName,
        @Nullable String name,
        @Nullable String path,
        @Nullable String fullPath,
        @Nullable Long groupId,
        @Nullable Long parentGroupId,
        @Nullable String parentName,
        @Nullable String parentPath,
        @Nullable String parentFullPath)
        implements GitLabWebhookEvent {}
