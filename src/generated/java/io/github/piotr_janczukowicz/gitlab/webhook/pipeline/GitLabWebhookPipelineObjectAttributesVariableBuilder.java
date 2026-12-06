package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookPipelineObjectAttributesVariableBuilder {

    private String key;
    private String value;

    private GitLabWebhookPipelineObjectAttributesVariableBuilder() {}

    public static GitLabWebhookPipelineObjectAttributesVariableBuilder builder() {
        return new GitLabWebhookPipelineObjectAttributesVariableBuilder();
    }

    public static GitLabWebhookPipelineObjectAttributesVariableBuilder builder(final GitLabWebhookPipelineObjectAttributesVariable from) {
        return new GitLabWebhookPipelineObjectAttributesVariableBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabWebhookPipelineObjectAttributesVariableBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesVariableBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabWebhookPipelineObjectAttributesVariable build() {
        return new GitLabWebhookPipelineObjectAttributesVariable(key, value);
    }
}
