package org.fpml.fx;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FxDisruptionEventsTest {

    @Test
    void shouldKeepEveryElement() {
        List<FxDisruptionEvent> events = List.of(SampleValues.fxDisruptionEvent());

        FxDisruptionEvents fxDisruptionEvents = new FxDisruptionEvents(events);

        assertThat(fxDisruptionEvents.getFxDisruptionEvents()).containsExactlyElementsOf(events);
    }

    @Test
    void shouldRejectANullEvents() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxDisruptionEvents(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one fxDisruptionEvent is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        FxDisruptionEvents fxDisruptionEvents = new FxDisruptionEvents(List.of(SampleValues.fxDisruptionEvent()));
        List<FxDisruptionEvent> newEvents = List.of(SampleValues.fxDisruptionEvent());

        fxDisruptionEvents.setFxDisruptionEvents(newEvents);
        assertThat(fxDisruptionEvents.getFxDisruptionEvents()).containsExactlyElementsOf(newEvents);
    }

    @Test
    void shouldRejectANullEventsInTheSetterAndKeepThePreviousOne() {
        FxDisruptionEvents fxDisruptionEvents = new FxDisruptionEvents(List.of(SampleValues.fxDisruptionEvent()));
        List<FxDisruptionEvent> before = fxDisruptionEvents.getFxDisruptionEvents();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> fxDisruptionEvents.setFxDisruptionEvents(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one fxDisruptionEvent is required");
        assertThat(fxDisruptionEvents.getFxDisruptionEvents()).isSameAs(before);
    }

    @Test
    void shouldCopyTheEvents() {
        List<FxDisruptionEvent> source = new ArrayList<>(List.of(SampleValues.fxDisruptionEvent()));
        FxDisruptionEvents fxDisruptionEvents = new FxDisruptionEvents(source);
        source.add(SampleValues.fxDisruptionEvent());

        assertThat(fxDisruptionEvents.getFxDisruptionEvents()).hasSize(1);
        assertThatThrownBy(() -> fxDisruptionEvents.getFxDisruptionEvents().add(SampleValues.fxDisruptionEvent()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
