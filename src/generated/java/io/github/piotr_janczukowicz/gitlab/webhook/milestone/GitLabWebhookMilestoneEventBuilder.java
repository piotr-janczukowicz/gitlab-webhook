package io.github.piotr_janczukowicz.gitlab.webhook.milestone;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;

@Generated
public final class GitLabWebhookMilestoneEventBuilder {

    private GitLabWebhookObjectKind objectKind;
    private GitLabWebhookEventType eventType;
    private GitLabWebhookProject project;
    private GitLabWebhookMilestoneObjectAttributes objectAttributes;
    private GitLabWebhookMilestoneAction action;

    private GitLabWebhookMilestoneEventBuilder() {}

    public static GitLabWebhookMilestoneEventBuilder builder() {
        return new GitLabWebhookMilestoneEventBuilder();
    }

    public static GitLabWebhookMilestoneEventBuilder builder(final GitLabWebhookMilestoneEvent from) {
        return new GitLabWebhookMilestoneEventBuilder()
                .objectKind(from.objectKind())
                .eventType(from.eventType())
                .project(from.project())
                .objectAttributes(from.objectAttributes())
                .action(from.action());
    }

    public GitLabWebhookMilestoneEventBuilder objectKind(final GitLabWebhookObjectKind objectKind) {
        this.objectKind = objectKind;
        return this;
    }

    public GitLabWebhookMilestoneEventBuilder eventType(final GitLabWebhookEventType eventType) {
        this.eventType = eventType;
        return this;
    }

    public GitLabWebhookMilestoneEventBuilder project(final GitLabWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitLabWebhookMilestoneEventBuilder objectAttributes(final GitLabWebhookMilestoneObjectAttributes objectAttributes) {
        this.objectAttributes = objectAttributes;
        return this;
    }

    public GitLabWebhookMilestoneEventBuilder action(final GitLabWebhookMilestoneAction action) {
        this.action = action;
        return this;
    }

    public GitLabWebhookMilestoneEvent build() {
        return new GitLabWebhookMilestoneEvent(objectKind, eventType, project, objectAttributes, action);
    }
}
