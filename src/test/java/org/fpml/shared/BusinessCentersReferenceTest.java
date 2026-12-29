package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.xsd.Href;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BusinessCentersReferenceTest {

    @Test
    void shouldKeepEveryElement() {
        Href href = SampleValues.href();

        BusinessCentersReference businessCentersReference = new BusinessCentersReference(href);

        assertThat(businessCentersReference.getHref()).isSameAs(href);
    }

    @Test
    void shouldRejectANullHref() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new BusinessCentersReference(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("href must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        BusinessCentersReference businessCentersReference = new BusinessCentersReference(SampleValues.href());
        Href newHref = SampleValues.href();

        businessCentersReference.setHref(newHref);
        assertThat(businessCentersReference.getHref()).isSameAs(newHref);
    }

    @Test
    void shouldRejectANullHrefInTheSetterAndKeepThePreviousOne() {
        BusinessCentersReference businessCentersReference = new BusinessCentersReference(SampleValues.href());
        Href before = businessCentersReference.getHref();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> businessCentersReference.setHref(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("href must not be null");
        assertThat(businessCentersReference.getHref()).isSameAs(before);
    }
}
