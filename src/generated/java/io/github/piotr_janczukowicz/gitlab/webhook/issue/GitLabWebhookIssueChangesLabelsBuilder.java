package io.github.piotr_janczukowicz.gitlab.webhook.issue;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookLabel;
import java.util.List;

@Generated
public final class GitLabWebhookIssueChangesLabelsBuilder {

    private List<GitLabWebhookLabel> previous;
    private List<GitLabWebhookLabel> current;

    private GitLabWebhookIssueChangesLabelsBuilder() {}

    public static GitLabWebhookIssueChangesLabelsBuilder builder() {
        return new GitLabWebhookIssueChangesLabelsBuilder();
    }

    public static GitLabWebhookIssueChangesLabelsBuilder builder(final GitLabWebhookIssueChangesLabels from) {
        return new GitLabWebhookIssueChangesLabelsBuilder()
                .previous(from.previous())
                .current(from.current());
    }

    public GitLabWebhookIssueChangesLabelsBuilder previous(final List<GitLabWebhookLabel> previous) {
        this.previous = previous;
        return this;
    }

    public GitLabWebhookIssueChangesLabelsBuilder current(final List<GitLabWebhookLabel> current) {
        this.current = current;
        return this;
    }

    public GitLabWebhookIssueChangesLabels build() {
        return new GitLabWebhookIssueChangesLabels(previous, current);
    }
}
