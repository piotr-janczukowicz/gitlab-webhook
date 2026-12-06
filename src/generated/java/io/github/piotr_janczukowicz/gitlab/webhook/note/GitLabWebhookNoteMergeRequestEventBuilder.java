package io.github.piotr_janczukowicz.gitlab.webhook.note;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookRepository;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;

@Generated
public final class GitLabWebhookNoteMergeRequestEventBuilder {

    private GitLabWebhookObjectKind objectKind;
    private GitLabWebhookEventType eventType;
    private GitLabWebhookUser user;
    private Long projectId;
    private GitLabWebhookProject project;
    private GitLabWebhookRepository repository;
    private GitLabWebhookNoteMergeRequestObjectAttributes objectAttributes;
    private GitLabWebhookNoteMergeRequest mergeRequest;

    private GitLabWebhookNoteMergeRequestEventBuilder() {}

    public static GitLabWebhookNoteMergeRequestEventBuilder builder() {
        return new GitLabWebhookNoteMergeRequestEventBuilder();
    }

    public static GitLabWebhookNoteMergeRequestEventBuilder builder(final GitLabWebhookNoteMergeRequestEvent from) {
        return new GitLabWebhookNoteMergeRequestEventBuilder()
                .objectKind(from.objectKind())
                .eventType(from.eventType())
                .user(from.user())
                .projectId(from.projectId())
                .project(from.project())
                .repository(from.repository())
                .objectAttributes(from.objectAttributes())
                .mergeRequest(from.mergeRequest());
    }

    public GitLabWebhookNoteMergeRequestEventBuilder objectKind(final GitLabWebhookObjectKind objectKind) {
        this.objectKind = objectKind;
        return this;
    }

    public GitLabWebhookNoteMergeRequestEventBuilder eventType(final GitLabWebhookEventType eventType) {
        this.eventType = eventType;
        return this;
    }

    public GitLabWebhookNoteMergeRequestEventBuilder user(final GitLabWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitLabWebhookNoteMergeRequestEventBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWebhookNoteMergeRequestEventBuilder project(final GitLabWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitLabWebhookNoteMergeRequestEventBuilder repository(final GitLabWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitLabWebhookNoteMergeRequestEventBuilder objectAttributes(final GitLabWebhookNoteMergeRequestObjectAttributes objectAttributes) {
        this.objectAttributes = objectAttributes;
        return this;
    }

    public GitLabWebhookNoteMergeRequestEventBuilder mergeRequest(final GitLabWebhookNoteMergeRequest mergeRequest) {
        this.mergeRequest = mergeRequest;
        return this;
    }

    public GitLabWebhookNoteMergeRequestEvent build() {
        return new GitLabWebhookNoteMergeRequestEvent(objectKind, eventType, user, projectId, project, repository, objectAttributes, mergeRequest);
    }
}
