package io.github.piotr_janczukowicz.gitlab.webhook.project;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.GitLabWebhookEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventName;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookProjectEvent(
        @Nullable GitLabWebhookEventName eventName,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable String name,
        @Nullable String path,
        @Nullable String pathWithNamespace,
        @Nullable Long projectId,
        @Nullable Long projectNamespaceId,
        @Nullable List<GitLabWebhookProjectOwner> owners,
        @Nullable String projectVisibility)
        implements GitLabWebhookEvent {}
