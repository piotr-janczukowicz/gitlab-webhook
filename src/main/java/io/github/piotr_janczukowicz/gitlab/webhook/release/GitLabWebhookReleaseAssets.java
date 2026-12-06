package io.github.piotr_janczukowicz.gitlab.webhook.release;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookReleaseAssets(
        @Nullable Integer count,
        @Nullable List<GitLabWebhookReleaseAssetsLink> links,
        @Nullable List<GitLabWebhookReleaseAssetsSource> sources) {}
