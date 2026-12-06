package io.github.piotr_janczukowicz.gitlab.webhook.issue;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookIssueChangesUpdatedAt(
        @Nullable Instant previous, @Nullable Instant current) {}
