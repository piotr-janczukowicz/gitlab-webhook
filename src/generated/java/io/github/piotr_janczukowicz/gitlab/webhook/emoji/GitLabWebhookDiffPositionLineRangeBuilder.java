package io.github.piotr_janczukowicz.gitlab.webhook.emoji;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookDiffPositionLineRangeBuilder {

    private GitLabWebhookDiffPositionLine start;
    private GitLabWebhookDiffPositionLine end;

    private GitLabWebhookDiffPositionLineRangeBuilder() {}

    public static GitLabWebhookDiffPositionLineRangeBuilder builder() {
        return new GitLabWebhookDiffPositionLineRangeBuilder();
    }

    public static GitLabWebhookDiffPositionLineRangeBuilder builder(final GitLabWebhookDiffPositionLineRange from) {
        return new GitLabWebhookDiffPositionLineRangeBuilder()
                .start(from.start())
                .end(from.end());
    }

    public GitLabWebhookDiffPositionLineRangeBuilder start(final GitLabWebhookDiffPositionLine start) {
        this.start = start;
        return this;
    }

    public GitLabWebhookDiffPositionLineRangeBuilder end(final GitLabWebhookDiffPositionLine end) {
        this.end = end;
        return this;
    }

    public GitLabWebhookDiffPositionLineRange build() {
        return new GitLabWebhookDiffPositionLineRange(start, end);
    }
}
