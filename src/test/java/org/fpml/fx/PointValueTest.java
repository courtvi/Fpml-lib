package org.fpml.fx;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PointValueTest {

    @ParameterizedTest
    @ValueSource(strings = {"1", "0.1", "0.01", "0.0001", " 0.001 "})
    void shouldAcceptTheLexicalForm(String value) {
        PointValue pointValue = new PointValue(value);

        assertThat(pointValue.getValue()).isEqualTo(new BigDecimal(value.strip()));
    }

    @ParameterizedTest
    @ValueSource(strings = {"2", "0.02", "0.0011", "10", "0", "-0.01", "1.0", ""})
    void shouldRejectAValueOutsideThePattern(String value) {
        assertThatThrownBy(() -> new PointValue(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Invalid PointValue format (1 or 0.0*1 expected): " + value);
    }

    @Test
    void shouldRejectANullString() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PointValue((String) null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("PointValue value must not be null");
    }

    @Test
    void shouldAcceptADecimal() {
        PointValue pointValue = new PointValue(new BigDecimal("0.000100"));

        assertThat(pointValue.getValue()).isEqualTo(new BigDecimal("0.0001"));
    }

    @Test
    void shouldRejectANullDecimal() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PointValue((BigDecimal) null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("PointValue value must not be null");
    }

    @Test
    void shouldRejectADecimalOutsideThePattern() {
        BigDecimal value = new BigDecimal("0.5");

        assertThatThrownBy(() -> new PointValue(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Invalid PointValue format (1 or 0.0*1 expected): 0.5");
    }

    @Test
    void shouldReplaceTheValue() {
        PointValue pointValue = new PointValue("1");

        pointValue.setValue("0.0001");
        assertThat(pointValue.getValue()).isEqualTo(new BigDecimal("0.0001"));

        pointValue.setValue(new BigDecimal("0.01"));
        assertThat(pointValue.getValue()).isEqualTo(new BigDecimal("0.01"));
    }

    @Test
    void shouldRejectAnInvalidValueInTheSetterAndKeepThePreviousOne() {
        PointValue pointValue = new PointValue("0.0001");

        assertThatThrownBy(() -> pointValue.setValue("0.5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Invalid PointValue format (1 or 0.0*1 expected): 0.5");
        assertThat(pointValue.getValue()).isEqualTo(new BigDecimal("0.0001"));
    }
}
