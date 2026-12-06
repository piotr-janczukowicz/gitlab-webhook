package io.github.piotr_janczukowicz.gitlab.webhook.pipeline;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookCommit;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookProject;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookUser;
import java.util.List;

@Generated
public final class GitLabWebhookPipelineEventBuilder {

    private GitLabWebhookObjectKind objectKind;
    private GitLabWebhookPipelineObjectAttributes objectAttributes;
    private GitLabWebhookPipelineMergeRequest mergeRequest;
    private GitLabWebhookUser user;
    private GitLabWebhookProject project;
    private GitLabWebhookCommit commit;
    private List<GitLabWebhookPipelineBuild> builds;
    private List<GitLabWebhookPipelineBridge> bridges;
    private GitLabWebhookPipelineSourcePipeline sourcePipeline;

    private GitLabWebhookPipelineEventBuilder() {}

    public static GitLabWebhookPipelineEventBuilder builder() {
        return new GitLabWebhookPipelineEventBuilder();
    }

    public static GitLabWebhookPipelineEventBuilder builder(final GitLabWebhookPipelineEvent from) {
        return new GitLabWebhookPipelineEventBuilder()
                .objectKind(from.objectKind())
                .objectAttributes(from.objectAttributes())
                .mergeRequest(from.mergeRequest())
                .user(from.user())
                .project(from.project())
                .commit(from.commit())
                .builds(from.builds())
                .bridges(from.bridges())
                .sourcePipeline(from.sourcePipeline());
    }

    public GitLabWebhookPipelineEventBuilder objectKind(final GitLabWebhookObjectKind objectKind) {
        this.objectKind = objectKind;
        return this;
    }

    public GitLabWebhookPipelineEventBuilder objectAttributes(final GitLabWebhookPipelineObjectAttributes objectAttributes) {
        this.objectAttributes = objectAttributes;
        return this;
    }

    public GitLabWebhookPipelineEventBuilder mergeRequest(final GitLabWebhookPipelineMergeRequest mergeRequest) {
        this.mergeRequest = mergeRequest;
        return this;
    }

    public GitLabWebhookPipelineEventBuilder user(final GitLabWebhookUser user) {
        this.user = user;
        return this;
    }

    public GitLabWebhookPipelineEventBuilder project(final GitLabWebhookProject project) {
        this.project = project;
        return this;
    }

    public GitLabWebhookPipelineEventBuilder commit(final GitLabWebhookCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitLabWebhookPipelineEventBuilder builds(final List<GitLabWebhookPipelineBuild> builds) {
        this.builds = builds;
        return this;
    }

    public GitLabWebhookPipelineEventBuilder bridges(final List<GitLabWebhookPipelineBridge> bridges) {
        this.bridges = bridges;
        return this;
    }

    public GitLabWebhookPipelineEventBuilder sourcePipeline(final GitLabWebhookPipelineSourcePipeline sourcePipeline) {
        this.sourcePipeline = sourcePipeline;
        return this;
    }

    public GitLabWebhookPipelineEvent build() {
        return new GitLabWebhookPipelineEvent(objectKind, objectAttributes, mergeRequest, user, project, commit, builds, bridges, sourcePipeline);
    }
}
