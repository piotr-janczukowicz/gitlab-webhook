package io.github.piotr_janczukowicz.gitlab.webhook.resourcedeploytoken;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventName;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;

@Generated
public final class GitLabWebhookResourceDeployTokenEventBuilder {

    private GitLabWebhookObjectKind objectKind;
    private GitLabWebhookProject project;
    private GitLabWebhookResourceDeployTokenObjectAttributes objectAttributes;
    private GitLabWebhookEventName eventName;
    private String interval;

    private GitLabWebhookResourceDeployTokenEventBuilder() {}

    public static GitLabWebhookResourceDeployTokenEventBuilder builder() {
        return new GitLabWebhookResourceDeployTokenEventBuilder();
    }

    public static GitLabWebhookResourceDeployTokenEventBuilder builder(final GitLabWebhookResourceDeployTokenEvent from) {
        return new GitLabWebhookResourceDeployTokenEventBuilder()
                .objectKind(from.objectKind())
                .project(from.project())
                .objectAttributes(from.objectAttributes())
                .eventName(from.eventName())
                .interval(from.interval());
    }

    public GitLabWebhookResourceDeployTokenEventBuilder objectKind(final GitLabWebhookObjectKind objectKind) {
        this.objectKind = objectKind;
        return this;
    }

    public GitLabWebhookResourceDeployTokenEventBuilder project(final GitLabWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitLabWebhookResourceDeployTokenEventBuilder objectAttributes(final GitLabWebhookResourceDeployTokenObjectAttributes objectAttributes) {
        this.objectAttributes = objectAttributes;
        return this;
    }

    public GitLabWebhookResourceDeployTokenEventBuilder eventName(final GitLabWebhookEventName eventName) {
        this.eventName = eventName;
        return this;
    }

    public GitLabWebhookResourceDeployTokenEventBuilder interval(final String interval) {
        this.interval = interval;
        return this;
    }

    public GitLabWebhookResourceDeployTokenEvent build() {
        return new GitLabWebhookResourceDeployTokenEvent(objectKind, project, objectAttributes, eventName, interval);
    }
}
