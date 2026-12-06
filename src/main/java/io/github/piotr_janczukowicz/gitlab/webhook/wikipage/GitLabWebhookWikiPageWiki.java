package io.github.piotr_janczukowicz.gitlab.webhook.wikipage;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookWikiPageWiki(
        @Nullable String webUrl,
        @Nullable String gitSshUrl,
        @Nullable String gitHttpUrl,
        @Nullable String pathWithNamespace,
        @Nullable String defaultBranch) {}
