package io.github.piotr_janczukowicz.gitlab.webhook.emoji;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookDiffPositionLineBuilder {

    private String lineCode;
    private String type;
    private Integer oldLine;
    private Integer newLine;

    private GitLabWebhookDiffPositionLineBuilder() {}

    public static GitLabWebhookDiffPositionLineBuilder builder() {
        return new GitLabWebhookDiffPositionLineBuilder();
    }

    public static GitLabWebhookDiffPositionLineBuilder builder(final GitLabWebhookDiffPositionLine from) {
        return new GitLabWebhookDiffPositionLineBuilder()
                .lineCode(from.lineCode())
                .type(from.type())
                .oldLine(from.oldLine())
                .newLine(from.newLine());
    }

    public GitLabWebhookDiffPositionLineBuilder lineCode(final String lineCode) {
        this.lineCode = lineCode;
        return this;
    }

    public GitLabWebhookDiffPositionLineBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabWebhookDiffPositionLineBuilder oldLine(final Integer oldLine) {
        this.oldLine = oldLine;
        return this;
    }

    public GitLabWebhookDiffPositionLineBuilder newLine(final Integer newLine) {
        this.newLine = newLine;
        return this;
    }

    public GitLabWebhookDiffPositionLine build() {
        return new GitLabWebhookDiffPositionLine(lineCode, type, oldLine, newLine);
    }
}
