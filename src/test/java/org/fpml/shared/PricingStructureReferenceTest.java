package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.xsd.Href;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PricingStructureReferenceTest {

    @Test
    void shouldKeepEveryElement() {
        Href href = SampleValues.href();

        PricingStructureReference pricingStructureReference = new PricingStructureReference(href);

        assertThat(pricingStructureReference.getHref()).isSameAs(href);
    }

    @Test
    void shouldRejectANullHref() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PricingStructureReference(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("href must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        PricingStructureReference pricingStructureReference = new PricingStructureReference(SampleValues.href());
        Href newHref = SampleValues.href();

        pricingStructureReference.setHref(newHref);
        assertThat(pricingStructureReference.getHref()).isSameAs(newHref);
    }

    @Test
    void shouldRejectANullHrefInTheSetterAndKeepThePreviousOne() {
        PricingStructureReference pricingStructureReference = new PricingStructureReference(SampleValues.href());
        Href before = pricingStructureReference.getHref();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> pricingStructureReference.setHref(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("href must not be null");
        assertThat(pricingStructureReference.getHref()).isSameAs(before);
    }
}
