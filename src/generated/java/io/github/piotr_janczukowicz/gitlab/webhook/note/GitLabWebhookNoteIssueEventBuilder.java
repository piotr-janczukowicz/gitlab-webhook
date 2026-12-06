package io.github.piotr_janczukowicz.gitlab.webhook.note;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookRepository;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;

@Generated
public final class GitLabWebhookNoteIssueEventBuilder {

    private GitLabWebhookObjectKind objectKind;
    private GitLabWebhookEventType eventType;
    private GitLabWebhookUser user;
    private Long projectId;
    private GitLabWebhookProject project;
    private GitLabWebhookRepository repository;
    private GitLabWebhookNoteIssueObjectAttributes objectAttributes;
    private GitLabWebhookNoteIssue issue;

    private GitLabWebhookNoteIssueEventBuilder() {}

    public static GitLabWebhookNoteIssueEventBuilder builder() {
        return new GitLabWebhookNoteIssueEventBuilder();
    }

    public static GitLabWebhookNoteIssueEventBuilder builder(final GitLabWebhookNoteIssueEvent from) {
        return new GitLabWebhookNoteIssueEventBuilder()
                .objectKind(from.objectKind())
                .eventType(from.eventType())
                .user(from.user())
                .projectId(from.projectId())
                .project(from.project())
                .repository(from.repository())
                .objectAttributes(from.objectAttributes())
                .issue(from.issue());
    }

    public GitLabWebhookNoteIssueEventBuilder objectKind(final GitLabWebhookObjectKind objectKind) {
        this.objectKind = objectKind;
        return this;
    }

    public GitLabWebhookNoteIssueEventBuilder eventType(final GitLabWebhookEventType eventType) {
        this.eventType = eventType;
        return this;
    }

    public GitLabWebhookNoteIssueEventBuilder user(final GitLabWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitLabWebhookNoteIssueEventBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWebhookNoteIssueEventBuilder project(final GitLabWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitLabWebhookNoteIssueEventBuilder repository(final GitLabWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitLabWebhookNoteIssueEventBuilder objectAttributes(final GitLabWebhookNoteIssueObjectAttributes objectAttributes) {
        this.objectAttributes = objectAttributes;
        return this;
    }

    public GitLabWebhookNoteIssueEventBuilder issue(final GitLabWebhookNoteIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitLabWebhookNoteIssueEvent build() {
        return new GitLabWebhookNoteIssueEvent(objectKind, eventType, user, projectId, project, repository, objectAttributes, issue);
    }
}
