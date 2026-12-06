package io.github.piotr_janczukowicz.gitlab.webhook.project;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectEventIsCopied() {
        final GitLabWebhookProjectEvent fixture = ProjectCatalogFixtures.webhookProjectEvent();

        assertThat(GitLabWebhookProjectEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectOwnerIsCopied() {
        final GitLabWebhookProjectOwner fixture = ProjectCatalogFixtures.webhookProjectOwner();

        assertThat(GitLabWebhookProjectOwnerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
