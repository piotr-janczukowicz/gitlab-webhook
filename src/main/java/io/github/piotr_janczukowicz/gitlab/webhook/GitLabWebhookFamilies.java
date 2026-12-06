package io.github.piotr_janczukowicz.gitlab.webhook;

import io.github.piotr_janczukowicz.gitlab.webhook.deployment.GitLabWebhookDeploymentEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.emoji.GitLabWebhookEmojiEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.featureflag.GitLabWebhookFeatureFlagEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.issue.GitLabWebhookIssueEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.job.GitLabWebhookJobEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.member.GitLabWebhookMemberEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.mergerequest.GitLabWebhookMergeRequestEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.milestone.GitLabWebhookMilestoneEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.note.GitLabWebhookNoteCommitEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.note.GitLabWebhookNoteIssueEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.note.GitLabWebhookNoteMergeRequestEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.note.GitLabWebhookNoteSnippetEvent;
import io.github.piotr_janczukowicz.gitlab.webhook.note.GitLabWebhookNoteUnknownEvent;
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
import io.github.piotr_janczukowicz.webhook.internal.WebhookFamily;
import java.util.Map;
import tools.jackson.core.JsonPointer;

/** The families of webhook events by the value of the {@code X-Gitlab-Event} header; generated. */
final class GitLabWebhookFamilies {

    private static final JsonPointer OBJECT_ATTRIBUTES_NOTEABLE_TYPE =
            JsonPointer.compile("/object_attributes/noteable_type");

    static final Map<String, WebhookFamily<GitLabWebhookEvent>> BY_EVENT = Map.ofEntries(
            Map.entry("Deployment Hook", WebhookFamily.<GitLabWebhookEvent>single(GitLabWebhookDeploymentEvent.class)),
            Map.entry("Emoji Hook", WebhookFamily.<GitLabWebhookEvent>single(GitLabWebhookEmojiEvent.class)),
            Map.entry(
                    "Feature Flag Hook", WebhookFamily.<GitLabWebhookEvent>single(GitLabWebhookFeatureFlagEvent.class)),
            Map.entry("Issue Hook", WebhookFamily.<GitLabWebhookEvent>single(GitLabWebhookIssueEvent.class)),
            Map.entry(
                    "Confidential Issue Hook", WebhookFamily.<GitLabWebhookEvent>single(GitLabWebhookIssueEvent.class)),
            Map.entry("Job Hook", WebhookFamily.<GitLabWebhookEvent>single(GitLabWebhookJobEvent.class)),
            Map.entry("Member Hook", WebhookFamily.<GitLabWebhookEvent>single(GitLabWebhookMemberEvent.class)),
            Map.entry(
                    "Merge Request Hook",
                    WebhookFamily.<GitLabWebhookEvent>single(GitLabWebhookMergeRequestEvent.class)),
            Map.entry("Milestone Hook", WebhookFamily.<GitLabWebhookEvent>single(GitLabWebhookMilestoneEvent.class)),
            Map.entry(
                    "Note Hook",
                    WebhookFamily.<GitLabWebhookEvent>selected(
                            OBJECT_ATTRIBUTES_NOTEABLE_TYPE,
                            Map.ofEntries(
                                    Map.entry("Commit", GitLabWebhookNoteCommitEvent.class),
                                    Map.entry("Issue", GitLabWebhookNoteIssueEvent.class),
                                    Map.entry("MergeRequest", GitLabWebhookNoteMergeRequestEvent.class),
                                    Map.entry("Snippet", GitLabWebhookNoteSnippetEvent.class)),
                            GitLabWebhookNoteUnknownEvent::new)),
            Map.entry(
                    "Confidential Note Hook",
                    WebhookFamily.<GitLabWebhookEvent>selected(
                            OBJECT_ATTRIBUTES_NOTEABLE_TYPE,
                            Map.ofEntries(
                                    Map.entry("Commit", GitLabWebhookNoteCommitEvent.class),
                                    Map.entry("Issue", GitLabWebhookNoteIssueEvent.class),
                                    Map.entry("MergeRequest", GitLabWebhookNoteMergeRequestEvent.class),
                                    Map.entry("Snippet", GitLabWebhookNoteSnippetEvent.class)),
                            GitLabWebhookNoteUnknownEvent::new)),
            Map.entry("Pipeline Hook", WebhookFamily.<GitLabWebhookEvent>single(GitLabWebhookPipelineEvent.class)),
            Map.entry("Project Hook", WebhookFamily.<GitLabWebhookEvent>single(GitLabWebhookProjectEvent.class)),
            Map.entry("Push Hook", WebhookFamily.<GitLabWebhookEvent>single(GitLabWebhookPushEvent.class)),
            Map.entry("Release Hook", WebhookFamily.<GitLabWebhookEvent>single(GitLabWebhookReleaseEvent.class)),
            Map.entry(
                    "Resource Access Token Hook",
                    WebhookFamily.<GitLabWebhookEvent>single(GitLabWebhookResourceAccessTokenEvent.class)),
            Map.entry(
                    "Resource Deploy Token Hook",
                    WebhookFamily.<GitLabWebhookEvent>single(GitLabWebhookResourceDeployTokenEvent.class)),
            Map.entry("Subgroup Hook", WebhookFamily.<GitLabWebhookEvent>single(GitLabWebhookSubgroupEvent.class)),
            Map.entry("Tag Push Hook", WebhookFamily.<GitLabWebhookEvent>single(GitLabWebhookTagPushEvent.class)),
            Map.entry(
                    "Vulnerability Hook",
                    WebhookFamily.<GitLabWebhookEvent>single(GitLabWebhookVulnerabilityEvent.class)),
            Map.entry("Wiki Page Hook", WebhookFamily.<GitLabWebhookEvent>single(GitLabWebhookWikiPageEvent.class)));

    private GitLabWebhookFamilies() {}
}
