package org.fpml.enums;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class StandardSettlementStyleEnumTest {

    @Test
    void shouldHaveTheValuesOfTheXsdInTheSameOrder() {
        assertThat(XsdEnumerations.comparable(XsdEnumerations.constants(StandardSettlementStyleEnum.class)))
                .containsExactlyElementsOf(XsdEnumerations.comparable(XsdEnumerations.values("StandardSettlementStyleEnum")));
    }
}
