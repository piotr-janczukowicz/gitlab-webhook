package io.github.piotr_janczukowicz.gitlab.webhook.emoji;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookLabel;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabWebhookEmojiIssueBuilder {

    private Long authorId;
    private Instant closedAt;
    private Boolean confidential;
    private Instant createdAt;
    private String description;
    private Boolean discussionLocked;
    private LocalDate dueDate;
    private Long id;
    private Integer iid;
    private Instant lastEditedAt;
    private Long lastEditedById;
    private Long milestoneId;
    private Long movedToId;
    private Long duplicatedToId;
    private Long projectId;
    private Integer relativePosition;
    private Long stateId;
    private Integer timeEstimate;
    private String title;
    private Instant updatedAt;
    private Long updatedById;
    private Integer weight;
    private String healthStatus;
    private String url;
    private Integer totalTimeSpent;
    private Integer timeChange;
    private String humanTotalTimeSpent;
    private String humanTimeChange;
    private String humanTimeEstimate;
    private List<Long> assigneeIds;
    private Long assigneeId;
    private List<GitLabWebhookLabel> labels;
    private String state;
    private String severity;

    private GitLabWebhookEmojiIssueBuilder() {}

    public static GitLabWebhookEmojiIssueBuilder builder() {
        return new GitLabWebhookEmojiIssueBuilder();
    }

    public static GitLabWebhookEmojiIssueBuilder builder(final GitLabWebhookEmojiIssue from) {
        return new GitLabWebhookEmojiIssueBuilder()
                .authorId(from.authorId())
                .closedAt(from.closedAt())
                .confidential(from.confidential())
                .createdAt(from.createdAt())
                .description(from.description())
                .discussionLocked(from.discussionLocked())
                .dueDate(from.dueDate())
                .id(from.id())
                .iid(from.iid())
                .lastEditedAt(from.lastEditedAt())
                .lastEditedById(from.lastEditedById())
                .milestoneId(from.milestoneId())
                .movedToId(from.movedToId())
                .duplicatedToId(from.duplicatedToId())
                .projectId(from.projectId())
                .relativePosition(from.relativePosition())
                .stateId(from.stateId())
                .timeEstimate(from.timeEstimate())
                .title(from.title())
                .updatedAt(from.updatedAt())
                .updatedById(from.updatedById())
                .weight(from.weight())
                .healthStatus(from.healthStatus())
                .url(from.url())
                .totalTimeSpent(from.totalTimeSpent())
                .timeChange(from.timeChange())
                .humanTotalTimeSpent(from.humanTotalTimeSpent())
                .humanTimeChange(from.humanTimeChange())
                .humanTimeEstimate(from.humanTimeEstimate())
                .assigneeIds(from.assigneeIds())
                .assigneeId(from.assigneeId())
                .labels(from.labels())
                .state(from.state())
                .severity(from.severity());
    }

    public GitLabWebhookEmojiIssueBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder discussionLocked(final Boolean discussionLocked) {
        this.discussionLocked = discussionLocked;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder iid(final Integer iid) {
        this.iid = iid;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder lastEditedAt(final Instant lastEditedAt) {
        this.lastEditedAt = lastEditedAt;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder lastEditedById(final Long lastEditedById) {
        this.lastEditedById = lastEditedById;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder milestoneId(final Long milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder movedToId(final Long movedToId) {
        this.movedToId = movedToId;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder duplicatedToId(final Long duplicatedToId) {
        this.duplicatedToId = duplicatedToId;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder relativePosition(final Integer relativePosition) {
        this.relativePosition = relativePosition;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder stateId(final Long stateId) {
        this.stateId = stateId;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder timeEstimate(final Integer timeEstimate) {
        this.timeEstimate = timeEstimate;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder updatedById(final Long updatedById) {
        this.updatedById = updatedById;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder healthStatus(final String healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder totalTimeSpent(final Integer totalTimeSpent) {
        this.totalTimeSpent = totalTimeSpent;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder timeChange(final Integer timeChange) {
        this.timeChange = timeChange;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder humanTotalTimeSpent(final String humanTotalTimeSpent) {
        this.humanTotalTimeSpent = humanTotalTimeSpent;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder humanTimeChange(final String humanTimeChange) {
        this.humanTimeChange = humanTimeChange;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder humanTimeEstimate(final String humanTimeEstimate) {
        this.humanTimeEstimate = humanTimeEstimate;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder assigneeIds(final List<Long> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder assigneeId(final Long assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder labels(final List<GitLabWebhookLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabWebhookEmojiIssueBuilder severity(final String severity) {
        this.severity = severity;
        return this;
    }

    public GitLabWebhookEmojiIssue build() {
        return new GitLabWebhookEmojiIssue(authorId, closedAt, confidential, createdAt, description, discussionLocked, dueDate, id, iid, lastEditedAt, lastEditedById, milestoneId, movedToId, duplicatedToId, projectId, relativePosition, stateId, timeEstimate, title, updatedAt, updatedById, weight, healthStatus, url, totalTimeSpent, timeChange, humanTotalTimeSpent, humanTimeChange, humanTimeEstimate, assigneeIds, assigneeId, labels, state, severity);
    }
}
