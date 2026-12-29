package org.fpml.shared;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NonEmptyTokenTest {

    @ParameterizedTest
    @ValueSource(strings = {"Paris", "75001"})
    void shouldKeepAValidValue(String value) {
        NonEmptyToken type = new NonEmptyToken(value);

        assertThat(type.getValue()).isEqualTo(value);
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new NonEmptyToken(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonEmptyToken value must not be null");
    }

    @Test
    void shouldRejectAnEmptyValue() {
        assertThatThrownBy(() -> new NonEmptyToken(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonEmptyToken must not be empty");
    }

    @Test
    void shouldCollapseWhitespace() {
        assertThat(new NonEmptyToken("  a \t\n b\r  c  ").getValue()).isEqualTo("a b c");
    }

    @Test
    void shouldReplaceTheValue() {
        NonEmptyToken type = new NonEmptyToken("Paris");

        type.setValue("750012");

        assertThat(type.getValue()).isEqualTo("750012");
    }

    @Test
    void shouldRejectANullValueInTheSetterAndKeepThePreviousOne() {
        NonEmptyToken type = new NonEmptyToken("Paris");
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> type.setValue(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonEmptyToken value must not be null");
        assertThat(type.getValue()).isEqualTo("Paris");
    }
}
