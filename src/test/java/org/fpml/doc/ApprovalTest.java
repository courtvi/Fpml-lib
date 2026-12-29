package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.shared.NormalizedString;
import org.fpml.shared.PartyReference;
import org.fpml.shared.PersonId;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApprovalTest {

    @Test
    void shouldKeepEveryElement() {
        ApprovalType type = SampleValues.approvalType();
        NormalizedString status = SampleValues.normalizedString();
        PersonId approver = SampleValues.personId();
        PartyReference approvingPartyReference = SampleValues.partyReference();
        PartyReference approvedPartyReference = SampleValues.partyReference();
        ApprovalId approvalId = SampleValues.approvalId();

        Approval approval = new Approval(type, status, approver, approvingPartyReference, approvedPartyReference, approvalId);

        assertThat(approval.getType()).isSameAs(type);
        assertThat(approval.getStatus()).isSameAs(status);
        assertThat(approval.getApprover()).isSameAs(approver);
        assertThat(approval.getApprovingPartyReference()).isSameAs(approvingPartyReference);
        assertThat(approval.getApprovedPartyReference()).isSameAs(approvedPartyReference);
        assertThat(approval.getApprovalId()).isSameAs(approvalId);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        Approval approval = new Approval(SampleValues.approvalType(), SampleValues.normalizedString(), null, null, null, null);

        assertThat(approval.getApprover()).isNull();
        assertThat(approval.getApprovingPartyReference()).isNull();
        assertThat(approval.getApprovedPartyReference()).isNull();
        assertThat(approval.getApprovalId()).isNull();
    }

    @Test
    void shouldRejectANullType() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Approval(null, SampleValues.normalizedString(), SampleValues.personId(), SampleValues.partyReference(), SampleValues.partyReference(), SampleValues.approvalId()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("type is required");
    }

    @Test
    void shouldRejectANullStatus() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Approval(SampleValues.approvalType(), null, SampleValues.personId(), SampleValues.partyReference(), SampleValues.partyReference(), SampleValues.approvalId()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("status is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        Approval approval = new Approval(SampleValues.approvalType(), SampleValues.normalizedString(), SampleValues.personId(), SampleValues.partyReference(), SampleValues.partyReference(), SampleValues.approvalId());
        ApprovalType newType = SampleValues.approvalType();
        NormalizedString newStatus = SampleValues.normalizedString();
        PersonId newApprover = SampleValues.personId();
        PartyReference newApprovingPartyReference = SampleValues.partyReference();
        PartyReference newApprovedPartyReference = SampleValues.partyReference();
        ApprovalId newApprovalId = SampleValues.approvalId();

        approval.setType(newType);
        assertThat(approval.getType()).isSameAs(newType);
        approval.setStatus(newStatus);
        assertThat(approval.getStatus()).isSameAs(newStatus);
        approval.setApprover(newApprover);
        assertThat(approval.getApprover()).isSameAs(newApprover);
        approval.setApprovingPartyReference(newApprovingPartyReference);
        assertThat(approval.getApprovingPartyReference()).isSameAs(newApprovingPartyReference);
        approval.setApprovedPartyReference(newApprovedPartyReference);
        assertThat(approval.getApprovedPartyReference()).isSameAs(newApprovedPartyReference);
        approval.setApprovalId(newApprovalId);
        assertThat(approval.getApprovalId()).isSameAs(newApprovalId);
    }

    @Test
    void shouldRejectANullTypeInTheSetterAndKeepThePreviousOne() {
        Approval approval = new Approval(SampleValues.approvalType(), SampleValues.normalizedString(), SampleValues.personId(), SampleValues.partyReference(), SampleValues.partyReference(), SampleValues.approvalId());
        ApprovalType before = approval.getType();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> approval.setType(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("type is required");
        assertThat(approval.getType()).isSameAs(before);
    }

    @Test
    void shouldRejectANullStatusInTheSetterAndKeepThePreviousOne() {
        Approval approval = new Approval(SampleValues.approvalType(), SampleValues.normalizedString(), SampleValues.personId(), SampleValues.partyReference(), SampleValues.partyReference(), SampleValues.approvalId());
        NormalizedString before = approval.getStatus();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> approval.setStatus(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("status is required");
        assertThat(approval.getStatus()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheApprover() {
        Approval approval = new Approval(SampleValues.approvalType(), SampleValues.normalizedString(), SampleValues.personId(), SampleValues.partyReference(), SampleValues.partyReference(), SampleValues.approvalId());

        approval.setApprover(null);

        assertThat(approval.getApprover()).isNull();
    }

    @Test
    void shouldRemoveTheApprovingPartyReference() {
        Approval approval = new Approval(SampleValues.approvalType(), SampleValues.normalizedString(), SampleValues.personId(), SampleValues.partyReference(), SampleValues.partyReference(), SampleValues.approvalId());

        approval.setApprovingPartyReference(null);

        assertThat(approval.getApprovingPartyReference()).isNull();
    }

    @Test
    void shouldRemoveTheApprovedPartyReference() {
        Approval approval = new Approval(SampleValues.approvalType(), SampleValues.normalizedString(), SampleValues.personId(), SampleValues.partyReference(), SampleValues.partyReference(), SampleValues.approvalId());

        approval.setApprovedPartyReference(null);

        assertThat(approval.getApprovedPartyReference()).isNull();
    }

    @Test
    void shouldRemoveTheApprovalId() {
        Approval approval = new Approval(SampleValues.approvalType(), SampleValues.normalizedString(), SampleValues.personId(), SampleValues.partyReference(), SampleValues.partyReference(), SampleValues.approvalId());

        approval.setApprovalId(null);

        assertThat(approval.getApprovalId()).isNull();
    }
}
