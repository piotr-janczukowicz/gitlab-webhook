package io.github.piotr_janczukowicz.gitlab.webhook.issue;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabWebhookIssueChangesUpdatedAtBuilder {

    private Instant previous;
    private Instant current;

    private GitLabWebhookIssueChangesUpdatedAtBuilder() {}

    public static GitLabWebhookIssueChangesUpdatedAtBuilder builder() {
        return new GitLabWebhookIssueChangesUpdatedAtBuilder();
    }

    public static GitLabWebhookIssueChangesUpdatedAtBuilder builder(final GitLabWebhookIssueChangesUpdatedAt from) {
        return new GitLabWebhookIssueChangesUpdatedAtBuilder()
                .previous(from.previous())
                .current(from.current());
    }

    public GitLabWebhookIssueChangesUpdatedAtBuilder previous(final Instant previous) {
        this.previous = previous;
        return this;
    }

    public GitLabWebhookIssueChangesUpdatedAtBuilder current(final Instant current) {
        this.current = current;
        return this;
    }

    public GitLabWebhookIssueChangesUpdatedAt build() {
        return new GitLabWebhookIssueChangesUpdatedAt(previous, current);
    }
}
