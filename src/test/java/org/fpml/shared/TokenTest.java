package org.fpml.shared;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TokenTest {

    @ParameterizedTest
    @ValueSource(strings = {"xpath", "a b"})
    void shouldKeepAValidValue(String value) {
        Token type = new Token(value);

        assertThat(type.getValue()).isEqualTo(value);
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Token(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Token value must not be null");
    }

    @Test
    void shouldAcceptAnEmptyValue() {
        assertThat(new Token("").getValue()).isEmpty();
    }

    @Test
    void shouldCollapseWhitespace() {
        assertThat(new Token("  a \t\n b\r  c  ").getValue()).isEqualTo("a b c");
    }

    @Test
    void shouldReplaceTheValue() {
        Token type = new Token("xpath");

        type.setValue("a b2");

        assertThat(type.getValue()).isEqualTo("a b2");
    }

    @Test
    void shouldRejectANullValueInTheSetterAndKeepThePreviousOne() {
        Token type = new Token("xpath");
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> type.setValue(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Token value must not be null");
        assertThat(type.getValue()).isEqualTo("xpath");
    }
}
