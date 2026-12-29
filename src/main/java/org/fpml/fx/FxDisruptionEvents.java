package org.fpml.fx;

import java.util.List;

/**
 * FpML complexType {@code FxDisruptionEvents} (fpml-fx): {@code fxDisruptionEvent} 1..n (substitution group).
 */
public final class FxDisruptionEvents {

    private List<FxDisruptionEvent> fxDisruptionEvents;

    public FxDisruptionEvents(List<FxDisruptionEvent> events) {
        if (events == null || events.isEmpty()) {
            throw new IllegalArgumentException("at least one fxDisruptionEvent is required");
        }
        this.fxDisruptionEvents = List.copyOf(events);
    }

    public List<FxDisruptionEvent> getFxDisruptionEvents() {
        return fxDisruptionEvents;
    }

    public void setFxDisruptionEvents(List<FxDisruptionEvent> v) {
        this.fxDisruptionEvents = new FxDisruptionEvents(v).fxDisruptionEvents;
    }
}
