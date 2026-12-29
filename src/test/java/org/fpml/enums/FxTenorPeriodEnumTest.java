package org.fpml.enums;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class FxTenorPeriodEnumTest {

    @Test
    void shouldHaveTheValuesOfTheXsdInTheSameOrder() {
        assertThat(XsdEnumerations.comparable(XsdEnumerations.constants(FxTenorPeriodEnum.class)))
                .containsExactlyElementsOf(XsdEnumerations.comparable(XsdEnumerations.values("FxTenorPeriodEnum")));
    }
}
