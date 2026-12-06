package io.github.piotr_janczukowicz.gitlab.webhook.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWebhookNoteableType {
    COMMIT("Commit"),
    MERGE_REQUEST("MergeRequest"),
    ISSUE("Issue"),
    SNIPPET("Snippet"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWebhookNoteableType> VALUE_INDEX =
            EnumUtils.index(GitLabWebhookNoteableType.class, GitLabWebhookNoteableType::value);

    private final String value;

    GitLabWebhookNoteableType(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitLabWebhookNoteableType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
