package io.github.piotr_janczukowicz.gitlab.webhook.resourceaccesstoken;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventName;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;

@Generated
public final class GitLabWebhookResourceAccessTokenEventBuilder {

    private GitLabWebhookObjectKind objectKind;
    private GitLabWebhookProject project;
    private GitLabWebhookResourceAccessTokenObjectAttributes objectAttributes;
    private GitLabWebhookEventName eventName;
    private GitLabWebhookResourceAccessTokenGroup group;

    private GitLabWebhookResourceAccessTokenEventBuilder() {}

    public static GitLabWebhookResourceAccessTokenEventBuilder builder() {
        return new GitLabWebhookResourceAccessTokenEventBuilder();
    }

    public static GitLabWebhookResourceAccessTokenEventBuilder builder(final GitLabWebhookResourceAccessTokenEvent from) {
        return new GitLabWebhookResourceAccessTokenEventBuilder()
                .objectKind(from.objectKind())
                .project(from.project())
                .objectAttributes(from.objectAttributes())
                .eventName(from.eventName())
                .group(from.group());
    }

    public GitLabWebhookResourceAccessTokenEventBuilder objectKind(final GitLabWebhookObjectKind objectKind) {
        this.objectKind = objectKind;
        return this;
    }

    public GitLabWebhookResourceAccessTokenEventBuilder project(final GitLabWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitLabWebhookResourceAccessTokenEventBuilder objectAttributes(final GitLabWebhookResourceAccessTokenObjectAttributes objectAttributes) {
        this.objectAttributes = objectAttributes;
        return this;
    }

    public GitLabWebhookResourceAccessTokenEventBuilder eventName(final GitLabWebhookEventName eventName) {
        this.eventName = eventName;
        return this;
    }

    public GitLabWebhookResourceAccessTokenEventBuilder group(final GitLabWebhookResourceAccessTokenGroup group) {
        this.group = group;
        return this;
    }

    public GitLabWebhookResourceAccessTokenEvent build() {
        return new GitLabWebhookResourceAccessTokenEvent(objectKind, project, objectAttributes, eventName, group);
    }
}
