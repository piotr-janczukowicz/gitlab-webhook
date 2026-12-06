package io.github.piotr_janczukowicz.gitlab.webhook.milestone;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabWebhookMilestoneObjectAttributesBuilder {

    private Long id;
    private Integer iid;
    private String title;
    private String description;
    private String state;
    private Instant createdAt;
    private Instant updatedAt;
    private LocalDate dueDate;
    private LocalDate startDate;
    private Long groupId;
    private Long projectId;

    private GitLabWebhookMilestoneObjectAttributesBuilder() {}

    public static GitLabWebhookMilestoneObjectAttributesBuilder builder() {
        return new GitLabWebhookMilestoneObjectAttributesBuilder();
    }

    public static GitLabWebhookMilestoneObjectAttributesBuilder builder(final GitLabWebhookMilestoneObjectAttributes from) {
        return new GitLabWebhookMilestoneObjectAttributesBuilder()
                .id(from.id())
                .iid(from.iid())
                .title(from.title())
                .description(from.description())
                .state(from.state())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .dueDate(from.dueDate())
                .startDate(from.startDate())
                .groupId(from.groupId())
                .projectId(from.projectId());
    }

    public GitLabWebhookMilestoneObjectAttributesBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookMilestoneObjectAttributesBuilder iid(final Integer iid) {
        this.iid = iid;
        return this;
    }

    public GitLabWebhookMilestoneObjectAttributesBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWebhookMilestoneObjectAttributesBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWebhookMilestoneObjectAttributesBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabWebhookMilestoneObjectAttributesBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebhookMilestoneObjectAttributesBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWebhookMilestoneObjectAttributesBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabWebhookMilestoneObjectAttributesBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabWebhookMilestoneObjectAttributesBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabWebhookMilestoneObjectAttributesBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWebhookMilestoneObjectAttributes build() {
        return new GitLabWebhookMilestoneObjectAttributes(id, iid, title, description, state, createdAt, updatedAt, dueDate, startDate, groupId, projectId);
    }
}
