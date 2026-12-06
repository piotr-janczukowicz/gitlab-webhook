package io.github.piotr_janczukowicz.gitlab.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWebhookObjectKindTest extends AbstractOpenStringEnumTest<GitLabWebhookObjectKind> {

    GitLabWebhookObjectKindTest() {
        super(
                GitLabWebhookObjectKind.class,
                GitLabWebhookObjectKind::of,
                GitLabWebhookObjectKind::value,
                "unknown-value",
                GitLabWebhookObjectKind.UNRECOGNIZED);
    }
}
