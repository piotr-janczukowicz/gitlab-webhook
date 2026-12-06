package io.github.piotr_janczukowicz.gitlab.webhook.emoji;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookDiffPositionBuilder {

    private String baseSha;
    private String startSha;
    private String headSha;
    private String oldPath;
    private String newPath;
    private String positionType;
    private Integer oldLine;
    private Integer newLine;
    private GitLabWebhookDiffPositionLineRange lineRange;
    private GitLabWebhookDiffPositionCoordinate width;
    private GitLabWebhookDiffPositionCoordinate height;
    private GitLabWebhookDiffPositionCoordinate x;
    private GitLabWebhookDiffPositionCoordinate y;

    private GitLabWebhookDiffPositionBuilder() {}

    public static GitLabWebhookDiffPositionBuilder builder() {
        return new GitLabWebhookDiffPositionBuilder();
    }

    public static GitLabWebhookDiffPositionBuilder builder(final GitLabWebhookDiffPosition from) {
        return new GitLabWebhookDiffPositionBuilder()
                .baseSha(from.baseSha())
                .startSha(from.startSha())
                .headSha(from.headSha())
                .oldPath(from.oldPath())
                .newPath(from.newPath())
                .positionType(from.positionType())
                .oldLine(from.oldLine())
                .newLine(from.newLine())
                .lineRange(from.lineRange())
                .width(from.width())
                .height(from.height())
                .x(from.x())
                .y(from.y());
    }

    public GitLabWebhookDiffPositionBuilder baseSha(final String baseSha) {
        this.baseSha = baseSha;
        return this;
    }

    public GitLabWebhookDiffPositionBuilder startSha(final String startSha) {
        this.startSha = startSha;
        return this;
    }

    public GitLabWebhookDiffPositionBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitLabWebhookDiffPositionBuilder oldPath(final String oldPath) {
        this.oldPath = oldPath;
        return this;
    }

    public GitLabWebhookDiffPositionBuilder newPath(final String newPath) {
        this.newPath = newPath;
        return this;
    }

    public GitLabWebhookDiffPositionBuilder positionType(final String positionType) {
        this.positionType = positionType;
        return this;
    }

    public GitLabWebhookDiffPositionBuilder oldLine(final Integer oldLine) {
        this.oldLine = oldLine;
        return this;
    }

    public GitLabWebhookDiffPositionBuilder newLine(final Integer newLine) {
        this.newLine = newLine;
        return this;
    }

    public GitLabWebhookDiffPositionBuilder lineRange(final GitLabWebhookDiffPositionLineRange lineRange) {
        this.lineRange = lineRange;
        return this;
    }

    public GitLabWebhookDiffPositionBuilder width(final GitLabWebhookDiffPositionCoordinate width) {
        this.width = width;
        return this;
    }

    public GitLabWebhookDiffPositionBuilder height(final GitLabWebhookDiffPositionCoordinate height) {
        this.height = height;
        return this;
    }

    public GitLabWebhookDiffPositionBuilder x(final GitLabWebhookDiffPositionCoordinate x) {
        this.x = x;
        return this;
    }

    public GitLabWebhookDiffPositionBuilder y(final GitLabWebhookDiffPositionCoordinate y) {
        this.y = y;
        return this;
    }

    public GitLabWebhookDiffPosition build() {
        return new GitLabWebhookDiffPosition(baseSha, startSha, headSha, oldPath, newPath, positionType, oldLine, newLine, lineRange, width, height, x, y);
    }
}
