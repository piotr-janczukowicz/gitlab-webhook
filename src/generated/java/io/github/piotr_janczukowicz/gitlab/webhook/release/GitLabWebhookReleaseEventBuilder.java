package io.github.piotr_janczukowicz.gitlab.webhook.release;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookCommit;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import java.time.Instant;

@Generated
public final class GitLabWebhookReleaseEventBuilder {

    private Long id;
    private Instant createdAt;
    private String description;
    private String name;
    private Instant releasedAt;
    private String tag;
    private GitLabWebhookObjectKind objectKind;
    private GitLabWebhookProject project;
    private String url;
    private GitLabWebhookReleaseAction action;
    private GitLabWebhookReleaseAssets assets;
    private GitLabWebhookCommit commit;

    private GitLabWebhookReleaseEventBuilder() {}

    public static GitLabWebhookReleaseEventBuilder builder() {
        return new GitLabWebhookReleaseEventBuilder();
    }

    public static GitLabWebhookReleaseEventBuilder builder(final GitLabWebhookReleaseEvent from) {
        return new GitLabWebhookReleaseEventBuilder()
                .id(from.id())
                .createdAt(from.createdAt())
                .description(from.description())
                .name(from.name())
                .releasedAt(from.releasedAt())
                .tag(from.tag())
                .objectKind(from.objectKind())
                .project(from.project())
                .url(from.url())
                .action(from.action())
                .assets(from.assets())
                .commit(from.commit());
    }

    public GitLabWebhookReleaseEventBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookReleaseEventBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookReleaseEventBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWebhookReleaseEventBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookReleaseEventBuilder releasedAt(final Instant releasedAt) {
        this.releasedAt = releasedAt;
        return this;
    }

    public GitLabWebhookReleaseEventBuilder tag(final String tag) {
        this.tag = tag;
        return this;
    }

    public GitLabWebhookReleaseEventBuilder objectKind(final GitLabWebhookObjectKind objectKind) {
        this.objectKind = objectKind;
        return this;
    }

    public GitLabWebhookReleaseEventBuilder project(final GitLabWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitLabWebhookReleaseEventBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWebhookReleaseEventBuilder action(final GitLabWebhookReleaseAction action) {
        this.action = action;
        return this;
    }

    public GitLabWebhookReleaseEventBuilder assets(final GitLabWebhookReleaseAssets assets) {
        this.assets = assets;
        return this;
    }

    public GitLabWebhookReleaseEventBuilder commit(final GitLabWebhookCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitLabWebhookReleaseEvent build() {
        return new GitLabWebhookReleaseEvent(id, createdAt, description, name, releasedAt, tag, objectKind, project, url, action, assets, commit);
    }
}
