package org.fpml.doc;

import org.fpml.shared.NormalizedString;
import org.fpml.shared.PartyReference;
import org.fpml.shared.PersonId;

/**
 * <pre>{@code
 * <xsd:complexType name="Approval">
 *   <xsd:sequence>
 *     <xsd:element name="type" type="ApprovalType"/>
 *     <xsd:element name="status" type="NormalizedString"/>
 *     <xsd:element name="approver" type="PersonId" minOccurs="0"/>
 *     <xsd:element name="approvingPartyReference" type="PartyReference" minOccurs="0"/>
 *     <xsd:element name="approvedPartyReference" type="PartyReference" minOccurs="0"/>
 *     <xsd:element name="approvalId" type="ApprovalId" minOccurs="0"/>
 *   </xsd:sequence>
 * </xsd:complexType>
 * }</pre>
 * A specific approval state in the workflow.
 */
public final class Approval {

    private ApprovalType type;
    private NormalizedString status;
    private PersonId approver;
    private PartyReference approvingPartyReference;
    private PartyReference approvedPartyReference;
    private ApprovalId approvalId;

    public Approval(
            ApprovalType type,
            NormalizedString status,
            PersonId approver,
            PartyReference approvingPartyReference,
            PartyReference approvedPartyReference,
            ApprovalId approvalId) {
        if (type == null) throw new IllegalArgumentException("type is required");
        if (status == null) throw new IllegalArgumentException("status is required");
        this.type = type;
        this.status = status;
        this.approver = approver;
        this.approvingPartyReference = approvingPartyReference;
        this.approvedPartyReference = approvedPartyReference;
        this.approvalId = approvalId;
    }

    public ApprovalType getType() {
        return type;
    }

    public void setType(ApprovalType v) {
        if (v == null) throw new IllegalArgumentException("type is required");
        this.type = v;
    }

    public NormalizedString getStatus() {
        return status;
    }

    public void setStatus(NormalizedString v) {
        if (v == null) throw new IllegalArgumentException("status is required");
        this.status = v;
    }

    public PersonId getApprover() {
        return approver;
    }

    public void setApprover(PersonId v) {
        this.approver = v;
    }

    public PartyReference getApprovingPartyReference() {
        return approvingPartyReference;
    }

    public void setApprovingPartyReference(PartyReference v) {
        this.approvingPartyReference = v;
    }

    public PartyReference getApprovedPartyReference() {
        return approvedPartyReference;
    }

    public void setApprovedPartyReference(PartyReference v) {
        this.approvedPartyReference = v;
    }

    public ApprovalId getApprovalId() {
        return approvalId;
    }

    public void setApprovalId(ApprovalId v) {
        this.approvalId = v;
    }
}
