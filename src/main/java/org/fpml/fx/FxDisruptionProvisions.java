package org.fpml.fx;

/**
 * FpML complexType {@code FxDisruptionProvisions} (fpml-fx): {@code events, fallbacks, applicableTerms?}.
 */
public final class FxDisruptionProvisions {

    private FxDisruptionEvents events;
    private FxDisruptionFallbacks fallbacks;
    private FxTemplateTerms applicableTerms;

    public FxDisruptionProvisions(
            FxDisruptionEvents events,
            FxDisruptionFallbacks fallbacks,
            FxTemplateTerms applicableTerms) {
        if (events == null) {
            throw new IllegalArgumentException("events is required");
        }
        if (fallbacks == null) {
            throw new IllegalArgumentException("fallbacks is required");
        }
        this.events = events;
        this.fallbacks = fallbacks;
        this.applicableTerms = applicableTerms;
    }

    public FxDisruptionEvents getEvents() { return events; }

    public FxDisruptionFallbacks getFallbacks() { return fallbacks; }

    public FxTemplateTerms getApplicableTerms() { return applicableTerms; }

    public void setEvents(FxDisruptionEvents v) {
        if (v == null) {
            throw new IllegalArgumentException("events is required");
        }
        this.events = v;
    }

    public void setFallbacks(FxDisruptionFallbacks v) {
        if (v == null) {
            throw new IllegalArgumentException("fallbacks is required");
        }
        this.fallbacks = v;
    }

    public void setApplicableTerms(FxTemplateTerms v) {
        this.applicableTerms = v;
    }

}
