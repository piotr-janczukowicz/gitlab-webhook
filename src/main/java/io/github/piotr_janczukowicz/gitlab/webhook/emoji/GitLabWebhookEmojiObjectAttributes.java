package io.github.piotr_janczukowicz.gitlab.webhook.emoji;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookEmojiObjectAttributes(
        @Nullable Long userId,
        @Nullable Instant createdAt,
        @Nullable Long id,
        @Nullable String name,
        @Nullable String awardableType,
        @Nullable Long awardableId,
        @Nullable Instant updatedAt,
        @Nullable GitLabWebhookEmojiObjectAttributesAction action,
        @Nullable String awardedOnUrl) {}
