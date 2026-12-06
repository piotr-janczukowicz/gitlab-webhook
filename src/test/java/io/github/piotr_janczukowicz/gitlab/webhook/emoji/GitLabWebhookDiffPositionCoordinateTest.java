package io.github.piotr_janczukowicz.gitlab.webhook.emoji;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWebhookDiffPositionCoordinateTest {

    @Test
    void of_shouldGiveIntegerValue() {
        final GitLabWebhookDiffPositionCoordinate value = GitLabWebhookDiffPositionCoordinate.of(2L);

        assertThat(value).isEqualTo(new GitLabWebhookDiffPositionCoordinate.IntegerValue(2L));
    }

    @Test
    void of_shouldGiveText() {
        final GitLabWebhookDiffPositionCoordinate value = GitLabWebhookDiffPositionCoordinate.of("text");

        assertThat(value).isEqualTo(new GitLabWebhookDiffPositionCoordinate.Text("text"));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabWebhookDiffPositionCoordinate.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitLabWebhookDiffPositionCoordinateUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabWebhookDiffPositionCoordinateUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitLabWebhookDiffPositionCoordinateUnknownIsGivenOne() {
        final GitLabWebhookDiffPositionCoordinateUnknown value = new GitLabWebhookDiffPositionCoordinateUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabWebhookDiffPositionCoordinateUnknownHoldsAMap() {
        final GitLabWebhookDiffPositionCoordinateUnknown unknown =
                new GitLabWebhookDiffPositionCoordinateUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitLabWebhookDiffPositionCoordinateUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabWebhookDiffPositionCoordinateUnknownHoldsAList() {
        final GitLabWebhookDiffPositionCoordinateUnknown unknown =
                new GitLabWebhookDiffPositionCoordinateUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitLabWebhookDiffPositionCoordinateUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabWebhookDiffPositionCoordinateUnknownHoldsAFlag() {
        final GitLabWebhookDiffPositionCoordinateUnknown unknown = new GitLabWebhookDiffPositionCoordinateUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitLabWebhookDiffPositionCoordinateUnknown[type=Boolean]");
    }
}
