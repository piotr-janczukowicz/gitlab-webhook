package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWebhookPipelineBuildEnvironmentActionTest
        extends AbstractOpenStringEnumTest<GitLabWebhookPipelineBuildEnvironmentAction> {

    GitLabWebhookPipelineBuildEnvironmentActionTest() {
        super(
                GitLabWebhookPipelineBuildEnvironmentAction.class,
                GitLabWebhookPipelineBuildEnvironmentAction::of,
                GitLabWebhookPipelineBuildEnvironmentAction::value,
                "unknown-value",
                GitLabWebhookPipelineBuildEnvironmentAction.UNRECOGNIZED);
    }
}
