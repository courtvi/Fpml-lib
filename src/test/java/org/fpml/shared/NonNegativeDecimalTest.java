package org.fpml.shared;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NonNegativeDecimalTest {

    @ParameterizedTest
    @ValueSource(strings = {"0", "1000000", "0.5"})
    void shouldKeepAValidValue(String value) {
        BigDecimal number = new BigDecimal(value);

        NonNegativeDecimal type = new NonNegativeDecimal(number);

        assertThat(type.getValue()).isSameAs(number);
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new NonNegativeDecimal((BigDecimal) null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonNegativeDecimal value must not be null");
    }

    @ParameterizedTest
    @ValueSource(strings = {"-0.01", "-1"})
    void shouldRejectAValueOutOfRange(String value) {
        BigDecimal number = new BigDecimal(value);

        assertThatThrownBy(() -> new NonNegativeDecimal(number))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonNegativeDecimal must be >= 0: " + value);
    }

    @Test
    void shouldReplaceTheValue() {
        NonNegativeDecimal type = new NonNegativeDecimal(new BigDecimal("0"));
        BigDecimal other = new BigDecimal("0.5");

        type.setValue(other);

        assertThat(type.getValue()).isSameAs(other);
    }

    @Test
    void shouldRejectANullValueInTheSetterAndKeepThePreviousOne() {
        BigDecimal number = new BigDecimal("0");
        NonNegativeDecimal type = new NonNegativeDecimal(number);
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> type.setValue((BigDecimal) null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonNegativeDecimal value must not be null");
        assertThat(type.getValue()).isSameAs(number);
    }

    @Test
    void shouldRejectAValueOutOfRangeInTheSetterAndKeepThePreviousOne() {
        BigDecimal number = new BigDecimal("0");
        NonNegativeDecimal type = new NonNegativeDecimal(number);
        BigDecimal invalid = new BigDecimal("-0.01");

        assertThatThrownBy(() -> type.setValue(invalid))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonNegativeDecimal must be >= 0: -0.01");
        assertThat(type.getValue()).isSameAs(number);
    }
}
