package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWebhookPipelineBuildEnvironmentAction {
    START("start"),
    PREPARE("prepare"),
    STOP("stop"),
    VERIFY("verify"),
    ACCESS("access"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWebhookPipelineBuildEnvironmentAction> VALUE_INDEX =
            EnumUtils.index(
                    GitLabWebhookPipelineBuildEnvironmentAction.class,
                    GitLabWebhookPipelineBuildEnvironmentAction::value);

    private final String value;

    GitLabWebhookPipelineBuildEnvironmentAction(final String value) {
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
    public static GitLabWebhookPipelineBuildEnvironmentAction of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
