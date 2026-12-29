package org.fpml.fx;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FxDisruptionProvisionsTest {

    @Test
    void shouldKeepEveryElement() {
        FxDisruptionEvents events = SampleValues.fxDisruptionEvents();
        FxDisruptionFallbacks fallbacks = SampleValues.fxDisruptionFallbacks();
        FxTemplateTerms applicableTerms = SampleValues.fxTemplateTerms();

        FxDisruptionProvisions fxDisruptionProvisions = new FxDisruptionProvisions(events, fallbacks, applicableTerms);

        assertThat(fxDisruptionProvisions.getEvents()).isSameAs(events);
        assertThat(fxDisruptionProvisions.getFallbacks()).isSameAs(fallbacks);
        assertThat(fxDisruptionProvisions.getApplicableTerms()).isSameAs(applicableTerms);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        FxDisruptionProvisions fxDisruptionProvisions = new FxDisruptionProvisions(SampleValues.fxDisruptionEvents(), SampleValues.fxDisruptionFallbacks(), null);

        assertThat(fxDisruptionProvisions.getApplicableTerms()).isNull();
    }

    @Test
    void shouldRejectANullEvents() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxDisruptionProvisions(null, SampleValues.fxDisruptionFallbacks(), SampleValues.fxTemplateTerms()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("events is required");
    }

    @Test
    void shouldRejectANullFallbacks() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxDisruptionProvisions(SampleValues.fxDisruptionEvents(), null, SampleValues.fxTemplateTerms()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("fallbacks is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        FxDisruptionProvisions fxDisruptionProvisions = new FxDisruptionProvisions(SampleValues.fxDisruptionEvents(), SampleValues.fxDisruptionFallbacks(), SampleValues.fxTemplateTerms());
        FxDisruptionEvents newEvents = SampleValues.fxDisruptionEvents();
        FxDisruptionFallbacks newFallbacks = SampleValues.fxDisruptionFallbacks();
        FxTemplateTerms newApplicableTerms = SampleValues.fxTemplateTerms();

        fxDisruptionProvisions.setEvents(newEvents);
        assertThat(fxDisruptionProvisions.getEvents()).isSameAs(newEvents);
        fxDisruptionProvisions.setFallbacks(newFallbacks);
        assertThat(fxDisruptionProvisions.getFallbacks()).isSameAs(newFallbacks);
        fxDisruptionProvisions.setApplicableTerms(newApplicableTerms);
        assertThat(fxDisruptionProvisions.getApplicableTerms()).isSameAs(newApplicableTerms);
    }

    @Test
    void shouldRejectANullEventsInTheSetterAndKeepThePreviousOne() {
        FxDisruptionProvisions fxDisruptionProvisions = new FxDisruptionProvisions(SampleValues.fxDisruptionEvents(), SampleValues.fxDisruptionFallbacks(), SampleValues.fxTemplateTerms());
        FxDisruptionEvents before = fxDisruptionProvisions.getEvents();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> fxDisruptionProvisions.setEvents(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("events is required");
        assertThat(fxDisruptionProvisions.getEvents()).isSameAs(before);
    }

    @Test
    void shouldRejectANullFallbacksInTheSetterAndKeepThePreviousOne() {
        FxDisruptionProvisions fxDisruptionProvisions = new FxDisruptionProvisions(SampleValues.fxDisruptionEvents(), SampleValues.fxDisruptionFallbacks(), SampleValues.fxTemplateTerms());
        FxDisruptionFallbacks before = fxDisruptionProvisions.getFallbacks();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> fxDisruptionProvisions.setFallbacks(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("fallbacks is required");
        assertThat(fxDisruptionProvisions.getFallbacks()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheApplicableTerms() {
        FxDisruptionProvisions fxDisruptionProvisions = new FxDisruptionProvisions(SampleValues.fxDisruptionEvents(), SampleValues.fxDisruptionFallbacks(), SampleValues.fxTemplateTerms());

        fxDisruptionProvisions.setApplicableTerms(null);

        assertThat(fxDisruptionProvisions.getApplicableTerms()).isNull();
    }
}
