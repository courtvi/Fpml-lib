package org.fpml.xsd;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class IdTest {

    @ParameterizedTest
    @ValueSource(strings = {"party1", "_trade", "payment-1", "a.b_c", "éa1"})
    void shouldAcceptAnNcName(String value) {
        assertThat(new Id(value).getId()).isEqualTo(value);
    }

    @Test
    void shouldStripSurroundingWhitespace() {
        assertThat(new Id("  party1 \n").getId()).isEqualTo("party1");
    }

    @ParameterizedTest
    @ValueSource(strings = {"1party", "-party", ".party", "party:1", "par ty", "party#1"})
    void shouldRejectAValueThatIsNotAnNcName(String value) {
        assertThatThrownBy(() -> new Id(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Invalid id (XML NCName expected): " + value.strip());
    }

    @Test
    void shouldRejectAnEmptyValue() {
        assertThatThrownBy(() -> new Id(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Invalid id (XML NCName expected): ");
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Id(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("id must not be null");
    }

    @Test
    void shouldReplaceTheValue() {
        Id id = new Id("party1");

        id.setId("party2");

        assertThat(id.getId()).isEqualTo("party2");
    }

    @Test
    void shouldRejectAnInvalidValueInTheSetterAndKeepThePreviousOne() {
        Id id = new Id("party1");

        assertThatThrownBy(() -> id.setId("1party"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Invalid id (XML NCName expected): 1party");
        assertThat(id.getId()).isEqualTo("party1");
    }
}
