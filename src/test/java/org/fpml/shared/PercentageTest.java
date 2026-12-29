package org.fpml.shared;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PercentageTest {

    @ParameterizedTest
    @ValueSource(strings = {"0.05", "-0.25", "1"})
    void shouldKeepAValidValue(String value) {
        BigDecimal number = new BigDecimal(value);

        Percentage type = new Percentage(number);

        assertThat(type.getValue()).isSameAs(number);
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Percentage((BigDecimal) null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Percentage value must not be null");
    }

    @Test
    void shouldReplaceTheValue() {
        Percentage type = new Percentage(new BigDecimal("0.05"));
        BigDecimal other = new BigDecimal("1");

        type.setValue(other);

        assertThat(type.getValue()).isSameAs(other);
    }

    @Test
    void shouldRejectANullValueInTheSetterAndKeepThePreviousOne() {
        BigDecimal number = new BigDecimal("0.05");
        Percentage type = new Percentage(number);
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> type.setValue((BigDecimal) null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Percentage value must not be null");
        assertThat(type.getValue()).isSameAs(number);
    }
}
