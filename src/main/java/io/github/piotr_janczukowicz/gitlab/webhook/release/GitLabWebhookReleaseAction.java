package io.github.piotr_janczukowicz.gitlab.webhook.release;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWebhookReleaseAction {
    CREATE("create"),
    UPDATE("update"),
    DELETE("delete"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWebhookReleaseAction> VALUE_INDEX =
            EnumUtils.index(GitLabWebhookReleaseAction.class, GitLabWebhookReleaseAction::value);

    private final String value;

    GitLabWebhookReleaseAction(final String value) {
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
    public static GitLabWebhookReleaseAction of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
