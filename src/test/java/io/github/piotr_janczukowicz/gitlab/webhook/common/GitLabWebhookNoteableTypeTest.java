package io.github.piotr_janczukowicz.gitlab.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWebhookNoteableTypeTest extends AbstractOpenStringEnumTest<GitLabWebhookNoteableType> {

    GitLabWebhookNoteableTypeTest() {
        super(
                GitLabWebhookNoteableType.class,
                GitLabWebhookNoteableType::of,
                GitLabWebhookNoteableType::value,
                "unknown-value",
                GitLabWebhookNoteableType.UNRECOGNIZED);
    }
}
