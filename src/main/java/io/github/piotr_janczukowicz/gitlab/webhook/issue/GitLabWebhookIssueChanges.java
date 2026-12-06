package io.github.piotr_janczukowicz.gitlab.webhook.issue;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookIssueChanges(
        @Nullable GitLabWebhookIssueChangesUpdatedById updatedById,
        @Nullable GitLabWebhookIssueChangesUpdatedAt updatedAt,
        @Nullable GitLabWebhookIssueChangesLabels labels) {}
