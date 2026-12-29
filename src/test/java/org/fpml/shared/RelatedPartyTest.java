package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RelatedPartyTest {

    @Test
    void shouldKeepEveryElement() {
        PartyReference partyReference = SampleValues.partyReference();
        AccountReference accountReference = SampleValues.accountReference();
        PartyRole role = SampleValues.partyRole();
        PartyRoleType type = SampleValues.partyRoleType();

        RelatedParty relatedParty = new RelatedParty(partyReference, accountReference, role, type);

        assertThat(relatedParty.getPartyReference()).isSameAs(partyReference);
        assertThat(relatedParty.getAccountReference()).isSameAs(accountReference);
        assertThat(relatedParty.getRole()).isSameAs(role);
        assertThat(relatedParty.getType()).isSameAs(type);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        RelatedParty relatedParty = new RelatedParty(SampleValues.partyReference(), null, SampleValues.partyRole(), null);

        assertThat(relatedParty.getAccountReference()).isNull();
        assertThat(relatedParty.getType()).isNull();
    }

    @Test
    void shouldRejectANullPartyReference() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new RelatedParty(null, SampleValues.accountReference(), SampleValues.partyRole(), SampleValues.partyRoleType()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("partyReference is required");
    }

    @Test
    void shouldRejectANullRole() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new RelatedParty(SampleValues.partyReference(), SampleValues.accountReference(), null, SampleValues.partyRoleType()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("role is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        RelatedParty relatedParty = new RelatedParty(SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.partyRole(), SampleValues.partyRoleType());
        PartyReference newPartyReference = SampleValues.partyReference();
        AccountReference newAccountReference = SampleValues.accountReference();
        PartyRole newRole = SampleValues.partyRole();
        PartyRoleType newType = SampleValues.partyRoleType();

        relatedParty.setPartyReference(newPartyReference);
        assertThat(relatedParty.getPartyReference()).isSameAs(newPartyReference);
        relatedParty.setAccountReference(newAccountReference);
        assertThat(relatedParty.getAccountReference()).isSameAs(newAccountReference);
        relatedParty.setRole(newRole);
        assertThat(relatedParty.getRole()).isSameAs(newRole);
        relatedParty.setType(newType);
        assertThat(relatedParty.getType()).isSameAs(newType);
    }

    @Test
    void shouldRejectANullPartyReferenceInTheSetterAndKeepThePreviousOne() {
        RelatedParty relatedParty = new RelatedParty(SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.partyRole(), SampleValues.partyRoleType());
        PartyReference before = relatedParty.getPartyReference();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> relatedParty.setPartyReference(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("partyReference is required");
        assertThat(relatedParty.getPartyReference()).isSameAs(before);
    }

    @Test
    void shouldRejectANullRoleInTheSetterAndKeepThePreviousOne() {
        RelatedParty relatedParty = new RelatedParty(SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.partyRole(), SampleValues.partyRoleType());
        PartyRole before = relatedParty.getRole();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> relatedParty.setRole(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("role is required");
        assertThat(relatedParty.getRole()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheAccountReference() {
        RelatedParty relatedParty = new RelatedParty(SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.partyRole(), SampleValues.partyRoleType());

        relatedParty.setAccountReference(null);

        assertThat(relatedParty.getAccountReference()).isNull();
    }

    @Test
    void shouldRemoveTheType() {
        RelatedParty relatedParty = new RelatedParty(SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.partyRole(), SampleValues.partyRoleType());

        relatedParty.setType(null);

        assertThat(relatedParty.getType()).isNull();
    }
}
