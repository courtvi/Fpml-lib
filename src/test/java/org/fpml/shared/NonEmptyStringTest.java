package org.fpml.shared;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NonEmptyStringTest {

    @ParameterizedTest
    @ValueSource(strings = {"text", " a	b "})
    void shouldKeepAValidValue(String value) {
        NonEmptyString type = new NonEmptyString(value);

        assertThat(type.getNonEmptyString()).isEqualTo(value);
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new NonEmptyString(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonEmptyString value must not be null");
    }

    @Test
    void shouldRejectAnEmptyValue() {
        assertThatThrownBy(() -> new NonEmptyString(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonEmptyString must not be empty");
    }

    @Test
    void shouldReplaceTheValue() {
        NonEmptyString type = new NonEmptyString("text");

        type.setNonEmptyString(" a	b 2");

        assertThat(type.getNonEmptyString()).isEqualTo(" a	b 2");
    }

    @Test
    void shouldRejectANullValueInTheSetterAndKeepThePreviousOne() {
        NonEmptyString type = new NonEmptyString("text");
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> type.setNonEmptyString(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonEmptyString value must not be null");
        assertThat(type.getNonEmptyString()).isEqualTo("text");
    }
}
