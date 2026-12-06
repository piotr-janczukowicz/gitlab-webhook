package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.webhook.GitLabWebhookEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookCommit;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWebhookPipelineEvent(
        @Nullable GitLabWebhookObjectKind objectKind,
        @Nullable GitLabWebhookPipelineObjectAttributes objectAttributes,
        @Nullable GitLabWebhookPipelineMergeRequest mergeRequest,
        @Nullable GitLabWebhookUser user,
        @Nullable GitLabWebhookProject project,
        @Nullable GitLabWebhookCommit commit,
        @Nullable List<GitLabWebhookPipelineBuild> builds,
        @Nullable List<GitLabWebhookPipelineBridge> bridges,
        @Nullable GitLabWebhookPipelineSourcePipeline sourcePipeline)
        implements GitLabWebhookEvent {}
