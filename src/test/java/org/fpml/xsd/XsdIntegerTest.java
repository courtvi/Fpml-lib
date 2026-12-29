package org.fpml.xsd;

import java.math.BigInteger;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class XsdIntegerTest {

    @ParameterizedTest
    @ValueSource(strings = {"0", "-12", "100000000000000000000"})
    void shouldKeepAValidValue(String value) {
        BigInteger number = new BigInteger(value);

        XsdInteger type = new XsdInteger(number);

        assertThat(type.getValue()).isSameAs(number);
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new XsdInteger((BigInteger) null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("XsdInteger value must not be null");
    }

    @Test
    void shouldReplaceTheValue() {
        XsdInteger type = new XsdInteger(new BigInteger("0"));
        BigInteger other = new BigInteger("100000000000000000000");

        type.setValue(other);

        assertThat(type.getValue()).isSameAs(other);
    }

    @Test
    void shouldRejectANullValueInTheSetterAndKeepThePreviousOne() {
        BigInteger number = new BigInteger("0");
        XsdInteger type = new XsdInteger(number);
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> type.setValue((BigInteger) null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("XsdInteger value must not be null");
        assertThat(type.getValue()).isSameAs(number);
    }

    @Test
    void shouldAcceptALong() {
        XsdInteger type = new XsdInteger(0L);

        assertThat(type.getValue()).isEqualTo(BigInteger.valueOf(0L));
    }

    @Test
    void shouldReplaceTheValueWithALong() {
        XsdInteger type = new XsdInteger(0L);

        type.setValue(-12L);

        assertThat(type.getValue()).isEqualTo(BigInteger.valueOf(-12L));
    }
}
