package io.github.piotr_janczukowicz.gitlab.webhook.emoji;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;

@Generated
public final class GitLabWebhookEmojiEventBuilder {

    private GitLabWebhookObjectKind objectKind;
    private GitLabWebhookEventType eventType;
    private GitLabWebhookUser user;
    private Long projectId;
    private GitLabWebhookProject project;
    private GitLabWebhookEmojiObjectAttributes objectAttributes;
    private GitLabWebhookEmojiNote note;
    private GitLabWebhookEmojiIssue issue;

    private GitLabWebhookEmojiEventBuilder() {}

    public static GitLabWebhookEmojiEventBuilder builder() {
        return new GitLabWebhookEmojiEventBuilder();
    }

    public static GitLabWebhookEmojiEventBuilder builder(final GitLabWebhookEmojiEvent from) {
        return new GitLabWebhookEmojiEventBuilder()
                .objectKind(from.objectKind())
                .eventType(from.eventType())
                .user(from.user())
                .projectId(from.projectId())
                .project(from.project())
                .objectAttributes(from.objectAttributes())
                .note(from.note())
                .issue(from.issue());
    }

    public GitLabWebhookEmojiEventBuilder objectKind(final GitLabWebhookObjectKind objectKind) {
        this.objectKind = objectKind;
        return this;
    }

    public GitLabWebhookEmojiEventBuilder eventType(final GitLabWebhookEventType eventType) {
        this.eventType = eventType;
        return this;
    }

    public GitLabWebhookEmojiEventBuilder user(final GitLabWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitLabWebhookEmojiEventBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWebhookEmojiEventBuilder project(final GitLabWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitLabWebhookEmojiEventBuilder objectAttributes(final GitLabWebhookEmojiObjectAttributes objectAttributes) {
        this.objectAttributes = objectAttributes;
        return this;
    }

    public GitLabWebhookEmojiEventBuilder note(final GitLabWebhookEmojiNote note) {
        this.note = note;
        return this;
    }

    public GitLabWebhookEmojiEventBuilder issue(final GitLabWebhookEmojiIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitLabWebhookEmojiEvent build() {
        return new GitLabWebhookEmojiEvent(objectKind, eventType, user, projectId, project, objectAttributes, note, issue);
    }
}
