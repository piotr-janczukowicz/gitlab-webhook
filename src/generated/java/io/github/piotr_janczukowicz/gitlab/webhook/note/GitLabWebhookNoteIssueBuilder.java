package io.github.piotr_janczukowicz.gitlab.webhook.note;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookLabel;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitLabWebhookNoteIssueBuilder {

    private Long id;
    private String title;
    private List<@Nullable Long> assigneeIds;
    private Long assigneeId;
    private Long authorId;
    private Long projectId;
    private Instant createdAt;
    private Instant updatedAt;
    private Integer position;
    private String branchName;
    private String description;
    private Long milestoneId;
    private String state;
    private Integer iid;
    private List<GitLabWebhookLabel> labels;

    private GitLabWebhookNoteIssueBuilder() {}

    public static GitLabWebhookNoteIssueBuilder builder() {
        return new GitLabWebhookNoteIssueBuilder();
    }

    public static GitLabWebhookNoteIssueBuilder builder(final GitLabWebhookNoteIssue from) {
        return new GitLabWebhookNoteIssueBuilder()
                .id(from.id())
                .title(from.title())
                .assigneeIds(from.assigneeIds())
                .assigneeId(from.assigneeId())
                .authorId(from.authorId())
                .projectId(from.projectId())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .position(from.position())
                .branchName(from.branchName())
                .description(from.description())
                .milestoneId(from.milestoneId())
                .state(from.state())
                .iid(from.iid())
                .labels(from.labels());
    }

    public GitLabWebhookNoteIssueBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookNoteIssueBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWebhookNoteIssueBuilder assigneeIds(final List<@Nullable Long> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitLabWebhookNoteIssueBuilder assigneeId(final Long assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabWebhookNoteIssueBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabWebhookNoteIssueBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWebhookNoteIssueBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookNoteIssueBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWebhookNoteIssueBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitLabWebhookNoteIssueBuilder branchName(final String branchName) {
        this.branchName = branchName;
        return this;
    }

    public GitLabWebhookNoteIssueBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWebhookNoteIssueBuilder milestoneId(final Long milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabWebhookNoteIssueBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabWebhookNoteIssueBuilder iid(final Integer iid) {
        this.iid = iid;
        return this;
    }

    public GitLabWebhookNoteIssueBuilder labels(final List<GitLabWebhookLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabWebhookNoteIssue build() {
        return new GitLabWebhookNoteIssue(id, title, assigneeIds, assigneeId, authorId, projectId, createdAt, updatedAt, position, branchName, description, milestoneId, state, iid, labels);
    }
}
