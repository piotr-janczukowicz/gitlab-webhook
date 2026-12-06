package io.github.piotr_janczukowicz.gitlab.webhook.note;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWebhookNoteActionTest extends AbstractOpenStringEnumTest<GitLabWebhookNoteAction> {

    GitLabWebhookNoteActionTest() {
        super(
                GitLabWebhookNoteAction.class,
                GitLabWebhookNoteAction::of,
                GitLabWebhookNoteAction::value,
                "unknown-value",
                GitLabWebhookNoteAction.UNRECOGNIZED);
    }
}
