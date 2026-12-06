package io.github.piotr_janczukowicz.gitlab.webhook.json;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.lang.reflect.Constructor;
import java.time.Instant;
import java.time.OffsetDateTime;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import tools.jackson.databind.exc.MismatchedInputException;

@UnitTest
class GitLabWebhookJsonMappersTest {

    record Times(Instant instant, OffsetDateTime offset) {}

    @ParameterizedTest
    @ValueSource(strings = {"2024-05-01T10:15:30Z", "2024-05-01 10:15:30 UTC", "2024-05-01 12:15:30 +0200"})
    void defaults_shouldReadATime_whenItIsInAnyFormOfGitLab(final String time) {
        final String json = "{\"instant\":\"" + time + "\",\"offset\":\"" + time + "\"}";

        final Times times = GitLabWebhookJsonMappers.defaults().readValue(json, Times.class);

        assertThat(times.instant()).isEqualTo(Instant.parse("2024-05-01T10:15:30Z"));
        assertThat(times.offset().toInstant()).isEqualTo(Instant.parse("2024-05-01T10:15:30Z"));
    }

    @Test
    void defaults_shouldRefuse_whenATextIsNoTime() {
        final Throwable thrown = catchThrowable(
                () -> GitLabWebhookJsonMappers.defaults().readValue("{\"instant\":\"yesterday\"}", Times.class));

        assertThat(thrown).isInstanceOf(MismatchedInputException.class);
    }

    @Test
    void defaults_shouldReturnTheSameMapper_whenCalledTwice() {
        assertThat(GitLabWebhookJsonMappers.defaults()).isSameAs(GitLabWebhookJsonMappers.defaults());
    }

    @Test
    void constructor_shouldRefuse_whenCalledByReflection() throws ReflectiveOperationException {
        final Constructor<GitLabWebhookJsonMappers> constructor =
                GitLabWebhookJsonMappers.class.getDeclaredConstructor();
        constructor.setAccessible(true);

        final Throwable thrown = catchThrowable(constructor::newInstance);

        assertThat(thrown).hasCauseInstanceOf(UnsupportedOperationException.class);
    }
}
