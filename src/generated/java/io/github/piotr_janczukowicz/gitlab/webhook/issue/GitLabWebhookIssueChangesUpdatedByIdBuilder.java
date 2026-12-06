package io.github.piotr_janczukowicz.gitlab.webhook.issue;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookIssueChangesUpdatedByIdBuilder {

    private Integer previous;
    private Integer current;

    private GitLabWebhookIssueChangesUpdatedByIdBuilder() {}

    public static GitLabWebhookIssueChangesUpdatedByIdBuilder builder() {
        return new GitLabWebhookIssueChangesUpdatedByIdBuilder();
    }

    public static GitLabWebhookIssueChangesUpdatedByIdBuilder builder(final GitLabWebhookIssueChangesUpdatedById from) {
        return new GitLabWebhookIssueChangesUpdatedByIdBuilder()
                .previous(from.previous())
                .current(from.current());
    }

    public GitLabWebhookIssueChangesUpdatedByIdBuilder previous(final Integer previous) {
        this.previous = previous;
        return this;
    }

    public GitLabWebhookIssueChangesUpdatedByIdBuilder current(final Integer current) {
        this.current = current;
        return this;
    }

    public GitLabWebhookIssueChangesUpdatedById build() {
        return new GitLabWebhookIssueChangesUpdatedById(previous, current);
    }
}
