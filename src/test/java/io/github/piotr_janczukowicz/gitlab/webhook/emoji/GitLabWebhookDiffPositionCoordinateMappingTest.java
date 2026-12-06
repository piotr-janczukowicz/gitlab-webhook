package io.github.piotr_janczukowicz.gitlab.webhook.emoji;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.webhook.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitLabWebhookDiffPositionCoordinateMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitLabWebhookDiffPositionCoordinate decoded =
                decode("webhook-diff-position-coordinate-as-unknown.json", GitLabWebhookDiffPositionCoordinate.class);

        assertThat(decoded).isInstanceOf(GitLabWebhookDiffPositionCoordinateUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("webhook-diff-position-coordinate-as-unknown.json", GitLabWebhookDiffPositionCoordinate.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("webhook-diff-position-coordinate-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitLabWebhookDiffPositionCoordinateUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("webhook-diff-position-coordinate-as-unknown.json"));
    }

    private record ListOf(List<GitLabWebhookDiffPositionCoordinate> items) {}
}
