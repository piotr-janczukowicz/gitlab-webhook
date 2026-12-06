package io.github.piotr_janczukowicz.gitlab.webhook;

import io.github.piotr_janczukowicz.json.JsonCodec;
import io.github.piotr_janczukowicz.testsupport.mapping.AbstractMappingTest;

public abstract class BaseMappingTest extends AbstractMappingTest {

    @Override
    protected JsonCodec codec() {
        return TestJsonCodec.INSTANCE;
    }
}
