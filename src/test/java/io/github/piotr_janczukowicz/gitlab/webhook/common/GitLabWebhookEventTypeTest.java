package io.github.piotr_janczukowicz.gitlab.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWebhookEventTypeTest extends AbstractOpenStringEnumTest<GitLabWebhookEventType> {

    GitLabWebhookEventTypeTest() {
        super(
                GitLabWebhookEventType.class,
                GitLabWebhookEventType::of,
                GitLabWebhookEventType::value,
                "unknown-value",
                GitLabWebhookEventType.UNRECOGNIZED);
    }
}
