package io.github.piotr_janczukowicz.gitlab.webhook;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventName;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookNoteableType;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.emoji.GitLabWebhookEmojiObjectAttributesAction;
import io.github.piotr_janczukowicz.gitlab.webhook.issue.GitLabWebhookIssueObjectAttributesAction;
import io.github.piotr_janczukowicz.gitlab.webhook.job.GitLabWebhookJobEnvironmentAction;
import io.github.piotr_janczukowicz.gitlab.webhook.mergerequest.GitLabWebhookMergeRequestObjectAttributesAction;
import io.github.piotr_janczukowicz.gitlab.webhook.milestone.GitLabWebhookMilestoneAction;
import io.github.piotr_janczukowicz.gitlab.webhook.note.GitLabWebhookNoteAction;
import io.github.piotr_janczukowicz.gitlab.webhook.pipeline.GitLabWebhookPipelineBuildEnvironmentAction;
import io.github.piotr_janczukowicz.gitlab.webhook.release.GitLabWebhookReleaseAction;
import io.github.piotr_janczukowicz.gitlab.webhook.wikipage.GitLabWebhookWikiPageObjectAttributesAction;
import java.nio.charset.StandardCharsets;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class GitLabWebhookEnumDecodeTest extends BaseMappingTest {

    private static Stream<Arguments> openEnums() {
        return Stream.of(
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventName",
                        GitLabWebhookEventName.class,
                        "\"__unknown__\"",
                        GitLabWebhookEventName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookEventType",
                        GitLabWebhookEventType.class,
                        "\"__unknown__\"",
                        GitLabWebhookEventType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookNoteableType",
                        GitLabWebhookNoteableType.class,
                        "\"__unknown__\"",
                        GitLabWebhookNoteableType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind",
                        GitLabWebhookObjectKind.class,
                        "\"__unknown__\"",
                        GitLabWebhookObjectKind.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.webhook.emoji.GitLabWebhookEmojiObjectAttributesAction",
                        GitLabWebhookEmojiObjectAttributesAction.class,
                        "\"__unknown__\"",
                        GitLabWebhookEmojiObjectAttributesAction.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.webhook.issue.GitLabWebhookIssueObjectAttributesAction",
                        GitLabWebhookIssueObjectAttributesAction.class,
                        "\"__unknown__\"",
                        GitLabWebhookIssueObjectAttributesAction.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.webhook.job.GitLabWebhookJobEnvironmentAction",
                        GitLabWebhookJobEnvironmentAction.class,
                        "\"__unknown__\"",
                        GitLabWebhookJobEnvironmentAction.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.webhook.mergerequest.GitLabWebhookMergeRequestObjectAttributesAction",
                        GitLabWebhookMergeRequestObjectAttributesAction.class,
                        "\"__unknown__\"",
                        GitLabWebhookMergeRequestObjectAttributesAction.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.webhook.milestone.GitLabWebhookMilestoneAction",
                        GitLabWebhookMilestoneAction.class,
                        "\"__unknown__\"",
                        GitLabWebhookMilestoneAction.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.webhook.note.GitLabWebhookNoteAction",
                        GitLabWebhookNoteAction.class,
                        "\"__unknown__\"",
                        GitLabWebhookNoteAction.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.webhook.pipeline.GitLabWebhookPipelineBuildEnvironmentAction",
                        GitLabWebhookPipelineBuildEnvironmentAction.class,
                        "\"__unknown__\"",
                        GitLabWebhookPipelineBuildEnvironmentAction.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.webhook.release.GitLabWebhookReleaseAction",
                        GitLabWebhookReleaseAction.class,
                        "\"__unknown__\"",
                        GitLabWebhookReleaseAction.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.gitlab.webhook.wikipage.GitLabWebhookWikiPageObjectAttributesAction",
                        GitLabWebhookWikiPageObjectAttributesAction.class,
                        "\"__unknown__\"",
                        GitLabWebhookWikiPageObjectAttributesAction.UNRECOGNIZED));
    }

    @MethodSource("openEnums")
    @ParameterizedTest(name = "{0}")
    void decode_shouldReturnUnrecognized_whenTheValueIsUnknown(
            final String name, final Class<?> type, final String json, final Object unrecognized) {
        final Object decoded = codec().decode(json.getBytes(StandardCharsets.UTF_8), type);

        assertThat(decoded).isEqualTo(unrecognized);
    }
}
