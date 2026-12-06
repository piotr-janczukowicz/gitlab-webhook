package io.github.piotr_janczukowicz.gitlab.webhook.wikipage;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWebhookWikiPageObjectAttributesAction {
    CREATE("create"),
    UPDATE("update"),
    DELETE("delete"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWebhookWikiPageObjectAttributesAction> VALUE_INDEX =
            EnumUtils.index(
                    GitLabWebhookWikiPageObjectAttributesAction.class,
                    GitLabWebhookWikiPageObjectAttributesAction::value);

    private final String value;

    GitLabWebhookWikiPageObjectAttributesAction(final String value) {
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
    public static GitLabWebhookWikiPageObjectAttributesAction of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
