package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FxCashSettlementTest {

    @Test
    void shouldKeepEveryElement() {
        Currency settlementCurrency = SampleValues.currency();
        Currency referenceCurrency = SampleValues.currency();
        PositiveMoney notionalAmount = SampleValues.positiveMoney();
        List<FxRateSourceFixing> rateSourceFixings = List.of(SampleValues.fxRateSourceFixing());
        AdjustableDate settlementDate = SampleValues.adjustableDate();

        FxCashSettlement fxCashSettlement = new FxCashSettlement(settlementCurrency, referenceCurrency, notionalAmount, null, rateSourceFixings, settlementDate);

        assertThat(fxCashSettlement.getSettlementCurrency()).isSameAs(settlementCurrency);
        assertThat(fxCashSettlement.getReferenceCurrency()).isSameAs(referenceCurrency);
        assertThat(fxCashSettlement.getNotionalAmount()).isSameAs(notionalAmount);
        assertThat(fxCashSettlement.getRateSourceFixings()).containsExactlyElementsOf(rateSourceFixings);
        assertThat(fxCashSettlement.getSettlementDate()).isSameAs(settlementDate);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        FxCashSettlement fxCashSettlement = new FxCashSettlement(SampleValues.currency(), null, null, null, null, null);

        assertThat(fxCashSettlement.getReferenceCurrency()).isNull();
        assertThat(fxCashSettlement.getNotionalAmount()).isNull();
        assertThat(fxCashSettlement.getFixings()).isEmpty();
        assertThat(fxCashSettlement.getRateSourceFixings()).isEmpty();
        assertThat(fxCashSettlement.getSettlementDate()).isNull();
    }

    @Test
    void shouldRejectANullSettlementCurrency() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxCashSettlement(null, SampleValues.currency(), SampleValues.positiveMoney(), null, List.of(SampleValues.fxRateSourceFixing()), SampleValues.adjustableDate()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("settlementCurrency is required");
    }

    @Test
    void shouldRejectFixingsWithTheOtherChoice() {
        assertThatThrownBy(() -> new FxCashSettlement(SampleValues.currency(), SampleValues.currency(), SampleValues.positiveMoney(), List.of(SampleValues.fxFixing()), List.of(SampleValues.fxRateSourceFixing()), SampleValues.adjustableDate()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("fixing and rateSourceFixing are mutually exclusive");
    }

    @Test
    void shouldReplaceEveryElement() {
        FxCashSettlement fxCashSettlement = new FxCashSettlement(SampleValues.currency(), SampleValues.currency(), SampleValues.positiveMoney(), null, List.of(SampleValues.fxRateSourceFixing()), SampleValues.adjustableDate());
        Currency newSettlementCurrency = SampleValues.currency();
        Currency newReferenceCurrency = SampleValues.currency();
        PositiveMoney newNotionalAmount = SampleValues.positiveMoney();
        List<FxRateSourceFixing> newRateSourceFixings = List.of(SampleValues.fxRateSourceFixing());
        AdjustableDate newSettlementDate = SampleValues.adjustableDate();

        fxCashSettlement.setSettlementCurrency(newSettlementCurrency);
        assertThat(fxCashSettlement.getSettlementCurrency()).isSameAs(newSettlementCurrency);
        fxCashSettlement.setReferenceCurrency(newReferenceCurrency);
        assertThat(fxCashSettlement.getReferenceCurrency()).isSameAs(newReferenceCurrency);
        fxCashSettlement.setNotionalAmount(newNotionalAmount);
        assertThat(fxCashSettlement.getNotionalAmount()).isSameAs(newNotionalAmount);
        fxCashSettlement.setRateSourceFixings(newRateSourceFixings);
        assertThat(fxCashSettlement.getRateSourceFixings()).containsExactlyElementsOf(newRateSourceFixings);
        fxCashSettlement.setSettlementDate(newSettlementDate);
        assertThat(fxCashSettlement.getSettlementDate()).isSameAs(newSettlementDate);
    }

    @Test
    void shouldRejectANullSettlementCurrencyInTheSetterAndKeepThePreviousOne() {
        FxCashSettlement fxCashSettlement = new FxCashSettlement(SampleValues.currency(), SampleValues.currency(), SampleValues.positiveMoney(), null, List.of(SampleValues.fxRateSourceFixing()), SampleValues.adjustableDate());
        Currency before = fxCashSettlement.getSettlementCurrency();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> fxCashSettlement.setSettlementCurrency(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("settlementCurrency is required");
        assertThat(fxCashSettlement.getSettlementCurrency()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheReferenceCurrency() {
        FxCashSettlement fxCashSettlement = new FxCashSettlement(SampleValues.currency(), SampleValues.currency(), SampleValues.positiveMoney(), null, List.of(SampleValues.fxRateSourceFixing()), SampleValues.adjustableDate());

        fxCashSettlement.setReferenceCurrency(null);

        assertThat(fxCashSettlement.getReferenceCurrency()).isNull();
    }

    @Test
    void shouldRemoveTheNotionalAmount() {
        FxCashSettlement fxCashSettlement = new FxCashSettlement(SampleValues.currency(), SampleValues.currency(), SampleValues.positiveMoney(), null, List.of(SampleValues.fxRateSourceFixing()), SampleValues.adjustableDate());

        fxCashSettlement.setNotionalAmount(null);

        assertThat(fxCashSettlement.getNotionalAmount()).isNull();
    }

    @Test
    void shouldRemoveTheRateSourceFixings() {
        FxCashSettlement fxCashSettlement = new FxCashSettlement(SampleValues.currency(), SampleValues.currency(), SampleValues.positiveMoney(), null, List.of(SampleValues.fxRateSourceFixing()), SampleValues.adjustableDate());

        fxCashSettlement.setRateSourceFixings(null);

        assertThat(fxCashSettlement.getRateSourceFixings()).isEmpty();
    }

    @Test
    void shouldRemoveTheSettlementDate() {
        FxCashSettlement fxCashSettlement = new FxCashSettlement(SampleValues.currency(), SampleValues.currency(), SampleValues.positiveMoney(), null, List.of(SampleValues.fxRateSourceFixing()), SampleValues.adjustableDate());

        fxCashSettlement.setSettlementDate(null);

        assertThat(fxCashSettlement.getSettlementDate()).isNull();
    }

    @Test
    void shouldCopyTheRateSourceFixings() {
        List<FxRateSourceFixing> source = new ArrayList<>(List.of(SampleValues.fxRateSourceFixing()));
        FxCashSettlement fxCashSettlement = new FxCashSettlement(SampleValues.currency(), SampleValues.currency(), SampleValues.positiveMoney(), null, source, SampleValues.adjustableDate());
        source.add(SampleValues.fxRateSourceFixing());

        assertThat(fxCashSettlement.getRateSourceFixings()).hasSize(1);
        assertThatThrownBy(() -> fxCashSettlement.getRateSourceFixings().add(SampleValues.fxRateSourceFixing()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
