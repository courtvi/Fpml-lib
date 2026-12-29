package org.fpml.enums;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PeriodEnumTest {

    @Test
    void shouldHaveTheValuesOfTheXsdInTheSameOrder() {
        assertThat(XsdEnumerations.comparable(XsdEnumerations.constants(PeriodEnum.class)))
                .containsExactlyElementsOf(XsdEnumerations.comparable(XsdEnumerations.values("PeriodEnum")));
    }
}
