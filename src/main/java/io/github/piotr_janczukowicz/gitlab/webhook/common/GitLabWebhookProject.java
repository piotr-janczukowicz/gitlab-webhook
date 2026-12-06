package io.github.piotr_janczukowicz.gitlab.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookProject(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String description,
        @Nullable String webUrl,
        @Nullable String avatarUrl,
        @Nullable String gitSshUrl,
        @Nullable String gitHttpUrl,
        @Nullable String namespace,
        @Nullable Integer visibilityLevel,
        @Nullable String pathWithNamespace,
        @Nullable String defaultBranch,
        @Nullable String ciConfigPath,
        @Nullable String homepage,
        @Nullable String url,
        @Nullable String sshUrl,
        @Nullable String httpUrl) {}
