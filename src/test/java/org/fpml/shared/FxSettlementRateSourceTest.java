package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FxSettlementRateSourceTest {

    @Test
    void shouldKeepEveryElement() {
        FxInformationSource nonstandardSettlementRate = SampleValues.fxInformationSource();

        FxSettlementRateSource fxSettlementRateSource = new FxSettlementRateSource(null, nonstandardSettlementRate);

        assertThat(fxSettlementRateSource.getNonstandardSettlementRate()).isSameAs(nonstandardSettlementRate);
    }

    @Test
    void shouldRejectANullNonstandardSettlementRate() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxSettlementRateSource(null, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("exactly one of settlementRateOption, nonstandardSettlementRate is required");
    }

    @Test
    void shouldRejectSettlementRateOptionWithTheOtherChoice() {
        assertThatThrownBy(() -> new FxSettlementRateSource(SampleValues.settlementRateOption(), SampleValues.fxInformationSource()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("exactly one of settlementRateOption, nonstandardSettlementRate is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        FxSettlementRateSource fxSettlementRateSource = new FxSettlementRateSource(null, SampleValues.fxInformationSource());
        FxInformationSource newNonstandardSettlementRate = SampleValues.fxInformationSource();

        fxSettlementRateSource.setNonstandardSettlementRate(newNonstandardSettlementRate);
        assertThat(fxSettlementRateSource.getNonstandardSettlementRate()).isSameAs(newNonstandardSettlementRate);
    }

    @Test
    void shouldRemoveTheNonstandardSettlementRate() {
        FxSettlementRateSource fxSettlementRateSource = new FxSettlementRateSource(null, SampleValues.fxInformationSource());

        fxSettlementRateSource.setNonstandardSettlementRate(null);

        assertThat(fxSettlementRateSource.getNonstandardSettlementRate()).isNull();
    }
}
