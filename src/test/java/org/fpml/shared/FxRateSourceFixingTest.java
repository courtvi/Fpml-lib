package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FxRateSourceFixingTest {

    @Test
    void shouldKeepEveryElement() {
        FxSettlementRateSource settlementRateSource = SampleValues.fxSettlementRateSource();
        AdjustableDate fixingDate = SampleValues.adjustableDate();

        FxRateSourceFixing fxRateSourceFixing = new FxRateSourceFixing(settlementRateSource, fixingDate);

        assertThat(fxRateSourceFixing.getSettlementRateSource()).isSameAs(settlementRateSource);
        assertThat(fxRateSourceFixing.getFixingDate()).isSameAs(fixingDate);
    }

    @Test
    void shouldRejectANullSettlementRateSource() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxRateSourceFixing(null, SampleValues.adjustableDate()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("settlementRateSource is required");
    }

    @Test
    void shouldRejectANullFixingDate() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxRateSourceFixing(SampleValues.fxSettlementRateSource(), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("fixingDate is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        FxRateSourceFixing fxRateSourceFixing = new FxRateSourceFixing(SampleValues.fxSettlementRateSource(), SampleValues.adjustableDate());
        FxSettlementRateSource newSettlementRateSource = SampleValues.fxSettlementRateSource();
        AdjustableDate newFixingDate = SampleValues.adjustableDate();

        fxRateSourceFixing.setSettlementRateSource(newSettlementRateSource);
        assertThat(fxRateSourceFixing.getSettlementRateSource()).isSameAs(newSettlementRateSource);
        fxRateSourceFixing.setFixingDate(newFixingDate);
        assertThat(fxRateSourceFixing.getFixingDate()).isSameAs(newFixingDate);
    }

    @Test
    void shouldRejectANullSettlementRateSourceInTheSetterAndKeepThePreviousOne() {
        FxRateSourceFixing fxRateSourceFixing = new FxRateSourceFixing(SampleValues.fxSettlementRateSource(), SampleValues.adjustableDate());
        FxSettlementRateSource before = fxRateSourceFixing.getSettlementRateSource();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> fxRateSourceFixing.setSettlementRateSource(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("settlementRateSource is required");
        assertThat(fxRateSourceFixing.getSettlementRateSource()).isSameAs(before);
    }

    @Test
    void shouldRejectANullFixingDateInTheSetterAndKeepThePreviousOne() {
        FxRateSourceFixing fxRateSourceFixing = new FxRateSourceFixing(SampleValues.fxSettlementRateSource(), SampleValues.adjustableDate());
        AdjustableDate before = fxRateSourceFixing.getFixingDate();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> fxRateSourceFixing.setFixingDate(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("fixingDate is required");
        assertThat(fxRateSourceFixing.getFixingDate()).isSameAs(before);
    }
}
