package io.github.piotr_janczukowicz.gitlab.webhook;

import io.github.piotr_janczukowicz.gitlab.webhook.deployment.GitLabWebhookDeploymentEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.emoji.GitLabWebhookEmojiEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.featureflag.GitLabWebhookFeatureFlagEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.issue.GitLabWebhookIssueEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.job.GitLabWebhookJobEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.member.GitLabWebhookMemberEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.mergerequest.GitLabWebhookMergeRequestEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.milestone.GitLabWebhookMilestoneEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.note.GitLabWebhookNoteEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.pipeline.GitLabWebhookPipelineEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.project.GitLabWebhookProjectEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.push.GitLabWebhookPushEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.release.GitLabWebhookReleaseEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.resourceaccesstoken.GitLabWebhookResourceAccessTokenEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.resourcedeploytoken.GitLabWebhookResourceDeployTokenEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.subgroup.GitLabWebhookSubgroupEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.tagpush.GitLabWebhookTagPushEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.vulnerability.GitLabWebhookVulnerabilityEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.wikipage.GitLabWebhookWikiPageEvent;

public sealed interface GitLabWebhookEvent
        permits GitLabWebhookDeploymentEvent,
                GitLabWebhookEmojiEvent,
                GitLabWebhookFeatureFlagEvent,
                GitLabWebhookIssueEvent,
                GitLabWebhookJobEvent,
                GitLabWebhookMemberEvent,
                GitLabWebhookMergeRequestEvent,
                GitLabWebhookMilestoneEvent,
                GitLabWebhookNoteEvent,
                GitLabWebhookPipelineEvent,
                GitLabWebhookProjectEvent,
                GitLabWebhookPushEvent,
                GitLabWebhookReleaseEvent,
                GitLabWebhookResourceAccessTokenEvent,
                GitLabWebhookResourceDeployTokenEvent,
                GitLabWebhookSubgroupEvent,
                GitLabWebhookTagPushEvent,
                GitLabWebhookVulnerabilityEvent,
                GitLabWebhookWikiPageEvent,
                GitLabWebhookUnknownEvent {}
