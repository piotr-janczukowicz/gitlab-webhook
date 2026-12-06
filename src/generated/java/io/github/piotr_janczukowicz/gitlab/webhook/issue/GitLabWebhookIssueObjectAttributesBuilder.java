package io.github.piotr_janczukowicz.gitlab.webhook.issue;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookLabel;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabWebhookIssueObjectAttributesBuilder {

    private Long id;
    private String title;
    private List<Long> assigneeIds;
    private Long assigneeId;
    private Long authorId;
    private Long projectId;
    private Instant createdAt;
    private Instant updatedAt;
    private Long updatedById;
    private Instant lastEditedAt;
    private Long lastEditedById;
    private Integer relativePosition;
    private String description;
    private Long milestoneId;
    private Long stateId;
    private Boolean confidential;
    private Boolean discussionLocked;
    private LocalDate dueDate;
    private LocalDate startDate;
    private Long movedToId;
    private Long duplicatedToId;
    private Integer timeEstimate;
    private Integer totalTimeSpent;
    private Integer timeChange;
    private String humanTotalTimeSpent;
    private String humanTimeEstimate;
    private String humanTimeChange;
    private Integer weight;
    private String healthStatus;
    private String type;
    private Integer iid;
    private String url;
    private String state;
    private GitLabWebhookIssueObjectAttributesAction action;
    private String severity;
    private String escalationStatus;
    private GitLabWebhookIssueObjectAttributesEscalationPolicy escalationPolicy;
    private List<GitLabWebhookLabel> labels;

    private GitLabWebhookIssueObjectAttributesBuilder() {}

    public static GitLabWebhookIssueObjectAttributesBuilder builder() {
        return new GitLabWebhookIssueObjectAttributesBuilder();
    }

    public static GitLabWebhookIssueObjectAttributesBuilder builder(final GitLabWebhookIssueObjectAttributes from) {
        return new GitLabWebhookIssueObjectAttributesBuilder()
                .id(from.id())
                .title(from.title())
                .assigneeIds(from.assigneeIds())
                .assigneeId(from.assigneeId())
                .authorId(from.authorId())
                .projectId(from.projectId())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .updatedById(from.updatedById())
                .lastEditedAt(from.lastEditedAt())
                .lastEditedById(from.lastEditedById())
                .relativePosition(from.relativePosition())
                .description(from.description())
                .milestoneId(from.milestoneId())
                .stateId(from.stateId())
                .confidential(from.confidential())
                .discussionLocked(from.discussionLocked())
                .dueDate(from.dueDate())
                .startDate(from.startDate())
                .movedToId(from.movedToId())
                .duplicatedToId(from.duplicatedToId())
                .timeEstimate(from.timeEstimate())
                .totalTimeSpent(from.totalTimeSpent())
                .timeChange(from.timeChange())
                .humanTotalTimeSpent(from.humanTotalTimeSpent())
                .humanTimeEstimate(from.humanTimeEstimate())
                .humanTimeChange(from.humanTimeChange())
                .weight(from.weight())
                .healthStatus(from.healthStatus())
                .type(from.type())
                .iid(from.iid())
                .url(from.url())
                .state(from.state())
                .action(from.action())
                .severity(from.severity())
                .escalationStatus(from.escalationStatus())
                .escalationPolicy(from.escalationPolicy())
                .labels(from.labels());
    }

    public GitLabWebhookIssueObjectAttributesBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder assigneeIds(final List<Long> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder assigneeId(final Long assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder updatedById(final Long updatedById) {
        this.updatedById = updatedById;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder lastEditedAt(final Instant lastEditedAt) {
        this.lastEditedAt = lastEditedAt;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder lastEditedById(final Long lastEditedById) {
        this.lastEditedById = lastEditedById;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder relativePosition(final Integer relativePosition) {
        this.relativePosition = relativePosition;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder milestoneId(final Long milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder stateId(final Long stateId) {
        this.stateId = stateId;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder discussionLocked(final Boolean discussionLocked) {
        this.discussionLocked = discussionLocked;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder movedToId(final Long movedToId) {
        this.movedToId = movedToId;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder duplicatedToId(final Long duplicatedToId) {
        this.duplicatedToId = duplicatedToId;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder timeEstimate(final Integer timeEstimate) {
        this.timeEstimate = timeEstimate;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder totalTimeSpent(final Integer totalTimeSpent) {
        this.totalTimeSpent = totalTimeSpent;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder timeChange(final Integer timeChange) {
        this.timeChange = timeChange;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder humanTotalTimeSpent(final String humanTotalTimeSpent) {
        this.humanTotalTimeSpent = humanTotalTimeSpent;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder humanTimeEstimate(final String humanTimeEstimate) {
        this.humanTimeEstimate = humanTimeEstimate;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder humanTimeChange(final String humanTimeChange) {
        this.humanTimeChange = humanTimeChange;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder healthStatus(final String healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder iid(final Integer iid) {
        this.iid = iid;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder action(final GitLabWebhookIssueObjectAttributesAction action) {
        this.action = action;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder severity(final String severity) {
        this.severity = severity;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder escalationStatus(final String escalationStatus) {
        this.escalationStatus = escalationStatus;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder escalationPolicy(final GitLabWebhookIssueObjectAttributesEscalationPolicy escalationPolicy) {
        this.escalationPolicy = escalationPolicy;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesBuilder labels(final List<GitLabWebhookLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabWebhookIssueObjectAttributes build() {
        return new GitLabWebhookIssueObjectAttributes(id, title, assigneeIds, assigneeId, authorId, projectId, createdAt, updatedAt, updatedById, lastEditedAt, lastEditedById, relativePosition, description, milestoneId, stateId, confidential, discussionLocked, dueDate, startDate, movedToId, duplicatedToId, timeEstimate, totalTimeSpent, timeChange, humanTotalTimeSpent, humanTimeEstimate, humanTimeChange, weight, healthStatus, type, iid, url, state, action, severity, escalationStatus, escalationPolicy, labels);
    }
}
