package org.fpml.fx;

import org.fpml.SampleValues;
import org.fpml.shared.Percentage;
import org.fpml.shared.SettlementRateOption;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PriceMaterialityTest {

    @Test
    void shouldKeepEveryElement() {
        SettlementRateOption primaryRateSource = SampleValues.settlementRateOption();
        List<SettlementRateOption> secondaryRateSources = List.of(SampleValues.settlementRateOption());
        Percentage percentage = SampleValues.percentage();

        PriceMateriality priceMateriality = new PriceMateriality(primaryRateSource, secondaryRateSources, percentage);

        assertThat(priceMateriality.getPrimaryRateSource()).isSameAs(primaryRateSource);
        assertThat(priceMateriality.getSecondaryRateSources()).containsExactlyElementsOf(secondaryRateSources);
        assertThat(priceMateriality.getPercentage()).isSameAs(percentage);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        PriceMateriality priceMateriality = new PriceMateriality(SampleValues.settlementRateOption(), null, SampleValues.percentage());

        assertThat(priceMateriality.getSecondaryRateSources()).isEmpty();
    }

    @Test
    void shouldRejectANullPrimaryRateSource() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PriceMateriality(null, List.of(SampleValues.settlementRateOption()), SampleValues.percentage()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("primaryRateSource is required");
    }

    @Test
    void shouldRejectANullPercentage() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PriceMateriality(SampleValues.settlementRateOption(), List.of(SampleValues.settlementRateOption()), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("percentage is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        PriceMateriality priceMateriality = new PriceMateriality(SampleValues.settlementRateOption(), List.of(SampleValues.settlementRateOption()), SampleValues.percentage());
        SettlementRateOption newPrimaryRateSource = SampleValues.settlementRateOption();
        List<SettlementRateOption> newSecondaryRateSources = List.of(SampleValues.settlementRateOption());
        Percentage newPercentage = SampleValues.percentage();

        priceMateriality.setPrimaryRateSource(newPrimaryRateSource);
        assertThat(priceMateriality.getPrimaryRateSource()).isSameAs(newPrimaryRateSource);
        priceMateriality.setSecondaryRateSources(newSecondaryRateSources);
        assertThat(priceMateriality.getSecondaryRateSources()).containsExactlyElementsOf(newSecondaryRateSources);
        priceMateriality.setPercentage(newPercentage);
        assertThat(priceMateriality.getPercentage()).isSameAs(newPercentage);
    }

    @Test
    void shouldRejectANullPrimaryRateSourceInTheSetterAndKeepThePreviousOne() {
        PriceMateriality priceMateriality = new PriceMateriality(SampleValues.settlementRateOption(), List.of(SampleValues.settlementRateOption()), SampleValues.percentage());
        SettlementRateOption before = priceMateriality.getPrimaryRateSource();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> priceMateriality.setPrimaryRateSource(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("primaryRateSource is required");
        assertThat(priceMateriality.getPrimaryRateSource()).isSameAs(before);
    }

    @Test
    void shouldRejectANullPercentageInTheSetterAndKeepThePreviousOne() {
        PriceMateriality priceMateriality = new PriceMateriality(SampleValues.settlementRateOption(), List.of(SampleValues.settlementRateOption()), SampleValues.percentage());
        Percentage before = priceMateriality.getPercentage();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> priceMateriality.setPercentage(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("percentage is required");
        assertThat(priceMateriality.getPercentage()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheSecondaryRateSources() {
        PriceMateriality priceMateriality = new PriceMateriality(SampleValues.settlementRateOption(), List.of(SampleValues.settlementRateOption()), SampleValues.percentage());

        priceMateriality.setSecondaryRateSources(null);

        assertThat(priceMateriality.getSecondaryRateSources()).isEmpty();
    }

    @Test
    void shouldCopyTheSecondaryRateSources() {
        List<SettlementRateOption> source = new ArrayList<>(List.of(SampleValues.settlementRateOption()));
        PriceMateriality priceMateriality = new PriceMateriality(SampleValues.settlementRateOption(), source, SampleValues.percentage());
        source.add(SampleValues.settlementRateOption());

        assertThat(priceMateriality.getSecondaryRateSources()).hasSize(1);
        assertThatThrownBy(() -> priceMateriality.getSecondaryRateSources().add(SampleValues.settlementRateOption()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldHaveTheElementNamePriceMateriality() {
        PriceMateriality priceMateriality = new PriceMateriality(SampleValues.settlementRateOption(), null, SampleValues.percentage());

        assertThat(priceMateriality.elementName()).isEqualTo("priceMateriality");
        assertThatThrownBy(() -> priceMateriality.setElementName("dualExchangeRate"))
                .isInstanceOf(UnsupportedOperationException.class)
                .hasMessage("the element name of PriceMateriality is fixed");
    }
}
