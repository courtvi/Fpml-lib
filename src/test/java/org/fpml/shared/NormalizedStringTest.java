package org.fpml.shared;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NormalizedStringTest {

    @ParameterizedTest
    @ValueSource(strings = {"Approved", "a b"})
    void shouldKeepAValidValue(String value) {
        NormalizedString type = new NormalizedString(value);

        assertThat(type.getValue()).isEqualTo(value);
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new NormalizedString(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NormalizedString value must not be null");
    }

    @Test
    void shouldAcceptAnEmptyValue() {
        assertThat(new NormalizedString("").getValue()).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"a\tb", "a\nb", "a\rb"})
    void shouldRejectCarriageReturnLineFeedAndTab(String value) {
        assertThatThrownBy(() -> new NormalizedString(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NormalizedString must not contain carriage return, line feed or tab");
    }

    @Test
    void shouldKeepInnerSpaces() {
        assertThat(new NormalizedString(" a  b ").getValue()).isEqualTo(" a  b ");
    }

    @Test
    void shouldReplaceTheValue() {
        NormalizedString type = new NormalizedString("Approved");

        type.setValue("a b2");

        assertThat(type.getValue()).isEqualTo("a b2");
    }

    @Test
    void shouldRejectANullValueInTheSetterAndKeepThePreviousOne() {
        NormalizedString type = new NormalizedString("Approved");
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> type.setValue(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NormalizedString value must not be null");
        assertThat(type.getValue()).isEqualTo("Approved");
    }
}
