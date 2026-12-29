package org.fpml.fx;

import org.fpml.SampleValues;
import org.fpml.shared.Currency;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NonDeliverableSubstituteTest {

    @Test
    void shouldKeepEveryElement() {
        Currency currency = SampleValues.currency();

        NonDeliverableSubstitute nonDeliverableSubstitute = new NonDeliverableSubstitute(currency);

        assertThat(nonDeliverableSubstitute.getCurrency()).isSameAs(currency);
    }

    @Test
    void shouldRejectANullCurrency() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new NonDeliverableSubstitute(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("currency is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        NonDeliverableSubstitute nonDeliverableSubstitute = new NonDeliverableSubstitute(SampleValues.currency());
        Currency newCurrency = SampleValues.currency();

        nonDeliverableSubstitute.setCurrency(newCurrency);
        assertThat(nonDeliverableSubstitute.getCurrency()).isSameAs(newCurrency);
    }

    @Test
    void shouldRejectANullCurrencyInTheSetterAndKeepThePreviousOne() {
        NonDeliverableSubstitute nonDeliverableSubstitute = new NonDeliverableSubstitute(SampleValues.currency());
        Currency before = nonDeliverableSubstitute.getCurrency();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> nonDeliverableSubstitute.setCurrency(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("currency is required");
        assertThat(nonDeliverableSubstitute.getCurrency()).isSameAs(before);
    }

    @Test
    void shouldHaveTheElementNameNonDeliverableSubstitute() {
        NonDeliverableSubstitute substitute = new NonDeliverableSubstitute(SampleValues.currency());

        assertThat(substitute.elementName()).isEqualTo("nonDeliverableSubstitute");
        assertThatThrownBy(() -> substitute.setElementName("noFaultTermination"))
                .isInstanceOf(UnsupportedOperationException.class)
                .hasMessage("the element name of NonDeliverableSubstitute is fixed");
    }
}
