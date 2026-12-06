package io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(
        string = GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch.Text.class,
        flag = GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch.Flag.class,
        unknown = GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknown.class)
public sealed interface GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch
        permits GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch.Flag,
                GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch.Text,
                GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknown {

    static GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch of(final boolean value) {
        return new Flag(value);
    }

    static GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch of(final String value) {
        return new Text(value);
    }

    record Flag(@JsonValue boolean value)
            implements GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Flag {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }

    record Text(@JsonValue String value)
            implements GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
