package io.github.piotr_janczukowicz.gitlab.webhook.wikipage;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWebhookWikiPageObjectAttributesActionTest
        extends AbstractOpenStringEnumTest<GitLabWebhookWikiPageObjectAttributesAction> {

    GitLabWebhookWikiPageObjectAttributesActionTest() {
        super(
                GitLabWebhookWikiPageObjectAttributesAction.class,
                GitLabWebhookWikiPageObjectAttributesAction::of,
                GitLabWebhookWikiPageObjectAttributesAction::value,
                "unknown-value",
                GitLabWebhookWikiPageObjectAttributesAction.UNRECOGNIZED);
    }
}
