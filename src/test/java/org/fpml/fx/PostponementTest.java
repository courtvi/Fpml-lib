package org.fpml.fx;

import org.fpml.SampleValues;
import org.fpml.xsd.PositiveInteger;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PostponementTest {

    @Test
    void shouldKeepEveryElement() {
        String elementName = "settlementPostponement";
        PositiveInteger maximumNumberOfDays = SampleValues.positiveInteger();

        Postponement postponement = new Postponement(elementName, maximumNumberOfDays);

        assertThat(postponement.getMaximumNumberOfDays()).isSameAs(maximumNumberOfDays);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        Postponement postponement = new Postponement("settlementPostponement", null);

        assertThat(postponement.getMaximumNumberOfDays()).isNull();
    }

    @Test
    void shouldRejectANullElementName() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Postponement(null, SampleValues.positiveInteger()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("elementName must be settlementPostponement or valuationPostponement: null");
    }

    @Test
    void shouldReplaceEveryElement() {
        Postponement postponement = new Postponement("settlementPostponement", SampleValues.positiveInteger());
        PositiveInteger newMaximumNumberOfDays = SampleValues.positiveInteger();

        postponement.setMaximumNumberOfDays(newMaximumNumberOfDays);
        assertThat(postponement.getMaximumNumberOfDays()).isSameAs(newMaximumNumberOfDays);
    }

    @Test
    void shouldRemoveTheMaximumNumberOfDays() {
        Postponement postponement = new Postponement("settlementPostponement", SampleValues.positiveInteger());

        postponement.setMaximumNumberOfDays(null);

        assertThat(postponement.getMaximumNumberOfDays()).isNull();
    }

    @Test
    void shouldCreateASettlementPostponement() {
        PositiveInteger days = SampleValues.positiveInteger();

        Postponement postponement = Postponement.settlementPostponement(days);

        assertThat(postponement.elementName()).isEqualTo("settlementPostponement");
        assertThat(postponement.getMaximumNumberOfDays()).isSameAs(days);
    }

    @Test
    void shouldCreateAValuationPostponement() {
        Postponement postponement = Postponement.valuationPostponement(null);

        assertThat(postponement.elementName()).isEqualTo("valuationPostponement");
        assertThat(postponement.getMaximumNumberOfDays()).isNull();
    }

    @Test
    void shouldRejectAnotherElementName() {
        assertThatThrownBy(() -> new Postponement("noFaultTermination", null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("elementName must be settlementPostponement or valuationPostponement: noFaultTermination");
    }

    @Test
    void shouldKeepTheElementNameFixed() {
        Postponement postponement = Postponement.settlementPostponement(null);

        assertThatThrownBy(() -> postponement.setElementName("noFaultTermination"))
                .isInstanceOf(UnsupportedOperationException.class)
                .hasMessage("the element name of Postponement is fixed");
    }
}
