package org.fpml.shared;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NonEmptySchemeTest {

    @ParameterizedTest
    @ValueSource(strings = {"TRADE-1", "ABN1234"})
    void shouldKeepAValidValue(String value) {
        NonEmptyScheme type = new NonEmptyScheme(value);

        assertThat(type.getValue()).isEqualTo(value);
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new NonEmptyScheme(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonEmptyScheme value must not be null");
    }

    @Test
    void shouldRejectAnEmptyValue() {
        assertThatThrownBy(() -> new NonEmptyScheme(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonEmptyScheme must not be empty");
    }

    @ParameterizedTest
    @ValueSource(strings = {"a\tb", "a\nb", "a\rb"})
    void shouldRejectCarriageReturnLineFeedAndTab(String value) {
        assertThatThrownBy(() -> new NonEmptyScheme(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonEmptyScheme must not contain carriage return, line feed or tab");
    }

    @Test
    void shouldKeepInnerSpaces() {
        assertThat(new NonEmptyScheme(" a  b ").getValue()).isEqualTo(" a  b ");
    }

    @Test
    void shouldAcceptTheMaximumLength() {
        String value = "a".repeat(255);

        assertThat(new NonEmptyScheme(value).getValue()).isEqualTo(value);
    }

    @Test
    void shouldRejectAValueLongerThanTheMaximumLength() {
        String value = "a".repeat(256);

        assertThatThrownBy(() -> new NonEmptyScheme(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonEmptyScheme exceeds max length 255");
    }

    @Test
    void shouldReplaceTheValue() {
        NonEmptyScheme type = new NonEmptyScheme("TRADE-1");

        type.setValue("ABN12342");

        assertThat(type.getValue()).isEqualTo("ABN12342");
    }

    @Test
    void shouldRejectANullValueInTheSetterAndKeepThePreviousOne() {
        NonEmptyScheme type = new NonEmptyScheme("TRADE-1");
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> type.setValue(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonEmptyScheme value must not be null");
        assertThat(type.getValue()).isEqualTo("TRADE-1");
    }
}
