package org.fpml.xsd;

import java.math.BigInteger;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PositiveIntegerTest {

    @ParameterizedTest
    @ValueSource(strings = {"1", "7", "100000000000000000000"})
    void shouldKeepAValidValue(String value) {
        BigInteger number = new BigInteger(value);

        PositiveInteger type = new PositiveInteger(number);

        assertThat(type.getValue()).isSameAs(number);
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PositiveInteger((BigInteger) null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("PositiveInteger value must not be null");
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1"})
    void shouldRejectAValueOutOfRange(String value) {
        BigInteger number = new BigInteger(value);

        assertThatThrownBy(() -> new PositiveInteger(number))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("PositiveInteger must be > 0: " + value);
    }

    @Test
    void shouldReplaceTheValue() {
        PositiveInteger type = new PositiveInteger(new BigInteger("1"));
        BigInteger other = new BigInteger("100000000000000000000");

        type.setValue(other);

        assertThat(type.getValue()).isSameAs(other);
    }

    @Test
    void shouldRejectANullValueInTheSetterAndKeepThePreviousOne() {
        BigInteger number = new BigInteger("1");
        PositiveInteger type = new PositiveInteger(number);
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> type.setValue((BigInteger) null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("PositiveInteger value must not be null");
        assertThat(type.getValue()).isSameAs(number);
    }

    @Test
    void shouldRejectAValueOutOfRangeInTheSetterAndKeepThePreviousOne() {
        BigInteger number = new BigInteger("1");
        PositiveInteger type = new PositiveInteger(number);
        BigInteger invalid = new BigInteger("0");

        assertThatThrownBy(() -> type.setValue(invalid))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("PositiveInteger must be > 0: 0");
        assertThat(type.getValue()).isSameAs(number);
    }

    @Test
    void shouldAcceptALong() {
        PositiveInteger type = new PositiveInteger(1L);

        assertThat(type.getValue()).isEqualTo(BigInteger.valueOf(1L));
    }

    @Test
    void shouldReplaceTheValueWithALong() {
        PositiveInteger type = new PositiveInteger(1L);

        type.setValue(7L);

        assertThat(type.getValue()).isEqualTo(BigInteger.valueOf(7L));
    }
}
