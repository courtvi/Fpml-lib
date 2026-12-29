package org.fpml.fx;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FxDisruptionEventTest {

    private static final String MESSAGE =
            "elementName must be one of dualExchangeRate, exchangeRestrictions, priceSourceDisruption: ";

    @ParameterizedTest
    @ValueSource(strings = {"dualExchangeRate", "exchangeRestrictions", "priceSourceDisruption"})
    void shouldAcceptAnEventWithoutContent(String elementName) {
        assertThat(new FxDisruptionEvent(elementName).elementName()).isEqualTo(elementName);
    }

    @ParameterizedTest
    @ValueSource(strings = {"priceMateriality", "noFaultTermination", ""})
    void shouldRejectAnotherElementName(String elementName) {
        assertThatThrownBy(() -> new FxDisruptionEvent(elementName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE + elementName);
    }

    @Test
    void shouldRejectANullElementName() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxDisruptionEvent(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE + "null");
    }

    @Test
    void shouldCreateEachEventWithoutContent() {
        assertThat(FxDisruptionEvent.dualExchangeRate().elementName()).isEqualTo("dualExchangeRate");
        assertThat(FxDisruptionEvent.exchangeRestrictions().elementName()).isEqualTo("exchangeRestrictions");
        assertThat(FxDisruptionEvent.priceSourceDisruption().elementName()).isEqualTo("priceSourceDisruption");
    }

    @Test
    void shouldReplaceTheElementName() {
        FxDisruptionEvent event = FxDisruptionEvent.dualExchangeRate();

        event.setElementName("exchangeRestrictions");

        assertThat(event.elementName()).isEqualTo("exchangeRestrictions");
    }

    @Test
    void shouldRejectAnInvalidElementNameInTheSetterAndKeepThePreviousOne() {
        FxDisruptionEvent event = FxDisruptionEvent.dualExchangeRate();

        assertThatThrownBy(() -> event.setElementName("priceMateriality"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE + "priceMateriality");
        assertThat(event.elementName()).isEqualTo("dualExchangeRate");
    }

    @Test
    void shouldRefuseToChangeTheElementNameOfAPriceMateriality() {
        FxDisruptionEvent priceMateriality = new PriceMateriality(SampleValues.settlementRateOption(), null, SampleValues.percentage());
        String elementName = priceMateriality.elementName();

        assertThatThrownBy(() -> priceMateriality.setElementName("dualExchangeRate"))
                .isInstanceOf(UnsupportedOperationException.class)
                .hasMessage("the element name of PriceMateriality is fixed");
        assertThat(priceMateriality.elementName()).isEqualTo(elementName);
    }
}
