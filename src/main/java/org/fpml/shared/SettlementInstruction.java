package org.fpml.shared;

import java.util.List;
/**
 * FpML complexType {@code SettlementInstruction} (fpml-shared):
 * <pre>
 * settlementMethod?, correspondentInformation?, intermediaryInformation*,
 * beneficiaryBank?, beneficiary, depositoryPartyReference?, splitSettlement*
 * </pre>
 */
public final class SettlementInstruction {

    private SettlementMethod settlementMethod;
    private CorrespondentInformation correspondentInformation;
    private List<IntermediaryInformation> intermediaryInformation;
    private Beneficiary beneficiaryBank;
    private Beneficiary beneficiary;
    private PartyReference depositoryPartyReference;
    private List<SplitSettlement> splitSettlements;

    public SettlementInstruction(
            SettlementMethod settlementMethod,
            CorrespondentInformation correspondentInformation,
            List<IntermediaryInformation> intermediaryInformation,
            Beneficiary beneficiaryBank,
            Beneficiary beneficiary,
            PartyReference depositoryPartyReference,
            List<SplitSettlement> splitSettlements) {
        intermediaryInformation = intermediaryInformation == null ? List.of() : intermediaryInformation;
        splitSettlements = splitSettlements == null ? List.of() : splitSettlements;
        if (beneficiary == null) {
            throw new IllegalArgumentException("beneficiary is required");
        }
        this.settlementMethod = settlementMethod;
        this.correspondentInformation = correspondentInformation;
        this.intermediaryInformation = List.copyOf(intermediaryInformation);
        this.beneficiaryBank = beneficiaryBank;
        this.beneficiary = beneficiary;
        this.depositoryPartyReference = depositoryPartyReference;
        this.splitSettlements = List.copyOf(splitSettlements);
    }

    public SettlementMethod getSettlementMethod() { return settlementMethod; }

    public CorrespondentInformation getCorrespondentInformation() { return correspondentInformation; }

    public List<IntermediaryInformation> getIntermediaryInformation() { return intermediaryInformation; }

    public Beneficiary getBeneficiaryBank() { return beneficiaryBank; }

    public Beneficiary getBeneficiary() { return beneficiary; }

    public PartyReference getDepositoryPartyReference() { return depositoryPartyReference; }

    public List<SplitSettlement> getSplitSettlements() { return splitSettlements; }

    public void setSettlementMethod(SettlementMethod v) {
        this.settlementMethod = v;
    }

    public void setCorrespondentInformation(CorrespondentInformation v) {
        this.correspondentInformation = v;
    }

    public void setIntermediaryInformation(List<IntermediaryInformation> v) {
        this.intermediaryInformation = v == null ? List.of() : List.copyOf(v);
    }

    public void setBeneficiaryBank(Beneficiary v) {
        this.beneficiaryBank = v;
    }

    public void setBeneficiary(Beneficiary v) {
        if (v == null) {
            throw new IllegalArgumentException("beneficiary is required");
        }
        this.beneficiary = v;
    }

    public void setDepositoryPartyReference(PartyReference v) {
        this.depositoryPartyReference = v;
    }

    public void setSplitSettlements(List<SplitSettlement> v) {
        this.splitSettlements = v == null ? List.of() : List.copyOf(v);
    }
}
