package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SplitSettlementTest {

    @Test
    void shouldKeepEveryElement() {
        Money splitSettlementAmount = SampleValues.money();
        Routing beneficiaryBank = SampleValues.routing();
        Routing beneficiary = SampleValues.routing();

        SplitSettlement splitSettlement = new SplitSettlement(splitSettlementAmount, beneficiaryBank, beneficiary);

        assertThat(splitSettlement.getSplitSettlementAmount()).isSameAs(splitSettlementAmount);
        assertThat(splitSettlement.getBeneficiaryBank()).isSameAs(beneficiaryBank);
        assertThat(splitSettlement.getBeneficiary()).isSameAs(beneficiary);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        SplitSettlement splitSettlement = new SplitSettlement(SampleValues.money(), null, SampleValues.routing());

        assertThat(splitSettlement.getBeneficiaryBank()).isNull();
    }

    @Test
    void shouldRejectANullSplitSettlementAmount() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new SplitSettlement(null, SampleValues.routing(), SampleValues.routing()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("splitSettlementAmount is required");
    }

    @Test
    void shouldRejectANullBeneficiary() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new SplitSettlement(SampleValues.money(), SampleValues.routing(), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("beneficiary is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        SplitSettlement splitSettlement = new SplitSettlement(SampleValues.money(), SampleValues.routing(), SampleValues.routing());
        Money newSplitSettlementAmount = SampleValues.money();
        Routing newBeneficiaryBank = SampleValues.routing();
        Routing newBeneficiary = SampleValues.routing();

        splitSettlement.setSplitSettlementAmount(newSplitSettlementAmount);
        assertThat(splitSettlement.getSplitSettlementAmount()).isSameAs(newSplitSettlementAmount);
        splitSettlement.setBeneficiaryBank(newBeneficiaryBank);
        assertThat(splitSettlement.getBeneficiaryBank()).isSameAs(newBeneficiaryBank);
        splitSettlement.setBeneficiary(newBeneficiary);
        assertThat(splitSettlement.getBeneficiary()).isSameAs(newBeneficiary);
    }

    @Test
    void shouldRejectANullSplitSettlementAmountInTheSetterAndKeepThePreviousOne() {
        SplitSettlement splitSettlement = new SplitSettlement(SampleValues.money(), SampleValues.routing(), SampleValues.routing());
        Money before = splitSettlement.getSplitSettlementAmount();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> splitSettlement.setSplitSettlementAmount(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("splitSettlementAmount is required");
        assertThat(splitSettlement.getSplitSettlementAmount()).isSameAs(before);
    }

    @Test
    void shouldRejectANullBeneficiaryInTheSetterAndKeepThePreviousOne() {
        SplitSettlement splitSettlement = new SplitSettlement(SampleValues.money(), SampleValues.routing(), SampleValues.routing());
        Routing before = splitSettlement.getBeneficiary();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> splitSettlement.setBeneficiary(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("beneficiary is required");
        assertThat(splitSettlement.getBeneficiary()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheBeneficiaryBank() {
        SplitSettlement splitSettlement = new SplitSettlement(SampleValues.money(), SampleValues.routing(), SampleValues.routing());

        splitSettlement.setBeneficiaryBank(null);

        assertThat(splitSettlement.getBeneficiaryBank()).isNull();
    }
}
