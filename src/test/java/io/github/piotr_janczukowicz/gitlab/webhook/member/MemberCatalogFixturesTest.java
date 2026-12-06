package io.github.piotr_janczukowicz.gitlab.webhook.member;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MemberCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookMemberEventIsCopied() {
        final GitLabWebhookMemberEvent fixture = MemberCatalogFixtures.webhookMemberEvent();

        assertThat(GitLabWebhookMemberEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
