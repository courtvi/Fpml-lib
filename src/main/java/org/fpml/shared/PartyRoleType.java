package org.fpml.shared;

import java.net.URI;

/**
 * <pre>{@code
 * <xsd:complexType name="PartyRoleType">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="partyRoleTypeScheme" type="NonEmptyURI"
 *                      default="http://www.fpml.org/coding-scheme/party-role-type"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * A type refining the role a role played by a party in one or more transactions. Examples include "AllPositions" and
 * "SomePositions" for Guarantor. This can be extended to provide custom types.
 */
public final class PartyRoleType {

    private Scheme value;
    private NonEmptyURI partyRoleTypeScheme;

    public PartyRoleType(Scheme value) {
        if (value == null) {
            throw new IllegalArgumentException("partyRoleType value must not be null");
        }
        this.partyRoleTypeScheme = new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/party-role-type"));
        this.value = value;
    }

    public PartyRoleType(Scheme value, NonEmptyURI partyRoleTypeScheme) {
        this(value);
        this.partyRoleTypeScheme = partyRoleTypeScheme;
    }

    public Scheme getPartyRoleType() {
        return value;
    }

    public void setPartyRoleType(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("partyRoleType value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getPartyRoleTypeScheme() {
        return partyRoleTypeScheme;
    }

    public void setPartyRoleTypeScheme(NonEmptyURI v) {
        this.partyRoleTypeScheme = v;
    }
}