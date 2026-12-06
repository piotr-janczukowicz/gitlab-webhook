package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookPipelineObjectAttributesVariable(
        @Nullable String key, @Nullable String value) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code value} redacted
     */
    @Override
    public String toString() {
        return "GitLabWebhookPipelineObjectAttributesVariable[key=" + key + ", value=<redacted>]";
    }
}
