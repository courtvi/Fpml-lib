package org.fpml.shared;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PositiveDecimalTest {

    @ParameterizedTest
    @ValueSource(strings = {"1.085", "0.0001", "1000000"})
    void shouldKeepAValidValue(String value) {
        BigDecimal number = new BigDecimal(value);

        PositiveDecimal type = new PositiveDecimal(number);

        assertThat(type.getValue()).isSameAs(number);
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PositiveDecimal((BigDecimal) null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("PositiveDecimal value must not be null");
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1.5"})
    void shouldRejectAValueOutOfRange(String value) {
        BigDecimal number = new BigDecimal(value);

        assertThatThrownBy(() -> new PositiveDecimal(number))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("PositiveDecimal must be > 0: " + value);
    }

    @Test
    void shouldReplaceTheValue() {
        PositiveDecimal type = new PositiveDecimal(new BigDecimal("1.085"));
        BigDecimal other = new BigDecimal("1000000");

        type.setValue(other);

        assertThat(type.getValue()).isSameAs(other);
    }

    @Test
    void shouldRejectANullValueInTheSetterAndKeepThePreviousOne() {
        BigDecimal number = new BigDecimal("1.085");
        PositiveDecimal type = new PositiveDecimal(number);
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> type.setValue((BigDecimal) null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("PositiveDecimal value must not be null");
        assertThat(type.getValue()).isSameAs(number);
    }

    @Test
    void shouldRejectAValueOutOfRangeInTheSetterAndKeepThePreviousOne() {
        BigDecimal number = new BigDecimal("1.085");
        PositiveDecimal type = new PositiveDecimal(number);
        BigDecimal invalid = new BigDecimal("0");

        assertThatThrownBy(() -> type.setValue(invalid))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("PositiveDecimal must be > 0: 0");
        assertThat(type.getValue()).isSameAs(number);
    }
}
