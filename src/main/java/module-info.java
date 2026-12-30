module io.github.piotr_janczukowicz.gitlabwebhook {
    requires common.webhook;
    requires transitive tools.jackson.databind;
    requires org.slf4j;
    requires org.jspecify;
    requires static java.compiler;
    requires static jdk.httpserver; // the example endpoint is the only user

    exports io.github.piotr_janczukowicz.gitlab.webhook;

    // generated:exports begin
    exports io.github.piotr_janczukowicz.gitlab.webhook.common;
    exports io.github.piotr_janczukowicz.gitlab.webhook.deployment;
    exports io.github.piotr_janczukowicz.gitlab.webhook.emoji;
    exports io.github.piotr_janczukowicz.gitlab.webhook.featureflag;
    exports io.github.piotr_janczukowicz.gitlab.webhook.issue;
    exports io.github.piotr_janczukowicz.gitlab.webhook.job;
    exports io.github.piotr_janczukowicz.gitlab.webhook.member;
    exports io.github.piotr_janczukowicz.gitlab.webhook.mergerequest;
    exports io.github.piotr_janczukowicz.gitlab.webhook.milestone;
    exports io.github.piotr_janczukowicz.gitlab.webhook.note;
    exports io.github.piotr_janczukowicz.gitlab.webhook.pipeline;
    exports io.github.piotr_janczukowicz.gitlab.webhook.project;
    exports io.github.piotr_janczukowicz.gitlab.webhook.push;
    exports io.github.piotr_janczukowicz.gitlab.webhook.release;
    exports io.github.piotr_janczukowicz.gitlab.webhook.resourceaccesstoken;
    exports io.github.piotr_janczukowicz.gitlab.webhook.resourcedeploytoken;
    exports io.github.piotr_janczukowicz.gitlab.webhook.subgroup;
    exports io.github.piotr_janczukowicz.gitlab.webhook.tagpush;
    exports io.github.piotr_janczukowicz.gitlab.webhook.vulnerability;
    exports io.github.piotr_janczukowicz.gitlab.webhook.wikipage;

    opens io.github.piotr_janczukowicz.gitlab.webhook.common to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.gitlab.webhook.deployment to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.gitlab.webhook.emoji to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.gitlab.webhook.featureflag to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.gitlab.webhook.issue to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.gitlab.webhook.job to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.gitlab.webhook.member to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.gitlab.webhook.mergerequest to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.gitlab.webhook.milestone to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.gitlab.webhook.note to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.gitlab.webhook.pipeline to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.gitlab.webhook.project to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.gitlab.webhook.push to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.gitlab.webhook.release to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.gitlab.webhook.resourceaccesstoken to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.gitlab.webhook.resourcedeploytoken to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.gitlab.webhook.subgroup to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.gitlab.webhook.tagpush to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.gitlab.webhook.vulnerability to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.gitlab.webhook.wikipage to
            tools.jackson.databind,
            common.util;
// generated:exports end
}
