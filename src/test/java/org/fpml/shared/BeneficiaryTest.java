package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BeneficiaryTest {

    @Test
    void shouldKeepEveryElement() {
        Routing routing = SampleValues.routing();
        PartyReference beneficiaryPartyReference = SampleValues.partyReference();

        Beneficiary beneficiary = new Beneficiary(routing, beneficiaryPartyReference);

        assertThat(beneficiary.getRouting()).isSameAs(routing);
        assertThat(beneficiary.getBeneficiaryPartyReference()).isSameAs(beneficiaryPartyReference);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        Beneficiary beneficiary = new Beneficiary(SampleValues.routing(), null);

        assertThat(beneficiary.getBeneficiaryPartyReference()).isNull();
    }

    @Test
    void shouldRejectANullRouting() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Beneficiary(null, SampleValues.partyReference()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("routing is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        Beneficiary beneficiary = new Beneficiary(SampleValues.routing(), SampleValues.partyReference());
        Routing newRouting = SampleValues.routing();
        PartyReference newBeneficiaryPartyReference = SampleValues.partyReference();

        beneficiary.setRouting(newRouting);
        assertThat(beneficiary.getRouting()).isSameAs(newRouting);
        beneficiary.setBeneficiaryPartyReference(newBeneficiaryPartyReference);
        assertThat(beneficiary.getBeneficiaryPartyReference()).isSameAs(newBeneficiaryPartyReference);
    }

    @Test
    void shouldRejectANullRoutingInTheSetterAndKeepThePreviousOne() {
        Beneficiary beneficiary = new Beneficiary(SampleValues.routing(), SampleValues.partyReference());
        Routing before = beneficiary.getRouting();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> beneficiary.setRouting(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("routing is required");
        assertThat(beneficiary.getRouting()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheBeneficiaryPartyReference() {
        Beneficiary beneficiary = new Beneficiary(SampleValues.routing(), SampleValues.partyReference());

        beneficiary.setBeneficiaryPartyReference(null);

        assertThat(beneficiary.getBeneficiaryPartyReference()).isNull();
    }
}
