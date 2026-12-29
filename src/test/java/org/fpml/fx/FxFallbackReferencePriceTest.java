package org.fpml.fx;

import org.fpml.SampleValues;
import org.fpml.shared.SettlementRateOption;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FxFallbackReferencePriceTest {

    @Test
    void shouldKeepEveryElement() {
        SettlementRateOption primaryRateSource = SampleValues.settlementRateOption();
        List<SettlementRateOption> secondaryRateSources = List.of(SampleValues.settlementRateOption());

        FxFallbackReferencePrice fxFallbackReferencePrice = new FxFallbackReferencePrice(primaryRateSource, secondaryRateSources);

        assertThat(fxFallbackReferencePrice.getPrimaryRateSource()).isSameAs(primaryRateSource);
        assertThat(fxFallbackReferencePrice.getSecondaryRateSources()).containsExactlyElementsOf(secondaryRateSources);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        FxFallbackReferencePrice fxFallbackReferencePrice = new FxFallbackReferencePrice(SampleValues.settlementRateOption(), null);

        assertThat(fxFallbackReferencePrice.getSecondaryRateSources()).isEmpty();
    }

    @Test
    void shouldRejectANullPrimaryRateSource() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxFallbackReferencePrice(null, List.of(SampleValues.settlementRateOption())))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("primaryRateSource is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        FxFallbackReferencePrice fxFallbackReferencePrice = new FxFallbackReferencePrice(SampleValues.settlementRateOption(), List.of(SampleValues.settlementRateOption()));
        SettlementRateOption newPrimaryRateSource = SampleValues.settlementRateOption();
        List<SettlementRateOption> newSecondaryRateSources = List.of(SampleValues.settlementRateOption());

        fxFallbackReferencePrice.setPrimaryRateSource(newPrimaryRateSource);
        assertThat(fxFallbackReferencePrice.getPrimaryRateSource()).isSameAs(newPrimaryRateSource);
        fxFallbackReferencePrice.setSecondaryRateSources(newSecondaryRateSources);
        assertThat(fxFallbackReferencePrice.getSecondaryRateSources()).containsExactlyElementsOf(newSecondaryRateSources);
    }

    @Test
    void shouldRejectANullPrimaryRateSourceInTheSetterAndKeepThePreviousOne() {
        FxFallbackReferencePrice fxFallbackReferencePrice = new FxFallbackReferencePrice(SampleValues.settlementRateOption(), List.of(SampleValues.settlementRateOption()));
        SettlementRateOption before = fxFallbackReferencePrice.getPrimaryRateSource();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> fxFallbackReferencePrice.setPrimaryRateSource(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("primaryRateSource is required");
        assertThat(fxFallbackReferencePrice.getPrimaryRateSource()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheSecondaryRateSources() {
        FxFallbackReferencePrice fxFallbackReferencePrice = new FxFallbackReferencePrice(SampleValues.settlementRateOption(), List.of(SampleValues.settlementRateOption()));

        fxFallbackReferencePrice.setSecondaryRateSources(null);

        assertThat(fxFallbackReferencePrice.getSecondaryRateSources()).isEmpty();
    }

    @Test
    void shouldCopyTheSecondaryRateSources() {
        List<SettlementRateOption> source = new ArrayList<>(List.of(SampleValues.settlementRateOption()));
        FxFallbackReferencePrice fxFallbackReferencePrice = new FxFallbackReferencePrice(SampleValues.settlementRateOption(), source);
        source.add(SampleValues.settlementRateOption());

        assertThat(fxFallbackReferencePrice.getSecondaryRateSources()).hasSize(1);
        assertThatThrownBy(() -> fxFallbackReferencePrice.getSecondaryRateSources().add(SampleValues.settlementRateOption()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldHaveTheElementNameFallbackReferencePrice() {
        FxFallbackReferencePrice fallback = new FxFallbackReferencePrice(SampleValues.settlementRateOption(), null);

        assertThat(fallback.elementName()).isEqualTo("fallbackReferencePrice");
        assertThatThrownBy(() -> fallback.setElementName("noFaultTermination"))
                .isInstanceOf(UnsupportedOperationException.class)
                .hasMessage("the element name of FxFallbackReferencePrice is fixed");
    }
}
