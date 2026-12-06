package io.github.piotr_janczukowicz.gitlab.webhook.job;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWebhookJobEnvironmentActionTest extends AbstractOpenStringEnumTest<GitLabWebhookJobEnvironmentAction> {

    GitLabWebhookJobEnvironmentActionTest() {
        super(
                GitLabWebhookJobEnvironmentAction.class,
                GitLabWebhookJobEnvironmentAction::of,
                GitLabWebhookJobEnvironmentAction::value,
                "unknown-value",
                GitLabWebhookJobEnvironmentAction.UNRECOGNIZED);
    }
}
