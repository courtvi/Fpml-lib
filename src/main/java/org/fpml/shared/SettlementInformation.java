package org.fpml.shared;

import org.fpml.enums.StandardSettlementStyleEnum;

/**
 * FpML complexType {@code SettlementInformation} (fpml-shared): choice
 * {@code standardSettlementStyle | settlementInstruction}.
 */
public final class SettlementInformation {

    private StandardSettlementStyleEnum standardSettlementStyle;
    private SettlementInstruction settlementInstruction;

     public SettlementInformation(StandardSettlementStyleEnum standardSettlementStyle, SettlementInstruction settlementInstruction) {
        if ((standardSettlementStyle != null ? 1 : 0) + (settlementInstruction != null ? 1 : 0) != 1) {
            throw new IllegalArgumentException("exactly one of standardSettlementStyle, settlementInstruction is required");
        }
        this.standardSettlementStyle = standardSettlementStyle;
        this.settlementInstruction = settlementInstruction;
    }

    public StandardSettlementStyleEnum getStandardSettlementStyle() { return standardSettlementStyle; }

    public SettlementInstruction getSettlementInstruction() { return settlementInstruction; }

    public void setStandardSettlementStyle(StandardSettlementStyleEnum v) {
        this.standardSettlementStyle = v;
    }

    public void setSettlementInstruction(SettlementInstruction v) {
        this.settlementInstruction = v;
    }

}
