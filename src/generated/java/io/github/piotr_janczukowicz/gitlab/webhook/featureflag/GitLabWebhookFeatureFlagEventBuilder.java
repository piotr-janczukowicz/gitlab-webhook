package io.github.piotr_janczukowicz.gitlab.webhook.featureflag;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;

@Generated
public final class GitLabWebhookFeatureFlagEventBuilder {

    private GitLabWebhookObjectKind objectKind;
    private GitLabWebhookProject project;
    private GitLabWebhookUser user;
    private String userUrl;
    private GitLabWebhookFeatureFlagObjectAttributes objectAttributes;

    private GitLabWebhookFeatureFlagEventBuilder() {}

    public static GitLabWebhookFeatureFlagEventBuilder builder() {
        return new GitLabWebhookFeatureFlagEventBuilder();
    }

    public static GitLabWebhookFeatureFlagEventBuilder builder(final GitLabWebhookFeatureFlagEvent from) {
        return new GitLabWebhookFeatureFlagEventBuilder()
                .objectKind(from.objectKind())
                .project(from.project())
                .user(from.user())
                .userUrl(from.userUrl())
                .objectAttributes(from.objectAttributes());
    }

    public GitLabWebhookFeatureFlagEventBuilder objectKind(final GitLabWebhookObjectKind objectKind) {
        this.objectKind = objectKind;
        return this;
    }

    public GitLabWebhookFeatureFlagEventBuilder project(final GitLabWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitLabWebhookFeatureFlagEventBuilder user(final GitLabWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitLabWebhookFeatureFlagEventBuilder userUrl(final String userUrl) {
        this.userUrl = userUrl;
        return this;
    }

    public GitLabWebhookFeatureFlagEventBuilder objectAttributes(final GitLabWebhookFeatureFlagObjectAttributes objectAttributes) {
        this.objectAttributes = objectAttributes;
        return this;
    }

    public GitLabWebhookFeatureFlagEvent build() {
        return new GitLabWebhookFeatureFlagEvent(objectKind, project, user, userUrl, objectAttributes);
    }
}
