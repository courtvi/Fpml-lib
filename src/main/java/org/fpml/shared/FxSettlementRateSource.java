package org.fpml.shared;

/**
 * FpML complexType {@code FxSettlementRateSource} (fpml-shared): choice
 * {@code settlementRateOption | nonstandardSettlementRate}.
 */
public final class FxSettlementRateSource {

    private SettlementRateOption settlementRateOption;
    private FxInformationSource nonstandardSettlementRate;

     public FxSettlementRateSource(SettlementRateOption settlementRateOption, FxInformationSource nonstandardSettlementRate) {
        if ((settlementRateOption != null ? 1 : 0) + (nonstandardSettlementRate != null ? 1 : 0) != 1) {
            throw new IllegalArgumentException("exactly one of settlementRateOption, nonstandardSettlementRate is required");
        }
        this.settlementRateOption = settlementRateOption;
        this.nonstandardSettlementRate = nonstandardSettlementRate;
    }

    public SettlementRateOption getSettlementRateOption() { return settlementRateOption; }

    public FxInformationSource getNonstandardSettlementRate() { return nonstandardSettlementRate; }

    public void setSettlementRateOption(SettlementRateOption v) {
        this.settlementRateOption = v;
    }

    public void setNonstandardSettlementRate(FxInformationSource v) {
        this.nonstandardSettlementRate = v;
    }

}
