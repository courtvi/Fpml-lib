package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SettlementInstructionTest {

    @Test
    void shouldKeepEveryElement() {
        SettlementMethod settlementMethod = SampleValues.settlementMethod();
        CorrespondentInformation correspondentInformation = SampleValues.correspondentInformation();
        List<IntermediaryInformation> intermediaryInformation = List.of(SampleValues.intermediaryInformation());
        Beneficiary beneficiaryBank = SampleValues.beneficiary();
        Beneficiary beneficiary = SampleValues.beneficiary();
        PartyReference depositoryPartyReference = SampleValues.partyReference();
        List<SplitSettlement> splitSettlements = List.of(SampleValues.splitSettlement());

        SettlementInstruction settlementInstruction = new SettlementInstruction(settlementMethod, correspondentInformation, intermediaryInformation, beneficiaryBank, beneficiary, depositoryPartyReference, splitSettlements);

        assertThat(settlementInstruction.getSettlementMethod()).isSameAs(settlementMethod);
        assertThat(settlementInstruction.getCorrespondentInformation()).isSameAs(correspondentInformation);
        assertThat(settlementInstruction.getIntermediaryInformation()).containsExactlyElementsOf(intermediaryInformation);
        assertThat(settlementInstruction.getBeneficiaryBank()).isSameAs(beneficiaryBank);
        assertThat(settlementInstruction.getBeneficiary()).isSameAs(beneficiary);
        assertThat(settlementInstruction.getDepositoryPartyReference()).isSameAs(depositoryPartyReference);
        assertThat(settlementInstruction.getSplitSettlements()).containsExactlyElementsOf(splitSettlements);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        SettlementInstruction settlementInstruction = new SettlementInstruction(null, null, null, null, SampleValues.beneficiary(), null, null);

        assertThat(settlementInstruction.getSettlementMethod()).isNull();
        assertThat(settlementInstruction.getCorrespondentInformation()).isNull();
        assertThat(settlementInstruction.getIntermediaryInformation()).isEmpty();
        assertThat(settlementInstruction.getBeneficiaryBank()).isNull();
        assertThat(settlementInstruction.getDepositoryPartyReference()).isNull();
        assertThat(settlementInstruction.getSplitSettlements()).isEmpty();
    }

    @Test
    void shouldRejectANullBeneficiary() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new SettlementInstruction(SampleValues.settlementMethod(), SampleValues.correspondentInformation(), List.of(SampleValues.intermediaryInformation()), SampleValues.beneficiary(), null, SampleValues.partyReference(), List.of(SampleValues.splitSettlement())))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("beneficiary is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        SettlementInstruction settlementInstruction = new SettlementInstruction(SampleValues.settlementMethod(), SampleValues.correspondentInformation(), List.of(SampleValues.intermediaryInformation()), SampleValues.beneficiary(), SampleValues.beneficiary(), SampleValues.partyReference(), List.of(SampleValues.splitSettlement()));
        SettlementMethod newSettlementMethod = SampleValues.settlementMethod();
        CorrespondentInformation newCorrespondentInformation = SampleValues.correspondentInformation();
        List<IntermediaryInformation> newIntermediaryInformation = List.of(SampleValues.intermediaryInformation());
        Beneficiary newBeneficiaryBank = SampleValues.beneficiary();
        Beneficiary newBeneficiary = SampleValues.beneficiary();
        PartyReference newDepositoryPartyReference = SampleValues.partyReference();
        List<SplitSettlement> newSplitSettlements = List.of(SampleValues.splitSettlement());

        settlementInstruction.setSettlementMethod(newSettlementMethod);
        assertThat(settlementInstruction.getSettlementMethod()).isSameAs(newSettlementMethod);
        settlementInstruction.setCorrespondentInformation(newCorrespondentInformation);
        assertThat(settlementInstruction.getCorrespondentInformation()).isSameAs(newCorrespondentInformation);
        settlementInstruction.setIntermediaryInformation(newIntermediaryInformation);
        assertThat(settlementInstruction.getIntermediaryInformation()).containsExactlyElementsOf(newIntermediaryInformation);
        settlementInstruction.setBeneficiaryBank(newBeneficiaryBank);
        assertThat(settlementInstruction.getBeneficiaryBank()).isSameAs(newBeneficiaryBank);
        settlementInstruction.setBeneficiary(newBeneficiary);
        assertThat(settlementInstruction.getBeneficiary()).isSameAs(newBeneficiary);
        settlementInstruction.setDepositoryPartyReference(newDepositoryPartyReference);
        assertThat(settlementInstruction.getDepositoryPartyReference()).isSameAs(newDepositoryPartyReference);
        settlementInstruction.setSplitSettlements(newSplitSettlements);
        assertThat(settlementInstruction.getSplitSettlements()).containsExactlyElementsOf(newSplitSettlements);
    }

    @Test
    void shouldRejectANullBeneficiaryInTheSetterAndKeepThePreviousOne() {
        SettlementInstruction settlementInstruction = new SettlementInstruction(SampleValues.settlementMethod(), SampleValues.correspondentInformation(), List.of(SampleValues.intermediaryInformation()), SampleValues.beneficiary(), SampleValues.beneficiary(), SampleValues.partyReference(), List.of(SampleValues.splitSettlement()));
        Beneficiary before = settlementInstruction.getBeneficiary();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> settlementInstruction.setBeneficiary(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("beneficiary is required");
        assertThat(settlementInstruction.getBeneficiary()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheSettlementMethod() {
        SettlementInstruction settlementInstruction = new SettlementInstruction(SampleValues.settlementMethod(), SampleValues.correspondentInformation(), List.of(SampleValues.intermediaryInformation()), SampleValues.beneficiary(), SampleValues.beneficiary(), SampleValues.partyReference(), List.of(SampleValues.splitSettlement()));

        settlementInstruction.setSettlementMethod(null);

        assertThat(settlementInstruction.getSettlementMethod()).isNull();
    }

    @Test
    void shouldRemoveTheCorrespondentInformation() {
        SettlementInstruction settlementInstruction = new SettlementInstruction(SampleValues.settlementMethod(), SampleValues.correspondentInformation(), List.of(SampleValues.intermediaryInformation()), SampleValues.beneficiary(), SampleValues.beneficiary(), SampleValues.partyReference(), List.of(SampleValues.splitSettlement()));

        settlementInstruction.setCorrespondentInformation(null);

        assertThat(settlementInstruction.getCorrespondentInformation()).isNull();
    }

    @Test
    void shouldRemoveTheIntermediaryInformation() {
        SettlementInstruction settlementInstruction = new SettlementInstruction(SampleValues.settlementMethod(), SampleValues.correspondentInformation(), List.of(SampleValues.intermediaryInformation()), SampleValues.beneficiary(), SampleValues.beneficiary(), SampleValues.partyReference(), List.of(SampleValues.splitSettlement()));

        settlementInstruction.setIntermediaryInformation(null);

        assertThat(settlementInstruction.getIntermediaryInformation()).isEmpty();
    }

    @Test
    void shouldRemoveTheBeneficiaryBank() {
        SettlementInstruction settlementInstruction = new SettlementInstruction(SampleValues.settlementMethod(), SampleValues.correspondentInformation(), List.of(SampleValues.intermediaryInformation()), SampleValues.beneficiary(), SampleValues.beneficiary(), SampleValues.partyReference(), List.of(SampleValues.splitSettlement()));

        settlementInstruction.setBeneficiaryBank(null);

        assertThat(settlementInstruction.getBeneficiaryBank()).isNull();
    }

    @Test
    void shouldRemoveTheDepositoryPartyReference() {
        SettlementInstruction settlementInstruction = new SettlementInstruction(SampleValues.settlementMethod(), SampleValues.correspondentInformation(), List.of(SampleValues.intermediaryInformation()), SampleValues.beneficiary(), SampleValues.beneficiary(), SampleValues.partyReference(), List.of(SampleValues.splitSettlement()));

        settlementInstruction.setDepositoryPartyReference(null);

        assertThat(settlementInstruction.getDepositoryPartyReference()).isNull();
    }

    @Test
    void shouldRemoveTheSplitSettlements() {
        SettlementInstruction settlementInstruction = new SettlementInstruction(SampleValues.settlementMethod(), SampleValues.correspondentInformation(), List.of(SampleValues.intermediaryInformation()), SampleValues.beneficiary(), SampleValues.beneficiary(), SampleValues.partyReference(), List.of(SampleValues.splitSettlement()));

        settlementInstruction.setSplitSettlements(null);

        assertThat(settlementInstruction.getSplitSettlements()).isEmpty();
    }

    @Test
    void shouldCopyTheIntermediaryInformation() {
        List<IntermediaryInformation> source = new ArrayList<>(List.of(SampleValues.intermediaryInformation()));
        SettlementInstruction settlementInstruction = new SettlementInstruction(SampleValues.settlementMethod(), SampleValues.correspondentInformation(), source, SampleValues.beneficiary(), SampleValues.beneficiary(), SampleValues.partyReference(), List.of(SampleValues.splitSettlement()));
        source.add(SampleValues.intermediaryInformation());

        assertThat(settlementInstruction.getIntermediaryInformation()).hasSize(1);
        assertThatThrownBy(() -> settlementInstruction.getIntermediaryInformation().add(SampleValues.intermediaryInformation()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldCopyTheSplitSettlements() {
        List<SplitSettlement> source = new ArrayList<>(List.of(SampleValues.splitSettlement()));
        SettlementInstruction settlementInstruction = new SettlementInstruction(SampleValues.settlementMethod(), SampleValues.correspondentInformation(), List.of(SampleValues.intermediaryInformation()), SampleValues.beneficiary(), SampleValues.beneficiary(), SampleValues.partyReference(), source);
        source.add(SampleValues.splitSettlement());

        assertThat(settlementInstruction.getSplitSettlements()).hasSize(1);
        assertThatThrownBy(() -> settlementInstruction.getSplitSettlements().add(SampleValues.splitSettlement()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
