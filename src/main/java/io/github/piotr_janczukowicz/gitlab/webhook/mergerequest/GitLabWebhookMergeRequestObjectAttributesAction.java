package io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWebhookMergeRequestObjectAttributesAction {
    OPEN("open"),
    CLOSE("close"),
    REOPEN("reopen"),
    UPDATE("update"),
    APPROVAL("approval"),
    APPROVED("approved"),
    UNAPPROVAL("unapproval"),
    UNAPPROVED("unapproved"),
    MERGE("merge"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWebhookMergeRequestObjectAttributesAction> VALUE_INDEX =
            EnumUtils.index(
                    GitLabWebhookMergeRequestObjectAttributesAction.class,
                    GitLabWebhookMergeRequestObjectAttributesAction::value);

    private final String value;

    GitLabWebhookMergeRequestObjectAttributesAction(final String value) {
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
    public static GitLabWebhookMergeRequestObjectAttributesAction of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
