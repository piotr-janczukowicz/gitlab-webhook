package io.github.piotr_janczukowicz.gitlab.webhook;

import io.github.piotr_janczukowicz.gitlab.webhook.json.GitLabWebhookJsonMappers;
import io.github.piotr_janczukowicz.json.JsonCodec;
import io.github.piotr_janczukowicz.json.JsonType;

final class TestJsonCodec implements JsonCodec {

    static final JsonCodec INSTANCE = new TestJsonCodec();

    private TestJsonCodec() {}

    @Override
    public <T> T decode(final byte[] json, final Class<T> type) {
        return GitLabWebhookJsonMappers.defaults().readValue(json, type);
    }

    @Override
    public <T> T decode(final byte[] json, final JsonType<T> type) {
        return GitLabWebhookJsonMappers.defaults()
                .readValue(json, GitLabWebhookJsonMappers.defaults().constructType(type.javaType()));
    }

    @Override
    public byte[] encode(final Object value) {
        return GitLabWebhookJsonMappers.defaults().writeValueAsBytes(value);
    }
}
