package io.github.piotr_janczukowicz.gitlab.webhook.note;

import io.github.piotr_janczukowicz.gitlab.webhook.GitLabWebhookEvent;

public sealed interface GitLabWebhookNoteEvent extends GitLabWebhookEvent
        permits GitLabWebhookNoteCommitEvent,
                GitLabWebhookNoteIssueEvent,
                GitLabWebhookNoteMergeRequestEvent,
                GitLabWebhookNoteSnippetEvent,
                GitLabWebhookNoteUnknownEvent {}
