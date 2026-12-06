package io.github.piotr_janczukowicz.gitlab.webhook.wikipage;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookWikiPageObjectAttributes(
        @Nullable String title,
        @Nullable String content,
        @Nullable String format,
        @Nullable String message,
        @Nullable String slug,
        @Nullable String url,
        @Nullable GitLabWebhookWikiPageObjectAttributesAction action,
        @Nullable String diffUrl,
        @Nullable String versionId) {}
