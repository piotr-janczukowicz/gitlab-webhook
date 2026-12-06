package io.github.piotr_janczukowicz.gitlab.webhook.wikipage;

import io.github.piotr_janczukowicz.gitlab.webhook.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.webhook.common.GitLabWebhookObjectKind;

final class WikiPageCatalogFixtures {

    private WikiPageCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static GitLabWebhookWikiPageEvent webhookWikiPageEvent() {
        return GitLabWebhookWikiPageEventBuilder.builder()
                .objectKind(GitLabWebhookObjectKind.PUSH)
                .user(CommonCatalogFixtures.webhookUser())
                .project(CommonCatalogFixtures.webhookProject())
                .wiki(webhookWikiPageWiki())
                .objectAttributes(webhookWikiPageObjectAttributes())
                .build();
    }

    static GitLabWebhookWikiPageObjectAttributes webhookWikiPageObjectAttributes() {
        return GitLabWebhookWikiPageObjectAttributesBuilder.builder()
                .title("title")
                .content("content")
                .format("format")
                .message("message")
                .slug("slug")
                .url("url")
                .action(GitLabWebhookWikiPageObjectAttributesAction.CREATE)
                .diffUrl("diff_url")
                .versionId("version_id")
                .build();
    }

    static GitLabWebhookWikiPageWiki webhookWikiPageWiki() {
        return GitLabWebhookWikiPageWikiBuilder.builder()
                .webUrl("web_url")
                .gitSshUrl("git_ssh_url")
                .gitHttpUrl("git_http_url")
                .pathWithNamespace("path_with_namespace")
                .defaultBranch("default_branch")
                .build();
    }
}
