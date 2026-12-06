package io.github.piotr_janczukowicz.gitlab.webhook.emoji;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWebhookEmojiObjectAttributesActionTest
        extends AbstractOpenStringEnumTest<GitLabWebhookEmojiObjectAttributesAction> {

    GitLabWebhookEmojiObjectAttributesActionTest() {
        super(
                GitLabWebhookEmojiObjectAttributesAction.class,
                GitLabWebhookEmojiObjectAttributesAction::of,
                GitLabWebhookEmojiObjectAttributesAction::value,
                "unknown-value",
                GitLabWebhookEmojiObjectAttributesAction.UNRECOGNIZED);
    }
}
