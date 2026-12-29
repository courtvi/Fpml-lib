package org.fpml.shared;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NonEmptyLongSchemeTest {

    @ParameterizedTest
    @ValueSource(strings = {"ForeignExchange:Spot", "ISIN"})
    void shouldKeepAValidValue(String value) {
        NonEmptyLongScheme type = new NonEmptyLongScheme(value);

        assertThat(type.getValue()).isEqualTo(value);
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new NonEmptyLongScheme(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonEmptyLongScheme value must not be null");
    }

    @Test
    void shouldRejectAnEmptyValue() {
        assertThatThrownBy(() -> new NonEmptyLongScheme(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonEmptyLongScheme must not be empty");
    }

    @ParameterizedTest
    @ValueSource(strings = {"a\tb", "a\nb", "a\rb"})
    void shouldRejectCarriageReturnLineFeedAndTab(String value) {
        assertThatThrownBy(() -> new NonEmptyLongScheme(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonEmptyLongScheme must not contain carriage return, line feed or tab");
    }

    @Test
    void shouldKeepInnerSpaces() {
        assertThat(new NonEmptyLongScheme(" a  b ").getValue()).isEqualTo(" a  b ");
    }

    @Test
    void shouldAcceptTheMaximumLength() {
        String value = "a".repeat(1023);

        assertThat(new NonEmptyLongScheme(value).getValue()).isEqualTo(value);
    }

    @Test
    void shouldRejectAValueLongerThanTheMaximumLength() {
        String value = "a".repeat(1024);

        assertThatThrownBy(() -> new NonEmptyLongScheme(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonEmptyLongScheme exceeds max length 1023");
    }

    @Test
    void shouldReplaceTheValue() {
        NonEmptyLongScheme type = new NonEmptyLongScheme("ForeignExchange:Spot");

        type.setValue("ISIN2");

        assertThat(type.getValue()).isEqualTo("ISIN2");
    }

    @Test
    void shouldRejectANullValueInTheSetterAndKeepThePreviousOne() {
        NonEmptyLongScheme type = new NonEmptyLongScheme("ForeignExchange:Spot");
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> type.setValue(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("NonEmptyLongScheme value must not be null");
        assertThat(type.getValue()).isEqualTo("ForeignExchange:Spot");
    }
}
