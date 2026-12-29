package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.enums.StandardSettlementStyleEnum;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SettlementInformationTest {

    @Test
    void shouldKeepEveryElement() {
        SettlementInstruction settlementInstruction = SampleValues.settlementInstruction();

        SettlementInformation settlementInformation = new SettlementInformation(null, settlementInstruction);

        assertThat(settlementInformation.getSettlementInstruction()).isSameAs(settlementInstruction);
    }

    @Test
    void shouldRejectANullSettlementInstruction() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new SettlementInformation(null, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("exactly one of standardSettlementStyle, settlementInstruction is required");
    }

    @Test
    void shouldRejectStandardSettlementStyleWithTheOtherChoice() {
        assertThatThrownBy(() -> new SettlementInformation(StandardSettlementStyleEnum.STANDARD, SampleValues.settlementInstruction()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("exactly one of standardSettlementStyle, settlementInstruction is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        SettlementInformation settlementInformation = new SettlementInformation(null, SampleValues.settlementInstruction());
        SettlementInstruction newSettlementInstruction = SampleValues.settlementInstruction();

        settlementInformation.setSettlementInstruction(newSettlementInstruction);
        assertThat(settlementInformation.getSettlementInstruction()).isSameAs(newSettlementInstruction);
    }

    @Test
    void shouldRemoveTheSettlementInstruction() {
        SettlementInformation settlementInformation = new SettlementInformation(null, SampleValues.settlementInstruction());

        settlementInformation.setSettlementInstruction(null);

        assertThat(settlementInformation.getSettlementInstruction()).isNull();
    }
}
