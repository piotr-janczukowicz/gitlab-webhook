package io.github.piotr_janczukowicz.gitlab.webhook.note;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookNoteableType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookNoteCommitObjectAttributes(
        @Nullable Long id,
        @Nullable Boolean internal,
        @Nullable String note,
        @Nullable GitLabWebhookNoteableType noteableType,
        @Nullable Long authorId,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Long projectId,
        @Nullable String attachment,
        @Nullable String lineCode,
        @Nullable String commitId,
        @Nullable Long noteableId,
        @Nullable Boolean system,
        @Nullable GitLabWebhookNoteCommitObjectAttributesStDiff stDiff,
        @Nullable GitLabWebhookNoteAction action,
        @Nullable String url) {}
