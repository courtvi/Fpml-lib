package org.fpml.shared;

import java.util.List;

/**
 * FpML complexType {@code FxCashSettlement} (fpml-shared), used by {@code nonDeliverableSettlement}:
 * <pre>
 * settlementCurrency, referenceCurrency?, notionalAmount?,
 * (fixing+ | rateSourceFixing+)?, settlementDate?
 * </pre>
 */
public final class FxCashSettlement {

    private Currency settlementCurrency;
    private Currency referenceCurrency;
    private PositiveMoney notionalAmount;
    private List<FxFixing> fixings;
    private List<FxRateSourceFixing> rateSourceFixings;
    private AdjustableDate settlementDate;

    public FxCashSettlement(
            Currency settlementCurrency,
            Currency referenceCurrency,
            PositiveMoney notionalAmount,
            List<FxFixing> fixings,
            List<FxRateSourceFixing> rateSourceFixings,
            AdjustableDate settlementDate) {
        fixings = fixings == null ? List.of() : fixings;
        rateSourceFixings = rateSourceFixings == null ? List.of() : rateSourceFixings;
        if (settlementCurrency == null) {
            throw new IllegalArgumentException("settlementCurrency is required");
        }
        if (!fixings.isEmpty() && !rateSourceFixings.isEmpty()) {
            throw new IllegalArgumentException("fixing and rateSourceFixing are mutually exclusive");
        }
        this.settlementCurrency = settlementCurrency;
        this.referenceCurrency = referenceCurrency;
        this.notionalAmount = notionalAmount;
        this.fixings = List.copyOf(fixings);
        this.rateSourceFixings = List.copyOf(rateSourceFixings);
        this.settlementDate = settlementDate;
    }

    public Currency getSettlementCurrency() { return settlementCurrency; }

    public Currency getReferenceCurrency() { return referenceCurrency; }

    public PositiveMoney getNotionalAmount() { return notionalAmount; }

    public List<FxFixing> getFixings() { return fixings; }

    public List<FxRateSourceFixing> getRateSourceFixings() { return rateSourceFixings; }

    public AdjustableDate getSettlementDate() { return settlementDate; }

    public void setSettlementCurrency(Currency v) {
        if (v == null) {
            throw new IllegalArgumentException("settlementCurrency is required");
        }
        this.settlementCurrency = v;
    }

    public void setReferenceCurrency(Currency v) {
        this.referenceCurrency = v;
    }

    public void setNotionalAmount(PositiveMoney v) {
        this.notionalAmount = v;
    }

    public void setFixings(List<FxFixing> v) {
        this.fixings = v == null ? List.of() : List.copyOf(v);
    }

    public void setRateSourceFixings(List<FxRateSourceFixing> v) {
        this.rateSourceFixings = v == null ? List.of() : List.copyOf(v);
    }

    public void setSettlementDate(AdjustableDate v) {
        this.settlementDate = v;
    }
}
