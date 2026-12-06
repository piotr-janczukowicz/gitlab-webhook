package io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookLabel;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;
import java.util.List;

@Generated
public final class GitLabWebhookMergeRequestEventBuilder {

    private GitLabWebhookObjectKind objectKind;
    private GitLabWebhookEventType eventType;
    private GitLabWebhookUser user;
    private GitLabWebhookProject project;
    private GitLabWebhookMergeRequestObjectAttributes objectAttributes;
    private List<GitLabWebhookLabel> labels;
    private GitLabWebhookMergeRequestChanges changes;
    private List<GitLabWebhookUser> assignees;
    private List<GitLabWebhookUser> reviewers;

    private GitLabWebhookMergeRequestEventBuilder() {}

    public static GitLabWebhookMergeRequestEventBuilder builder() {
        return new GitLabWebhookMergeRequestEventBuilder();
    }

    public static GitLabWebhookMergeRequestEventBuilder builder(final GitLabWebhookMergeRequestEvent from) {
        return new GitLabWebhookMergeRequestEventBuilder()
                .objectKind(from.objectKind())
                .eventType(from.eventType())
                .user(from.user())
                .project(from.project())
                .objectAttributes(from.objectAttributes())
                .labels(from.labels())
                .changes(from.changes())
                .assignees(from.assignees())
                .reviewers(from.reviewers());
    }

    public GitLabWebhookMergeRequestEventBuilder objectKind(final GitLabWebhookObjectKind objectKind) {
        this.objectKind = objectKind;
        return this;
    }

    public GitLabWebhookMergeRequestEventBuilder eventType(final GitLabWebhookEventType eventType) {
        this.eventType = eventType;
        return this;
    }

    public GitLabWebhookMergeRequestEventBuilder user(final GitLabWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitLabWebhookMergeRequestEventBuilder project(final GitLabWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitLabWebhookMergeRequestEventBuilder objectAttributes(final GitLabWebhookMergeRequestObjectAttributes objectAttributes) {
        this.objectAttributes = objectAttributes;
        return this;
    }

    public GitLabWebhookMergeRequestEventBuilder labels(final List<GitLabWebhookLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabWebhookMergeRequestEventBuilder changes(final GitLabWebhookMergeRequestChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitLabWebhookMergeRequestEventBuilder assignees(final List<GitLabWebhookUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitLabWebhookMergeRequestEventBuilder reviewers(final List<GitLabWebhookUser> reviewers) {
        this.reviewers = reviewers;
        return this;
    }

    public GitLabWebhookMergeRequestEvent build() {
        return new GitLabWebhookMergeRequestEvent(objectKind, eventType, user, project, objectAttributes, labels, changes, assignees, reviewers);
    }
}
