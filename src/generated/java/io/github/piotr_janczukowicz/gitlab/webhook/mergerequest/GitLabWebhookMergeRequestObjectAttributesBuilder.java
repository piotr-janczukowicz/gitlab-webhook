package io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookCommit;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookLabel;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabWebhookMergeRequestObjectAttributesBuilder {

    private Long authorId;
    private Instant createdAt;
    private String description;
    private Boolean draft;
    private Long headPipelineId;
    private Long id;
    private Integer iid;
    private Instant lastEditedAt;
    private Long lastEditedById;
    private String mergeCommitSha;
    private Instant mergedAt;
    private String mergeError;
    private GitLabWebhookMergeRequestObjectAttributesMergeParams mergeParams;
    private String mergeStatus;
    private Long mergeUserId;
    private Boolean mergeWhenPipelineSucceeds;
    private Long milestoneId;
    private String sourceBranch;
    private Long sourceProjectId;
    private String squashCommitSha;
    private Long stateId;
    private String targetBranch;
    private Boolean targetBranchProtected;
    private Long targetProjectId;
    private Integer timeEstimate;
    private String title;
    private Instant updatedAt;
    private Long updatedById;
    private Instant preparedAt;
    private List<Long> assigneeIds;
    private Boolean blockingDiscussionsResolved;
    private String detailedMergeStatus;
    private Boolean firstContribution;
    private String humanTimeChange;
    private String humanTimeEstimate;
    private String humanTotalTimeSpent;
    private List<GitLabWebhookLabel> labels;
    private GitLabWebhookCommit lastCommit;
    private List<Long> reviewerIds;
    private GitLabWebhookProject source;
    private String state;
    private Boolean system;
    private GitLabWebhookProject target;
    private Integer timeChange;
    private Integer totalTimeSpent;
    private String url;
    private List<GitLabWebhookMergeRequestObjectAttributesApprovalRule> approvalRules;
    private Integer addedLines;
    private Integer deletedLines;
    private Integer changedLines;
    private Integer fileCount;
    private GitLabWebhookMergeRequestObjectAttributesAction action;
    private Instant actionedAt;

    private GitLabWebhookMergeRequestObjectAttributesBuilder() {}

    public static GitLabWebhookMergeRequestObjectAttributesBuilder builder() {
        return new GitLabWebhookMergeRequestObjectAttributesBuilder();
    }

    public static GitLabWebhookMergeRequestObjectAttributesBuilder builder(final GitLabWebhookMergeRequestObjectAttributes from) {
        return new GitLabWebhookMergeRequestObjectAttributesBuilder()
                .authorId(from.authorId())
                .createdAt(from.createdAt())
                .description(from.description())
                .draft(from.draft())
                .headPipelineId(from.headPipelineId())
                .id(from.id())
                .iid(from.iid())
                .lastEditedAt(from.lastEditedAt())
                .lastEditedById(from.lastEditedById())
                .mergeCommitSha(from.mergeCommitSha())
                .mergedAt(from.mergedAt())
                .mergeError(from.mergeError())
                .mergeParams(from.mergeParams())
                .mergeStatus(from.mergeStatus())
                .mergeUserId(from.mergeUserId())
                .mergeWhenPipelineSucceeds(from.mergeWhenPipelineSucceeds())
                .milestoneId(from.milestoneId())
                .sourceBranch(from.sourceBranch())
                .sourceProjectId(from.sourceProjectId())
                .squashCommitSha(from.squashCommitSha())
                .stateId(from.stateId())
                .targetBranch(from.targetBranch())
                .targetBranchProtected(from.targetBranchProtected())
                .targetProjectId(from.targetProjectId())
                .timeEstimate(from.timeEstimate())
                .title(from.title())
                .updatedAt(from.updatedAt())
                .updatedById(from.updatedById())
                .preparedAt(from.preparedAt())
                .assigneeIds(from.assigneeIds())
                .blockingDiscussionsResolved(from.blockingDiscussionsResolved())
                .detailedMergeStatus(from.detailedMergeStatus())
                .firstContribution(from.firstContribution())
                .humanTimeChange(from.humanTimeChange())
                .humanTimeEstimate(from.humanTimeEstimate())
                .humanTotalTimeSpent(from.humanTotalTimeSpent())
                .labels(from.labels())
                .lastCommit(from.lastCommit())
                .reviewerIds(from.reviewerIds())
                .source(from.source())
                .state(from.state())
                .system(from.system())
                .target(from.target())
                .timeChange(from.timeChange())
                .totalTimeSpent(from.totalTimeSpent())
                .url(from.url())
                .approvalRules(from.approvalRules())
                .addedLines(from.addedLines())
                .deletedLines(from.deletedLines())
                .changedLines(from.changedLines())
                .fileCount(from.fileCount())
                .action(from.action())
                .actionedAt(from.actionedAt());
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder headPipelineId(final Long headPipelineId) {
        this.headPipelineId = headPipelineId;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder iid(final Integer iid) {
        this.iid = iid;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder lastEditedAt(final Instant lastEditedAt) {
        this.lastEditedAt = lastEditedAt;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder lastEditedById(final Long lastEditedById) {
        this.lastEditedById = lastEditedById;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder mergeCommitSha(final String mergeCommitSha) {
        this.mergeCommitSha = mergeCommitSha;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder mergeError(final String mergeError) {
        this.mergeError = mergeError;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder mergeParams(final GitLabWebhookMergeRequestObjectAttributesMergeParams mergeParams) {
        this.mergeParams = mergeParams;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder mergeStatus(final String mergeStatus) {
        this.mergeStatus = mergeStatus;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder mergeUserId(final Long mergeUserId) {
        this.mergeUserId = mergeUserId;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder mergeWhenPipelineSucceeds(final Boolean mergeWhenPipelineSucceeds) {
        this.mergeWhenPipelineSucceeds = mergeWhenPipelineSucceeds;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder milestoneId(final Long milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder sourceBranch(final String sourceBranch) {
        this.sourceBranch = sourceBranch;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder sourceProjectId(final Long sourceProjectId) {
        this.sourceProjectId = sourceProjectId;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder squashCommitSha(final String squashCommitSha) {
        this.squashCommitSha = squashCommitSha;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder stateId(final Long stateId) {
        this.stateId = stateId;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder targetBranchProtected(final Boolean targetBranchProtected) {
        this.targetBranchProtected = targetBranchProtected;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder targetProjectId(final Long targetProjectId) {
        this.targetProjectId = targetProjectId;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder timeEstimate(final Integer timeEstimate) {
        this.timeEstimate = timeEstimate;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder updatedById(final Long updatedById) {
        this.updatedById = updatedById;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder preparedAt(final Instant preparedAt) {
        this.preparedAt = preparedAt;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder assigneeIds(final List<Long> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder blockingDiscussionsResolved(final Boolean blockingDiscussionsResolved) {
        this.blockingDiscussionsResolved = blockingDiscussionsResolved;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder detailedMergeStatus(final String detailedMergeStatus) {
        this.detailedMergeStatus = detailedMergeStatus;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder firstContribution(final Boolean firstContribution) {
        this.firstContribution = firstContribution;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder humanTimeChange(final String humanTimeChange) {
        this.humanTimeChange = humanTimeChange;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder humanTimeEstimate(final String humanTimeEstimate) {
        this.humanTimeEstimate = humanTimeEstimate;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder humanTotalTimeSpent(final String humanTotalTimeSpent) {
        this.humanTotalTimeSpent = humanTotalTimeSpent;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder labels(final List<GitLabWebhookLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder lastCommit(final GitLabWebhookCommit lastCommit) {
        this.lastCommit = lastCommit;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder reviewerIds(final List<Long> reviewerIds) {
        this.reviewerIds = reviewerIds;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder source(final GitLabWebhookProject source) {
        this.source = source;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder system(final Boolean system) {
        this.system = system;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder target(final GitLabWebhookProject target) {
        this.target = target;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder timeChange(final Integer timeChange) {
        this.timeChange = timeChange;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder totalTimeSpent(final Integer totalTimeSpent) {
        this.totalTimeSpent = totalTimeSpent;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder approvalRules(final List<GitLabWebhookMergeRequestObjectAttributesApprovalRule> approvalRules) {
        this.approvalRules = approvalRules;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder addedLines(final Integer addedLines) {
        this.addedLines = addedLines;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder deletedLines(final Integer deletedLines) {
        this.deletedLines = deletedLines;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder changedLines(final Integer changedLines) {
        this.changedLines = changedLines;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder fileCount(final Integer fileCount) {
        this.fileCount = fileCount;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder action(final GitLabWebhookMergeRequestObjectAttributesAction action) {
        this.action = action;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributesBuilder actionedAt(final Instant actionedAt) {
        this.actionedAt = actionedAt;
        return this;
    }

    public GitLabWebhookMergeRequestObjectAttributes build() {
        return new GitLabWebhookMergeRequestObjectAttributes(authorId, createdAt, description, draft, headPipelineId, id, iid, lastEditedAt, lastEditedById, mergeCommitSha, mergedAt, mergeError, mergeParams, mergeStatus, mergeUserId, mergeWhenPipelineSucceeds, milestoneId, sourceBranch, sourceProjectId, squashCommitSha, stateId, targetBranch, targetBranchProtected, targetProjectId, timeEstimate, title, updatedAt, updatedById, preparedAt, assigneeIds, blockingDiscussionsResolved, detailedMergeStatus, firstContribution, humanTimeChange, humanTimeEstimate, humanTotalTimeSpent, labels, lastCommit, reviewerIds, source, state, system, target, timeChange, totalTimeSpent, url, approvalRules, addedLines, deletedLines, changedLines, fileCount, action, actionedAt);
    }
}
