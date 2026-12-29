package org.fpml.enums;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class QuoteBasisEnumTest {

    @Test
    void shouldHaveTheValuesOfTheXsdInTheSameOrder() {
        assertThat(XsdEnumerations.comparable(XsdEnumerations.constants(QuoteBasisEnum.class)))
                .containsExactlyElementsOf(XsdEnumerations.comparable(XsdEnumerations.values("QuoteBasisEnum")));
    }
}
