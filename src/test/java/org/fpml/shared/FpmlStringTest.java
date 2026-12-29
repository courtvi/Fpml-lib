package org.fpml.shared;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FpmlStringTest {

    @ParameterizedTest
    @ValueSource(strings = {"Bank", " a	b "})
    void shouldKeepAValidValue(String value) {
        FpmlString type = new FpmlString(value);

        assertThat(type.getValue()).isEqualTo(value);
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FpmlString(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("String value must not be null");
    }

    @Test
    void shouldAcceptAnEmptyValue() {
        assertThat(new FpmlString("").getValue()).isEmpty();
    }

    @Test
    void shouldAcceptTheMaximumLength() {
        String value = "a".repeat(255);

        assertThat(new FpmlString(value).getValue()).isEqualTo(value);
    }

    @Test
    void shouldRejectAValueLongerThanTheMaximumLength() {
        String value = "a".repeat(256);

        assertThatThrownBy(() -> new FpmlString(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("String exceeds max length 255");
    }

    @Test
    void shouldReplaceTheValue() {
        FpmlString type = new FpmlString("Bank");

        type.setValue(" a	b 2");

        assertThat(type.getValue()).isEqualTo(" a	b 2");
    }

    @Test
    void shouldRejectANullValueInTheSetterAndKeepThePreviousOne() {
        FpmlString type = new FpmlString("Bank");
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> type.setValue(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("String value must not be null");
        assertThat(type.getValue()).isEqualTo("Bank");
    }
}
