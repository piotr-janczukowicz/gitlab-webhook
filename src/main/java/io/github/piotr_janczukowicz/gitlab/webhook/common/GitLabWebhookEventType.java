package io.github.piotr_janczukowicz.gitlab.webhook.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWebhookEventType {
    ISSUE("issue"),
    CONFIDENTIAL_ISSUE("confidential_issue"),
    WORK_ITEM("work_item"),
    CONFIDENTIAL_WORK_ITEM("confidential_work_item"),
    NOTE("note"),
    CONFIDENTIAL_NOTE("confidential_note"),
    MERGE_REQUEST("merge_request"),
    MILESTONE("milestone"),
    AWARD("award"),
    REVOKE("revoke"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWebhookEventType> VALUE_INDEX =
            EnumUtils.index(GitLabWebhookEventType.class, GitLabWebhookEventType::value);

    private final String value;

    GitLabWebhookEventType(final String value) {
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
    public static GitLabWebhookEventType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
