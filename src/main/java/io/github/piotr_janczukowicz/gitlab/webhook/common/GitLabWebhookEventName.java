package io.github.piotr_janczukowicz.gitlab.webhook.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWebhookEventName {
    PUSH("push"),
    TAG_PUSH("tag_push"),
    USER_ADD_TO_GROUP("user_add_to_group"),
    USER_UPDATE_FOR_GROUP("user_update_for_group"),
    USER_REMOVE_FROM_GROUP("user_remove_from_group"),
    USER_ACCESS_REQUEST_TO_GROUP("user_access_request_to_group"),
    USER_ACCESS_REQUEST_DENIED_FOR_GROUP("user_access_request_denied_for_group"),
    PROJECT_CREATE("project_create"),
    PROJECT_DESTROY("project_destroy"),
    SUBGROUP_CREATE("subgroup_create"),
    SUBGROUP_DESTROY("subgroup_destroy"),
    EXPIRING_ACCESS_TOKEN("expiring_access_token"),
    EXPIRING_DEPLOY_TOKEN("expiring_deploy_token"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWebhookEventName> VALUE_INDEX =
            EnumUtils.index(GitLabWebhookEventName.class, GitLabWebhookEventName::value);

    private final String value;

    GitLabWebhookEventName(final String value) {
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
    public static GitLabWebhookEventName of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
