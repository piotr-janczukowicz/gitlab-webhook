package io.github.piotr_janczukowicz.gitlab.webhook.wikipage;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;

@Generated
public final class GitLabWebhookWikiPageEventBuilder {

    private GitLabWebhookObjectKind objectKind;
    private GitLabWebhookUser user;
    private GitLabWebhookProject project;
    private GitLabWebhookWikiPageWiki wiki;
    private GitLabWebhookWikiPageObjectAttributes objectAttributes;

    private GitLabWebhookWikiPageEventBuilder() {}

    public static GitLabWebhookWikiPageEventBuilder builder() {
        return new GitLabWebhookWikiPageEventBuilder();
    }

    public static GitLabWebhookWikiPageEventBuilder builder(final GitLabWebhookWikiPageEvent from) {
        return new GitLabWebhookWikiPageEventBuilder()
                .objectKind(from.objectKind())
                .user(from.user())
                .project(from.project())
                .wiki(from.wiki())
                .objectAttributes(from.objectAttributes());
    }

    public GitLabWebhookWikiPageEventBuilder objectKind(final GitLabWebhookObjectKind objectKind) {
        this.objectKind = objectKind;
        return this;
    }

    public GitLabWebhookWikiPageEventBuilder user(final GitLabWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitLabWebhookWikiPageEventBuilder project(final GitLabWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitLabWebhookWikiPageEventBuilder wiki(final GitLabWebhookWikiPageWiki wiki) {
        this.wiki = wiki;
        return this;
    }

    public GitLabWebhookWikiPageEventBuilder objectAttributes(final GitLabWebhookWikiPageObjectAttributes objectAttributes) {
        this.objectAttributes = objectAttributes;
        return this;
    }

    public GitLabWebhookWikiPageEvent build() {
        return new GitLabWebhookWikiPageEvent(objectKind, user, project, wiki, objectAttributes);
    }
}
