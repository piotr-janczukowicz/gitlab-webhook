package io.github.piotr_janczukowicz.gitlab.webhook.note;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookCommit;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookRepository;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;

@Generated
public final class GitLabWebhookNoteCommitEventBuilder {

    private GitLabWebhookObjectKind objectKind;
    private GitLabWebhookEventType eventType;
    private GitLabWebhookUser user;
    private Long projectId;
    private GitLabWebhookProject project;
    private GitLabWebhookRepository repository;
    private GitLabWebhookNoteCommitObjectAttributes objectAttributes;
    private GitLabWebhookCommit commit;

    private GitLabWebhookNoteCommitEventBuilder() {}

    public static GitLabWebhookNoteCommitEventBuilder builder() {
        return new GitLabWebhookNoteCommitEventBuilder();
    }

    public static GitLabWebhookNoteCommitEventBuilder builder(final GitLabWebhookNoteCommitEvent from) {
        return new GitLabWebhookNoteCommitEventBuilder()
                .objectKind(from.objectKind())
                .eventType(from.eventType())
                .user(from.user())
                .projectId(from.projectId())
                .project(from.project())
                .repository(from.repository())
                .objectAttributes(from.objectAttributes())
                .commit(from.commit());
    }

    public GitLabWebhookNoteCommitEventBuilder objectKind(final GitLabWebhookObjectKind objectKind) {
        this.objectKind = objectKind;
        return this;
    }

    public GitLabWebhookNoteCommitEventBuilder eventType(final GitLabWebhookEventType eventType) {
        this.eventType = eventType;
        return this;
    }

    public GitLabWebhookNoteCommitEventBuilder user(final GitLabWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitLabWebhookNoteCommitEventBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWebhookNoteCommitEventBuilder project(final GitLabWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitLabWebhookNoteCommitEventBuilder repository(final GitLabWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitLabWebhookNoteCommitEventBuilder objectAttributes(final GitLabWebhookNoteCommitObjectAttributes objectAttributes) {
        this.objectAttributes = objectAttributes;
        return this;
    }

    public GitLabWebhookNoteCommitEventBuilder commit(final GitLabWebhookCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitLabWebhookNoteCommitEvent build() {
        return new GitLabWebhookNoteCommitEvent(objectKind, eventType, user, projectId, project, repository, objectAttributes, commit);
    }
}
