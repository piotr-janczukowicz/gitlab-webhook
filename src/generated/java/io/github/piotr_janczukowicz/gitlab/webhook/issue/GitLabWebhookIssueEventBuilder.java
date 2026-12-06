package io.github.piotr_janczukowicz.gitlab.webhook.issue;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookLabel;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookRepository;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;
import java.util.List;

@Generated
public final class GitLabWebhookIssueEventBuilder {

    private GitLabWebhookObjectKind objectKind;
    private GitLabWebhookEventType eventType;
    private GitLabWebhookUser user;
    private GitLabWebhookProject project;
    private GitLabWebhookIssueObjectAttributes objectAttributes;
    private GitLabWebhookRepository repository;
    private List<GitLabWebhookUser> assignees;
    private GitLabWebhookUser assignee;
    private List<GitLabWebhookLabel> labels;
    private GitLabWebhookIssueChanges changes;

    private GitLabWebhookIssueEventBuilder() {}

    public static GitLabWebhookIssueEventBuilder builder() {
        return new GitLabWebhookIssueEventBuilder();
    }

    public static GitLabWebhookIssueEventBuilder builder(final GitLabWebhookIssueEvent from) {
        return new GitLabWebhookIssueEventBuilder()
                .objectKind(from.objectKind())
                .eventType(from.eventType())
                .user(from.user())
                .project(from.project())
                .objectAttributes(from.objectAttributes())
                .repository(from.repository())
                .assignees(from.assignees())
                .assignee(from.assignee())
                .labels(from.labels())
                .changes(from.changes());
    }

    public GitLabWebhookIssueEventBuilder objectKind(final GitLabWebhookObjectKind objectKind) {
        this.objectKind = objectKind;
        return this;
    }

    public GitLabWebhookIssueEventBuilder eventType(final GitLabWebhookEventType eventType) {
        this.eventType = eventType;
        return this;
    }

    public GitLabWebhookIssueEventBuilder user(final GitLabWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitLabWebhookIssueEventBuilder project(final GitLabWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitLabWebhookIssueEventBuilder objectAttributes(final GitLabWebhookIssueObjectAttributes objectAttributes) {
        this.objectAttributes = objectAttributes;
        return this;
    }

    public GitLabWebhookIssueEventBuilder repository(final GitLabWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitLabWebhookIssueEventBuilder assignees(final List<GitLabWebhookUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitLabWebhookIssueEventBuilder assignee(final GitLabWebhookUser assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitLabWebhookIssueEventBuilder labels(final List<GitLabWebhookLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabWebhookIssueEventBuilder changes(final GitLabWebhookIssueChanges changes) {
        this.changes = changes;
        return this;
    }

    public GitLabWebhookIssueEvent build() {
        return new GitLabWebhookIssueEvent(objectKind, eventType, user, project, objectAttributes, repository, assignees, assignee, labels, changes);
    }
}
