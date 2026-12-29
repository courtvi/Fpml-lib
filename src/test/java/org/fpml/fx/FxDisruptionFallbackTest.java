package org.fpml.fx;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FxDisruptionFallbackTest {

    private static final String MESSAGE = "elementName must be one of calculationAgentDetermination, noFaultTermination: ";

    @ParameterizedTest
    @ValueSource(strings = {"calculationAgentDetermination", "noFaultTermination"})
    void shouldAcceptAFallbackWithoutContent(String elementName) {
        assertThat(new FxDisruptionFallback(elementName).elementName()).isEqualTo(elementName);
    }

    @ParameterizedTest
    @ValueSource(strings = {"settlementPostponement", "fallbackReferencePrice", "nonDeliverableSubstitute", ""})
    void shouldRejectAnotherElementName(String elementName) {
        assertThatThrownBy(() -> new FxDisruptionFallback(elementName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE + elementName);
    }

    @Test
    void shouldRejectANullElementName() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxDisruptionFallback(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE + "null");
    }

    @Test
    void shouldCreateEachFallbackWithoutContent() {
        assertThat(FxDisruptionFallback.calculationAgentDetermination().elementName())
                .isEqualTo("calculationAgentDetermination");
        assertThat(FxDisruptionFallback.noFaultTermination().elementName()).isEqualTo("noFaultTermination");
    }

    @Test
    void shouldReplaceTheElementName() {
        FxDisruptionFallback fallback = FxDisruptionFallback.calculationAgentDetermination();

        fallback.setElementName("noFaultTermination");

        assertThat(fallback.elementName()).isEqualTo("noFaultTermination");
    }

    @Test
    void shouldRejectAnInvalidElementNameInTheSetterAndKeepThePreviousOne() {
        FxDisruptionFallback fallback = FxDisruptionFallback.calculationAgentDetermination();

        assertThatThrownBy(() -> fallback.setElementName("settlementPostponement"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE + "settlementPostponement");
        assertThat(fallback.elementName()).isEqualTo("calculationAgentDetermination");
    }

    @Test
    void shouldRefuseToChangeTheElementNameOfAPostponement() {
        FxDisruptionFallback postponement = new Postponement("valuationPostponement", SampleValues.positiveInteger());
        String elementName = postponement.elementName();

        assertThatThrownBy(() -> postponement.setElementName("noFaultTermination"))
                .isInstanceOf(UnsupportedOperationException.class)
                .hasMessage("the element name of Postponement is fixed");
        assertThat(postponement.elementName()).isEqualTo(elementName);
    }
}
