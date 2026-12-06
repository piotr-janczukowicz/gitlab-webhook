package io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWebhookMergeRequestObjectAttributesActionTest
        extends AbstractOpenStringEnumTest<GitLabWebhookMergeRequestObjectAttributesAction> {

    GitLabWebhookMergeRequestObjectAttributesActionTest() {
        super(
                GitLabWebhookMergeRequestObjectAttributesAction.class,
                GitLabWebhookMergeRequestObjectAttributesAction::of,
                GitLabWebhookMergeRequestObjectAttributesAction::value,
                "unknown-value",
                GitLabWebhookMergeRequestObjectAttributesAction.UNRECOGNIZED);
    }
}
