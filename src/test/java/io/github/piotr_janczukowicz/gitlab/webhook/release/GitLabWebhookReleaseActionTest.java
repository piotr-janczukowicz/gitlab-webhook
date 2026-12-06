package io.github.piotr_janczukowicz.gitlab.webhook.release;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWebhookReleaseActionTest extends AbstractOpenStringEnumTest<GitLabWebhookReleaseAction> {

    GitLabWebhookReleaseActionTest() {
        super(
                GitLabWebhookReleaseAction.class,
                GitLabWebhookReleaseAction::of,
                GitLabWebhookReleaseAction::value,
                "unknown-value",
                GitLabWebhookReleaseAction.UNRECOGNIZED);
    }
}
