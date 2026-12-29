package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.xsd.Href;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PartyReferenceTest {

    @Test
    void shouldKeepEveryElement() {
        Href href = SampleValues.href();

        PartyReference partyReference = new PartyReference(href);

        assertThat(partyReference.getHref()).isSameAs(href);
    }

    @Test
    void shouldRejectANullHref() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PartyReference(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("href must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        PartyReference partyReference = new PartyReference(SampleValues.href());
        Href newHref = SampleValues.href();

        partyReference.setHref(newHref);
        assertThat(partyReference.getHref()).isSameAs(newHref);
    }

    @Test
    void shouldRejectANullHrefInTheSetterAndKeepThePreviousOne() {
        PartyReference partyReference = new PartyReference(SampleValues.href());
        Href before = partyReference.getHref();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> partyReference.setHref(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("href must not be null");
        assertThat(partyReference.getHref()).isSameAs(before);
    }
}
