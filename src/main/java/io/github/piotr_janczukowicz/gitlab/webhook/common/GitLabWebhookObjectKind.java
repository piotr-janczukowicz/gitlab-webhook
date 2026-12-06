package io.github.piotr_janczukowicz.gitlab.webhook.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWebhookObjectKind {
    PUSH("push"),
    TAG_PUSH("tag_push"),
    ISSUE("issue"),
    WORK_ITEM("work_item"),
    NOTE("note"),
    MERGE_REQUEST("merge_request"),
    WIKI_PAGE("wiki_page"),
    PIPELINE("pipeline"),
    BUILD("build"),
    DEPLOYMENT("deployment"),
    FEATURE_FLAG("feature_flag"),
    RELEASE("release"),
    MILESTONE("milestone"),
    EMOJI("emoji"),
    ACCESS_TOKEN("access_token"),
    DEPLOY_TOKEN("deploy_token"),
    VULNERABILITY("vulnerability"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWebhookObjectKind> VALUE_INDEX =
            EnumUtils.index(GitLabWebhookObjectKind.class, GitLabWebhookObjectKind::value);

    private final String value;

    GitLabWebhookObjectKind(final String value) {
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
    public static GitLabWebhookObjectKind of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
