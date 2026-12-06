package io.github.piotr_janczukowicz.gitlab.webhook.note;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookNoteCommitObjectAttributesStDiff(
        @Nullable String diff,
        @Nullable String newPath,
        @Nullable String oldPath,
        @Nullable String aMode,
        @Nullable String bMode,
        @Nullable Boolean newFile,
        @Nullable Boolean renamedFile,
        @Nullable Boolean deletedFile) {}
