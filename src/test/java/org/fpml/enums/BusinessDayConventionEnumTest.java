package org.fpml.enums;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BusinessDayConventionEnumTest {

    @Test
    void shouldHaveTheValuesOfTheXsdInTheSameOrder() {
        assertThat(XsdEnumerations.comparable(XsdEnumerations.constants(BusinessDayConventionEnum.class)))
                .containsExactlyElementsOf(XsdEnumerations.comparable(XsdEnumerations.values("BusinessDayConventionEnum")));
    }
}
