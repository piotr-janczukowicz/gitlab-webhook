package io.github.piotr_janczukowicz.gitlab.webhook.issue;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookIssueChangesBuilder {

    private GitLabWebhookIssueChangesUpdatedById updatedById;
    private GitLabWebhookIssueChangesUpdatedAt updatedAt;
    private GitLabWebhookIssueChangesLabels labels;

    private GitLabWebhookIssueChangesBuilder() {}

    public static GitLabWebhookIssueChangesBuilder builder() {
        return new GitLabWebhookIssueChangesBuilder();
    }

    public static GitLabWebhookIssueChangesBuilder builder(final GitLabWebhookIssueChanges from) {
        return new GitLabWebhookIssueChangesBuilder()
                .updatedById(from.updatedById())
                .updatedAt(from.updatedAt())
                .labels(from.labels());
    }

    public GitLabWebhookIssueChangesBuilder updatedById(final GitLabWebhookIssueChangesUpdatedById updatedById) {
        this.updatedById = updatedById;
        return this;
    }

    public GitLabWebhookIssueChangesBuilder updatedAt(final GitLabWebhookIssueChangesUpdatedAt updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWebhookIssueChangesBuilder labels(final GitLabWebhookIssueChangesLabels labels) {
        this.labels = labels;
        return this;
    }

    public GitLabWebhookIssueChanges build() {
        return new GitLabWebhookIssueChanges(updatedById, updatedAt, labels);
    }
}
