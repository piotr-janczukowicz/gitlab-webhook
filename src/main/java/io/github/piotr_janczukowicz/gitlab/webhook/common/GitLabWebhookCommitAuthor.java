package io.github.piotr_janczukowicz.gitlab.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookCommitAuthor(
        @Nullable String name, @Nullable String email) {}
