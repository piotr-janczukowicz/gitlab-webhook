package io.github.piotr_janczukowicz.gitlab.webhook.issue;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWebhookIssueObjectAttributesActionTest
        extends AbstractOpenStringEnumTest<GitLabWebhookIssueObjectAttributesAction> {

    GitLabWebhookIssueObjectAttributesActionTest() {
        super(
                GitLabWebhookIssueObjectAttributesAction.class,
                GitLabWebhookIssueObjectAttributesAction::of,
                GitLabWebhookIssueObjectAttributesAction::value,
                "unknown-value",
                GitLabWebhookIssueObjectAttributesAction.UNRECOGNIZED);
    }
}
