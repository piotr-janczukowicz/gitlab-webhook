package io.github.piotr_janczukowicz.gitlab.webhook.resourceaccesstoken;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookResourceAccessTokenGroup(
        @Nullable String groupName,
        @Nullable String groupPath,
        @Nullable Long groupId,
        @Nullable String fullPath) {}
