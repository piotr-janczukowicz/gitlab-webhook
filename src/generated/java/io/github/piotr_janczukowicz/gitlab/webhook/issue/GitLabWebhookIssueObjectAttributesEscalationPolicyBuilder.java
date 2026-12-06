package io.github.piotr_janczukowicz.gitlab.webhook.issue;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWebhookIssueObjectAttributesEscalationPolicyBuilder {

    private Long id;
    private String name;

    private GitLabWebhookIssueObjectAttributesEscalationPolicyBuilder() {}

    public static GitLabWebhookIssueObjectAttributesEscalationPolicyBuilder builder() {
        return new GitLabWebhookIssueObjectAttributesEscalationPolicyBuilder();
    }

    public static GitLabWebhookIssueObjectAttributesEscalationPolicyBuilder builder(final GitLabWebhookIssueObjectAttributesEscalationPolicy from) {
        return new GitLabWebhookIssueObjectAttributesEscalationPolicyBuilder()
                .id(from.id())
                .name(from.name());
    }

    public GitLabWebhookIssueObjectAttributesEscalationPolicyBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesEscalationPolicyBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWebhookIssueObjectAttributesEscalationPolicy build() {
        return new GitLabWebhookIssueObjectAttributesEscalationPolicy(id, name);
    }
}
