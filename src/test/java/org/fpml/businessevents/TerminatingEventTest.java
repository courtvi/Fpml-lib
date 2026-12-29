package org.fpml.businessevents;

import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TerminatingEventTest {

    private static final String MESSAGE = "terminatingEvent value must not be null";

    @ParameterizedTest
    @ValueSource(strings = {"Netting", "Exercise", "PortfolioRebalancing"})
    void shouldKeepTheValueOfTheSpecExamples(String code) {
        TerminatingEvent event = new TerminatingEvent(new Scheme(code));

        assertThat(event.getTerminatingEvent().getValue()).isEqualTo(code);
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new TerminatingEvent(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
    }

    @Test
    void shouldKeepTheValueWithAnExplicitScheme() {
        NonEmptyURI scheme = new NonEmptyURI(URI.create("http://www.example.com/coding-scheme/terminating-event"));

        TerminatingEvent event = new TerminatingEvent(new Scheme("Netting"), scheme);

        assertThat(event.getTerminatingEvent().getValue()).isEqualTo("Netting");
    }

    @Test
    void shouldRejectANullValueWithAnExplicitScheme() {
        NonEmptyURI scheme = new NonEmptyURI(URI.create("http://www.example.com/coding-scheme/terminating-event"));

        assertThatThrownBy(() -> new TerminatingEvent(null, scheme))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
    }

    @Test
    void shouldReplaceTheValue() {
        TerminatingEvent event = new TerminatingEvent(new Scheme("Netting"));

        event.setTerminatingEvent(new Scheme("Exercise"));

        assertThat(event.getTerminatingEvent().getValue()).isEqualTo("Exercise");
    }

    @Test
    void shouldRejectANullValueInTheSetterAndKeepThePreviousOne() {
        TerminatingEvent event = new TerminatingEvent(new Scheme("Netting"));
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> event.setTerminatingEvent(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
        assertThat(event.getTerminatingEvent().getValue()).isEqualTo("Netting");
    }

    private static final URI DEFAULT_SCHEME = URI.create("http://www.fpml.org/coding-scheme/terminating-event");

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        TerminatingEvent event = new TerminatingEvent(new Scheme("Netting"));

        assertThat(event.getTerminatingEventScheme().getNonEmptyURI()).isEqualTo(DEFAULT_SCHEME);
    }

    @Test
    void shouldKeepAnExplicitScheme() {
        URI other = URI.create("http://www.example.com/coding-scheme/terminating-event");

        TerminatingEvent event = new TerminatingEvent(new Scheme("Netting"), new NonEmptyURI(other));

        assertThat(event.getTerminatingEventScheme().getNonEmptyURI()).isEqualTo(other);
    }

    @Test
    void shouldReplaceTheScheme() {
        TerminatingEvent event = new TerminatingEvent(new Scheme("Netting"));
        URI other = URI.create("http://www.example.com/coding-scheme/terminating-event");

        event.setTerminatingEventScheme(new NonEmptyURI(other));

        assertThat(event.getTerminatingEventScheme().getNonEmptyURI()).isEqualTo(other);
    }
}