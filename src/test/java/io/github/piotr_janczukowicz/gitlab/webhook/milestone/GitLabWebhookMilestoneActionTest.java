package io.github.piotr_janczukowicz.gitlab.webhook.milestone;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWebhookMilestoneActionTest extends AbstractOpenStringEnumTest<GitLabWebhookMilestoneAction> {

    GitLabWebhookMilestoneActionTest() {
        super(
                GitLabWebhookMilestoneAction.class,
                GitLabWebhookMilestoneAction::of,
                GitLabWebhookMilestoneAction::value,
                "unknown-value",
                GitLabWebhookMilestoneAction.UNRECOGNIZED);
    }
}
