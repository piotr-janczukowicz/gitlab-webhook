package io.github.piotr_janczukowicz.gitlab.webhook.note;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookNoteCommitObjectAttributesStDiffBuilder {

    private String diff;
    private String newPath;
    private String oldPath;
    private String aMode;
    private String bMode;
    private Boolean newFile;
    private Boolean renamedFile;
    private Boolean deletedFile;

    private GitLabWebhookNoteCommitObjectAttributesStDiffBuilder() {}

    public static GitLabWebhookNoteCommitObjectAttributesStDiffBuilder builder() {
        return new GitLabWebhookNoteCommitObjectAttributesStDiffBuilder();
    }

    public static GitLabWebhookNoteCommitObjectAttributesStDiffBuilder builder(final GitLabWebhookNoteCommitObjectAttributesStDiff from) {
        return new GitLabWebhookNoteCommitObjectAttributesStDiffBuilder()
                .diff(from.diff())
                .newPath(from.newPath())
                .oldPath(from.oldPath())
                .aMode(from.aMode())
                .bMode(from.bMode())
                .newFile(from.newFile())
                .renamedFile(from.renamedFile())
                .deletedFile(from.deletedFile());
    }

    public GitLabWebhookNoteCommitObjectAttributesStDiffBuilder diff(final String diff) {
        this.diff = diff;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesStDiffBuilder newPath(final String newPath) {
        this.newPath = newPath;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesStDiffBuilder oldPath(final String oldPath) {
        this.oldPath = oldPath;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesStDiffBuilder aMode(final String aMode) {
        this.aMode = aMode;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesStDiffBuilder bMode(final String bMode) {
        this.bMode = bMode;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesStDiffBuilder newFile(final Boolean newFile) {
        this.newFile = newFile;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesStDiffBuilder renamedFile(final Boolean renamedFile) {
        this.renamedFile = renamedFile;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesStDiffBuilder deletedFile(final Boolean deletedFile) {
        this.deletedFile = deletedFile;
        return this;
    }

    public GitLabWebhookNoteCommitObjectAttributesStDiff build() {
        return new GitLabWebhookNoteCommitObjectAttributesStDiff(diff, newPath, oldPath, aMode, bMode, newFile, renamedFile, deletedFile);
    }
}
