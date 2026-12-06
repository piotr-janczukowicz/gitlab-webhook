package io.github.piotr_janczukowicz.gitlab.webhook.note;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookRepository;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;

@Generated
public final class GitLabWebhookNoteSnippetEventBuilder {

    private GitLabWebhookObjectKind objectKind;
    private GitLabWebhookEventType eventType;
    private GitLabWebhookUser user;
    private Long projectId;
    private GitLabWebhookProject project;
    private GitLabWebhookRepository repository;
    private GitLabWebhookNoteSnippetObjectAttributes objectAttributes;
    private GitLabWebhookNoteSnippet snippet;

    private GitLabWebhookNoteSnippetEventBuilder() {}

    public static GitLabWebhookNoteSnippetEventBuilder builder() {
        return new GitLabWebhookNoteSnippetEventBuilder();
    }

    public static GitLabWebhookNoteSnippetEventBuilder builder(final GitLabWebhookNoteSnippetEvent from) {
        return new GitLabWebhookNoteSnippetEventBuilder()
                .objectKind(from.objectKind())
                .eventType(from.eventType())
                .user(from.user())
                .projectId(from.projectId())
                .project(from.project())
                .repository(from.repository())
                .objectAttributes(from.objectAttributes())
                .snippet(from.snippet());
    }

    public GitLabWebhookNoteSnippetEventBuilder objectKind(final GitLabWebhookObjectKind objectKind) {
        this.objectKind = objectKind;
        return this;
    }

    public GitLabWebhookNoteSnippetEventBuilder eventType(final GitLabWebhookEventType eventType) {
        this.eventType = eventType;
        return this;
    }

    public GitLabWebhookNoteSnippetEventBuilder user(final GitLabWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitLabWebhookNoteSnippetEventBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWebhookNoteSnippetEventBuilder project(final GitLabWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitLabWebhookNoteSnippetEventBuilder repository(final GitLabWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitLabWebhookNoteSnippetEventBuilder objectAttributes(final GitLabWebhookNoteSnippetObjectAttributes objectAttributes) {
        this.objectAttributes = objectAttributes;
        return this;
    }

    public GitLabWebhookNoteSnippetEventBuilder snippet(final GitLabWebhookNoteSnippet snippet) {
        this.snippet = snippet;
        return this;
    }

    public GitLabWebhookNoteSnippetEvent build() {
        return new GitLabWebhookNoteSnippetEvent(objectKind, eventType, user, projectId, project, repository, objectAttributes, snippet);
    }
}
