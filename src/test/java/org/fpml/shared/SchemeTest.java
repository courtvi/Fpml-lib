package org.fpml.shared;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SchemeTest {

    @ParameterizedTest
    @ValueSource(strings = {"Netting", "http://www.fpml.org/coding-scheme"})
    void shouldKeepAValidValue(String value) {
        Scheme type = new Scheme(value);

        assertThat(type.getValue()).isEqualTo(value);
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Scheme(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Scheme value must not be null");
    }

    @Test
    void shouldAcceptAnEmptyValue() {
        assertThat(new Scheme("").getValue()).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"a\tb", "a\nb", "a\rb"})
    void shouldRejectCarriageReturnLineFeedAndTab(String value) {
        assertThatThrownBy(() -> new Scheme(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Scheme must not contain carriage return, line feed or tab");
    }

    @Test
    void shouldKeepInnerSpaces() {
        assertThat(new Scheme(" a  b ").getValue()).isEqualTo(" a  b ");
    }

    @Test
    void shouldAcceptTheMaximumLength() {
        String value = "a".repeat(255);

        assertThat(new Scheme(value).getValue()).isEqualTo(value);
    }

    @Test
    void shouldRejectAValueLongerThanTheMaximumLength() {
        String value = "a".repeat(256);

        assertThatThrownBy(() -> new Scheme(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Scheme exceeds max length 255");
    }

    @Test
    void shouldReplaceTheValue() {
        Scheme type = new Scheme("Netting");

        type.setValue("http://www.fpml.org/coding-scheme2");

        assertThat(type.getValue()).isEqualTo("http://www.fpml.org/coding-scheme2");
    }

    @Test
    void shouldRejectANullValueInTheSetterAndKeepThePreviousOne() {
        Scheme type = new Scheme("Netting");
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> type.setValue(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Scheme value must not be null");
        assertThat(type.getValue()).isEqualTo("Netting");
    }
}
