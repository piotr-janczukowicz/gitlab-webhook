package io.github.piotr_janczukowicz.gitlab.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWebhookEventNameTest extends AbstractOpenStringEnumTest<GitLabWebhookEventName> {

    GitLabWebhookEventNameTest() {
        super(
                GitLabWebhookEventName.class,
                GitLabWebhookEventName::of,
                GitLabWebhookEventName::value,
                "unknown-value",
                GitLabWebhookEventName.UNRECOGNIZED);
    }
}
