package io.github.piotr_janczukowicz.gitlab.webhook.emoji;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(
        string = GitLabWebhookDiffPositionCoordinate.Text.class,
        integer = GitLabWebhookDiffPositionCoordinate.IntegerValue.class,
        unknown = GitLabWebhookDiffPositionCoordinateUnknown.class)
public sealed interface GitLabWebhookDiffPositionCoordinate
        permits GitLabWebhookDiffPositionCoordinate.IntegerValue,
                GitLabWebhookDiffPositionCoordinate.Text,
                GitLabWebhookDiffPositionCoordinateUnknown {

    static GitLabWebhookDiffPositionCoordinate of(final long value) {
        return new IntegerValue(value);
    }

    static GitLabWebhookDiffPositionCoordinate of(final String value) {
        return new Text(value);
    }

    record IntegerValue(@JsonValue long value) implements GitLabWebhookDiffPositionCoordinate {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }

    record Text(@JsonValue String value) implements GitLabWebhookDiffPositionCoordinate {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
