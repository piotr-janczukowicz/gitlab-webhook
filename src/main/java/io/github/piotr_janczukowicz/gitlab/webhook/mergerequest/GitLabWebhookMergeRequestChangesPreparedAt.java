package io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookMergeRequestChangesPreparedAt(
        @Nullable Instant previous, @Nullable Instant current) {}
