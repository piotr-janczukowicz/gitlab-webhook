package io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.webhook.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch decoded = decode(
                "webhook-merge-request-object-attributes-merge-params-force-remove-source-branch-as-unknown.json",
                GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch.class);

        assertThat(decoded)
                .isInstanceOf(GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "webhook-merge-request-object-attributes-merge-params-force-remove-source-branch-as-unknown.json",
                GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":["
                        + tree(
                                "webhook-merge-request-object-attributes-merge-params-force-remove-source-branch-as-unknown.json")
                        + "]}",
                ListOf.class);

        assertThat(decoded.items())
                .singleElement()
                .isInstanceOf(GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranchUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(
                        tree(
                                "webhook-merge-request-object-attributes-merge-params-force-remove-source-branch-as-unknown.json"));
    }

    private record ListOf(List<GitLabWebhookMergeRequestObjectAttributesMergeParamsForceRemoveSourceBranch> items) {}
}
