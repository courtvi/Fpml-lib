package org.fpml.shared;

import java.util.List;
/**
 * <pre>{@code
 * <xsd:complexType name="OnBehalfOf">
 *   <xsd:sequence>
 *     <xsd:element name="partyReference" type="PartyReference"/>
 *     <xsd:element name="accountReference" type="AccountReference" minOccurs="0" maxOccurs="unbounded"/>
 *   </xsd:sequence>
 * </xsd:complexType>
 * }</pre>
 */
public final class OnBehalfOf {

    private PartyReference partyReference;
    private List<AccountReference> accountReferences;

    public OnBehalfOf(PartyReference partyReference, List<AccountReference> accountReferences) {
        if (partyReference == null) {
            throw new IllegalArgumentException("partyReference is required");
        }
        this.partyReference = partyReference;
        this.accountReferences = accountReferences == null ? List.of() : List.copyOf(accountReferences);
    }

    public PartyReference getPartyReference() { return partyReference; }

    public List<AccountReference> getAccountReferences() { return accountReferences; }

    public void setPartyReference(PartyReference v) {
        if (v == null) {
            throw new IllegalArgumentException("partyReference is required");
        }
        this.partyReference = v;
    }

    public void setAccountReferences(List<AccountReference> v) {
        this.accountReferences = v == null ? List.of() : List.copyOf(v);
    }

}
