package org.fpml.shared;

/**
 * FpML complexType {@code FxRateSourceFixing} (fpml-shared): {@code settlementRateSource, fixingDate}.
 */
public final class FxRateSourceFixing {

    private FxSettlementRateSource settlementRateSource;
    private AdjustableDate fixingDate;

    public FxRateSourceFixing(FxSettlementRateSource settlementRateSource, AdjustableDate fixingDate) {
        if (settlementRateSource == null) {
            throw new IllegalArgumentException("settlementRateSource is required");
        }
        if (fixingDate == null) {
            throw new IllegalArgumentException("fixingDate is required");
        }
        this.settlementRateSource = settlementRateSource;
        this.fixingDate = fixingDate;
    }

    public FxSettlementRateSource getSettlementRateSource() { return settlementRateSource; }

    public AdjustableDate getFixingDate() { return fixingDate; }

    public void setSettlementRateSource(FxSettlementRateSource v) {
        if (v == null) {
            throw new IllegalArgumentException("settlementRateSource is required");
        }
        this.settlementRateSource = v;
    }

    public void setFixingDate(AdjustableDate v) {
        if (v == null) {
            throw new IllegalArgumentException("fixingDate is required");
        }
        this.fixingDate = v;
    }
}
