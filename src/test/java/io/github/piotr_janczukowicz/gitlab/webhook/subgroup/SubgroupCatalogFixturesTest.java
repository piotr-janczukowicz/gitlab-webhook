package io.github.piotr_janczukowicz.gitlab.webhook.subgroup;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SubgroupCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSubgroupEventIsCopied() {
        final GitLabWebhookSubgroupEvent fixture = SubgroupCatalogFixtures.webhookSubgroupEvent();

        assertThat(GitLabWebhookSubgroupEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
