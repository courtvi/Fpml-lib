package org.fpml.xsd;

import java.math.BigInteger;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NonNegativeIntegerTest {

    @ParameterizedTest
    @ValueSource(strings = {"0", "1", "100000000000000000000"})
    void shouldKeepAValidValue(String value) {
        BigInteger number = new BigInteger(value);

        NonNegativeInteger type = new NonNegativeInteger(number);

        assertThat(type.getValue()).isSameAs(number);
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new NonNegativeInteger((BigInteger) null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonNegativeInteger value must not be null");
    }

    @ParameterizedTest
    @ValueSource(strings = {"-1", "-12678967543233"})
    void shouldRejectAValueOutOfRange(String value) {
        BigInteger number = new BigInteger(value);

        assertThatThrownBy(() -> new NonNegativeInteger(number))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonNegativeInteger must be >= 0: " + value);
    }

    @Test
    void shouldReplaceTheValue() {
        NonNegativeInteger type = new NonNegativeInteger(new BigInteger("0"));
        BigInteger other = new BigInteger("100000000000000000000");

        type.setValue(other);

        assertThat(type.getValue()).isSameAs(other);
    }

    @Test
    void shouldRejectANullValueInTheSetterAndKeepThePreviousOne() {
        BigInteger number = new BigInteger("0");
        NonNegativeInteger type = new NonNegativeInteger(number);
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> type.setValue((BigInteger) null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonNegativeInteger value must not be null");
        assertThat(type.getValue()).isSameAs(number);
    }

    @Test
    void shouldRejectAValueOutOfRangeInTheSetterAndKeepThePreviousOne() {
        BigInteger number = new BigInteger("0");
        NonNegativeInteger type = new NonNegativeInteger(number);
        BigInteger invalid = new BigInteger("-1");

        assertThatThrownBy(() -> type.setValue(invalid))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonNegativeInteger must be >= 0: -1");
        assertThat(type.getValue()).isSameAs(number);
    }
}
