package io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchTest {

    @Test
    void of_shouldGiveFlag() {
        final GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch value =
                GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch.of(true);

        assertThat(value)
                .isEqualTo(new GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch.Flag(true));
    }

    @Test
    void of_shouldGiveText() {
        final GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch value =
                GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch.of("text");

        assertThat(value)
                .isEqualTo(
                        new GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch.Text("text"));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(
                () -> new GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void
            constructor_shouldRefuseNull_whenGitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(
                () -> new GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void
            constructor_shouldKeepTheValue_whenGitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknownIsGivenOne() {
        final GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknown value =
                new GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void
            toString_shouldNameNoValue_whenGitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknownHoldsAMap() {
        final GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknown unknown =
                new GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknown(
                        Map.of("key", "secret-value"));

        assertThat(unknown.toString())
                .isEqualTo(
                        "GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknown[keys=[key]]");
    }

    @Test
    void
            toString_shouldNameNoValue_whenGitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknownHoldsAList() {
        final GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknown unknown =
                new GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknown(
                        List.of("secret-value"));

        assertThat(unknown.toString())
                .isEqualTo(
                        "GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknown[type=List]");
    }

    @Test
    void
            toString_shouldNameNoValue_whenGitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknownHoldsAFlag() {
        final GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknown unknown =
                new GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknown(true);

        assertThat(unknown.toString())
                .isEqualTo(
                        "GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknown[type=Boolean]");
    }
}
