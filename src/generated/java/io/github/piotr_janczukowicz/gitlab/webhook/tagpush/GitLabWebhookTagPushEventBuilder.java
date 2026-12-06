package io.github.piotr_janczukowicz.gitlab.webhook.tagpush;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookCommit;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventName;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookRepository;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabWebhookTagPushEventBuilder {

    private GitLabWebhookObjectKind objectKind;
    private GitLabWebhookEventName eventName;
    private String before;
    private String after;
    private String ref;
    private Boolean refProtected;
    private String checkoutSha;
    private String message;
    private Long userId;
    private String userName;
    private String userUsername;
    private String userEmail;
    private String userAvatar;
    private Long projectId;
    private GitLabWebhookProject project;
    private List<GitLabWebhookCommit> commits;
    private Integer totalCommitsCount;
    private Map<String, Object> pushOptions;
    private GitLabWebhookRepository repository;

    private GitLabWebhookTagPushEventBuilder() {}

    public static GitLabWebhookTagPushEventBuilder builder() {
        return new GitLabWebhookTagPushEventBuilder();
    }

    public static GitLabWebhookTagPushEventBuilder builder(final GitLabWebhookTagPushEvent from) {
        return new GitLabWebhookTagPushEventBuilder()
                .objectKind(from.objectKind())
                .eventName(from.eventName())
                .before(from.before())
                .after(from.after())
                .ref(from.ref())
                .refProtected(from.refProtected())
                .checkoutSha(from.checkoutSha())
                .message(from.message())
                .userId(from.userId())
                .userName(from.userName())
                .userUsername(from.userUsername())
                .userEmail(from.userEmail())
                .userAvatar(from.userAvatar())
                .projectId(from.projectId())
                .project(from.project())
                .commits(from.commits())
                .totalCommitsCount(from.totalCommitsCount())
                .pushOptions(from.pushOptions())
                .repository(from.repository());
    }

    public GitLabWebhookTagPushEventBuilder objectKind(final GitLabWebhookObjectKind objectKind) {
        this.objectKind = objectKind;
        return this;
    }

    public GitLabWebhookTagPushEventBuilder eventName(final GitLabWebhookEventName eventName) {
        this.eventName = eventName;
        return this;
    }

    public GitLabWebhookTagPushEventBuilder before(final String before) {
        this.before = before;
        return this;
    }

    public GitLabWebhookTagPushEventBuilder after(final String after) {
        this.after = after;
        return this;
    }

    public GitLabWebhookTagPushEventBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabWebhookTagPushEventBuilder refProtected(final Boolean refProtected) {
        this.refProtected = refProtected;
        return this;
    }

    public GitLabWebhookTagPushEventBuilder checkoutSha(final String checkoutSha) {
        this.checkoutSha = checkoutSha;
        return this;
    }

    public GitLabWebhookTagPushEventBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabWebhookTagPushEventBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabWebhookTagPushEventBuilder userName(final String userName) {
        this.userName = userName;
        return this;
    }

    public GitLabWebhookTagPushEventBuilder userUsername(final String userUsername) {
        this.userUsername = userUsername;
        return this;
    }

    public GitLabWebhookTagPushEventBuilder userEmail(final String userEmail) {
        this.userEmail = userEmail;
        return this;
    }

    public GitLabWebhookTagPushEventBuilder userAvatar(final String userAvatar) {
        this.userAvatar = userAvatar;
        return this;
    }

    public GitLabWebhookTagPushEventBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWebhookTagPushEventBuilder project(final GitLabWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitLabWebhookTagPushEventBuilder commits(final List<GitLabWebhookCommit> commits) {
        this.commits = commits;
        return this;
    }

    public GitLabWebhookTagPushEventBuilder totalCommitsCount(final Integer totalCommitsCount) {
        this.totalCommitsCount = totalCommitsCount;
        return this;
    }

    public GitLabWebhookTagPushEventBuilder pushOptions(final Map<String, Object> pushOptions) {
        this.pushOptions = pushOptions;
        return this;
    }

    public GitLabWebhookTagPushEventBuilder repository(final GitLabWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitLabWebhookTagPushEvent build() {
        return new GitLabWebhookTagPushEvent(objectKind, eventName, before, after, ref, refProtected, checkoutSha, message, userId, userName, userUsername, userEmail, userAvatar, projectId, project, commits, totalCommitsCount, pushOptions, repository);
    }
}
