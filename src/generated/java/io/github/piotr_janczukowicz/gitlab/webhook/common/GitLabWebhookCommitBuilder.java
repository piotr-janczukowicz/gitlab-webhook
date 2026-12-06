package io.github.piotr_janczukowicz.gitlab.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.OffsetDateTime;
import java.util.List;

@Generated
public final class GitLabWebhookCommitBuilder {

    private String id;
    private String message;
    private String title;
    private OffsetDateTime timestamp;
    private String url;
    private GitLabWebhookCommitAuthor author;
    private List<String> added;
    private List<String> modified;
    private List<String> removed;

    private GitLabWebhookCommitBuilder() {}

    public static GitLabWebhookCommitBuilder builder() {
        return new GitLabWebhookCommitBuilder();
    }

    public static GitLabWebhookCommitBuilder builder(final GitLabWebhookCommit from) {
        return new GitLabWebhookCommitBuilder()
                .id(from.id())
                .message(from.message())
                .title(from.title())
                .timestamp(from.timestamp())
                .url(from.url())
                .author(from.author())
                .added(from.added())
                .modified(from.modified())
                .removed(from.removed());
    }

    public GitLabWebhookCommitBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookCommitBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabWebhookCommitBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWebhookCommitBuilder timestamp(final OffsetDateTime timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public GitLabWebhookCommitBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWebhookCommitBuilder author(final GitLabWebhookCommitAuthor author) {
        this.author = author;
        return this;
    }

    public GitLabWebhookCommitBuilder added(final List<String> added) {
        this.added = added;
        return this;
    }

    public GitLabWebhookCommitBuilder modified(final List<String> modified) {
        this.modified = modified;
        return this;
    }

    public GitLabWebhookCommitBuilder removed(final List<String> removed) {
        this.removed = removed;
        return this;
    }

    public GitLabWebhookCommit build() {
        return new GitLabWebhookCommit(id, message, title, timestamp, url, author, added, modified, removed);
    }
}
