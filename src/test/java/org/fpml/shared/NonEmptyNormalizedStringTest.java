package org.fpml.shared;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NonEmptyNormalizedStringTest {

    @ParameterizedTest
    @ValueSource(strings = {"Missing element", "x"})
    void shouldKeepAValidValue(String value) {
        NonEmptyNormalizedString type = new NonEmptyNormalizedString(value);

        assertThat(type.getValue()).isEqualTo(value);
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new NonEmptyNormalizedString(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonEmptyNormalizedString value must not be null");
    }

    @Test
    void shouldRejectAnEmptyValue() {
        assertThatThrownBy(() -> new NonEmptyNormalizedString(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonEmptyNormalizedString must not be empty");
    }

    @ParameterizedTest
    @ValueSource(strings = {"a\tb", "a\nb", "a\rb"})
    void shouldRejectCarriageReturnLineFeedAndTab(String value) {
        assertThatThrownBy(() -> new NonEmptyNormalizedString(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonEmptyNormalizedString must not contain carriage return, line feed or tab");
    }

    @Test
    void shouldKeepInnerSpaces() {
        assertThat(new NonEmptyNormalizedString(" a  b ").getValue()).isEqualTo(" a  b ");
    }

    @Test
    void shouldReplaceTheValue() {
        NonEmptyNormalizedString type = new NonEmptyNormalizedString("Missing element");

        type.setValue("x2");

        assertThat(type.getValue()).isEqualTo("x2");
    }

    @Test
    void shouldRejectANullValueInTheSetterAndKeepThePreviousOne() {
        NonEmptyNormalizedString type = new NonEmptyNormalizedString("Missing element");
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> type.setValue(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonEmptyNormalizedString value must not be null");
        assertThat(type.getValue()).isEqualTo("Missing element");
    }
}
