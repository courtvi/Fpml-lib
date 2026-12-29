package org.fpml.shared;
/**
 * FpML complexType {@code SplitSettlement} (fpml-shared):
 * {@code splitSettlementAmount, beneficiaryBank?, beneficiary} (both of type {@code Routing}).
 */
public final class SplitSettlement {

    private Money splitSettlementAmount;
    private Routing beneficiaryBank;
    private Routing beneficiary;

    public SplitSettlement(Money splitSettlementAmount, Routing beneficiaryBank, Routing beneficiary) {
        if (splitSettlementAmount == null) {
            throw new IllegalArgumentException("splitSettlementAmount is required");
        }
        if (beneficiary == null) {
            throw new IllegalArgumentException("beneficiary is required");
        }
        this.splitSettlementAmount = splitSettlementAmount;
        this.beneficiaryBank = beneficiaryBank;
        this.beneficiary = beneficiary;
    }

    public Money getSplitSettlementAmount() { return splitSettlementAmount; }

    public Routing getBeneficiaryBank() { return beneficiaryBank; }

    public Routing getBeneficiary() { return beneficiary; }

    public void setSplitSettlementAmount(Money v) {
        if (v == null) {
            throw new IllegalArgumentException("splitSettlementAmount is required");
        }
        this.splitSettlementAmount = v;
    }

    public void setBeneficiaryBank(Routing v) {
        this.beneficiaryBank = v;
    }

    public void setBeneficiary(Routing v) {
        if (v == null) {
            throw new IllegalArgumentException("beneficiary is required");
        }
        this.beneficiary = v;
    }
}
