package io.github.piotr_janczukowicz.gitlab.webhook.featureflag;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookFeatureFlagObjectAttributesBuilder {

    private Long id;
    private String name;
    private String description;
    private Boolean active;

    private GitLabWebhookFeatureFlagObjectAttributesBuilder() {}

    public static GitLabWebhookFeatureFlagObjectAttributesBuilder builder() {
        return new GitLabWebhookFeatureFlagObjectAttributesBuilder();
    }

    public static GitLabWebhookFeatureFlagObjectAttributesBuilder builder(final GitLabWebhookFeatureFlagObjectAttributes from) {
        return new GitLabWebhookFeatureFlagObjectAttributesBuilder()
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .active(from.active());
    }

    public GitLabWebhookFeatureFlagObjectAttributesBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookFeatureFlagObjectAttributesBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookFeatureFlagObjectAttributesBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWebhookFeatureFlagObjectAttributesBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabWebhookFeatureFlagObjectAttributes build() {
        return new GitLabWebhookFeatureFlagObjectAttributes(id, name, description, active);
    }
}
