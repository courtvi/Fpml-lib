package org.fpml.shared;

/**
 * <pre>{@code
 * <xsd:complexType name="RelatedParty">
 *   <xsd:sequence>
 *     <xsd:group ref="PartyAndAccountReferences.model"/>
 *     <xsd:element name="role" type="PartyRole"/>
 *     <xsd:element name="type" type="PartyRoleType" minOccurs="0"/>
 *   </xsd:sequence>
 * </xsd:complexType>
 * }</pre>
 */
public final class RelatedParty {

    private PartyReference partyReference;
    private AccountReference accountReference;
    private PartyRole role;
    private PartyRoleType type;

    public RelatedParty(PartyReference partyReference, AccountReference accountReference,
                        PartyRole role, PartyRoleType type) {
        if (partyReference == null) throw new IllegalArgumentException("partyReference is required");
        if (role == null) throw new IllegalArgumentException("role is required");
        this.partyReference = partyReference;
        this.accountReference = accountReference;
        this.role = role;
        this.type = type;
    }

    public PartyReference getPartyReference() {
        return partyReference;
    }

    public void setPartyReference(PartyReference v) {
        if (v == null) throw new IllegalArgumentException("partyReference is required");
        this.partyReference = v;
    }

    public AccountReference getAccountReference() {
        return accountReference;
    }

    public void setAccountReference(AccountReference v) {
        this.accountReference = v;
    }

    public PartyRole getRole() {
        return role;
    }

    public void setRole(PartyRole v) {
        if (v == null) throw new IllegalArgumentException("role is required");
        this.role = v;
    }

    public PartyRoleType getType() {
        return type;
    }

    public void setType(PartyRoleType v) {
        this.type = v;
    }
}