package io.github.piotr_janczukowicz.gitlab.webhook.milestone;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookMilestoneObjectAttributes(
        @Nullable Long id,
        @Nullable Integer iid,
        @Nullable String title,
        @Nullable String description,
        @Nullable String state,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable LocalDate dueDate,
        @Nullable LocalDate startDate,
        @Nullable Long groupId,
        @Nullable Long projectId) {}
