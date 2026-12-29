package org.fpml.shared;

import java.net.URI;

/**
 * <pre>{@code
 * <xsd:complexType name="PartyRole">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="partyRoleScheme" type="NonEmptyURI"
 *                      default="http://www.fpml.org/coding-scheme/party-role"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * A type describing a role played by a party in one or more transactions. Examples include roles such as guarantor,
 * custodian, confirmation service provider, etc. This can be extended to provide custom roles.
 */
public final class PartyRole {

    private Scheme value;
    private NonEmptyURI partyRoleScheme;

    public PartyRole(Scheme value) {
        if (value == null) {
            throw new IllegalArgumentException("partyRole value must not be null");
        }
        this.partyRoleScheme = new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/party-role"));
        this.value = value;
    }

    public PartyRole(Scheme value, NonEmptyURI partyRoleScheme) {
        this(value);
        this.partyRoleScheme = partyRoleScheme;
    }

    public Scheme getPartyRole() {
        return value;
    }

    public void setPartyRole(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("partyRole value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getPartyRoleScheme() {
        return partyRoleScheme;
    }

    public void setPartyRoleScheme(NonEmptyURI v) {
        this.partyRoleScheme = v;
    }
}