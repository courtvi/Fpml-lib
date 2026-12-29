package org.fpml.shared;

/**
 * <pre>{@code
 * <xsd:complexType name="PartyName">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="partyNameScheme" type="NonEmptyURI" use="optional"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * The data type used for the legal name of an organization.
 */
public final class PartyName {

    private Scheme value;
    private NonEmptyURI partyNameScheme;

    public PartyName(Scheme value, NonEmptyURI partyNameScheme) {
        if (value == null) {
            throw new IllegalArgumentException("partyName value must not be null");
        }
        this.value = value;
        this.partyNameScheme = partyNameScheme;
    }

    public Scheme getPartyName() {
        return value;
    }

    public void setPartyName(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("partyName value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getPartyNameScheme() {
        return partyNameScheme;
    }

    public void setPartyNameScheme(NonEmptyURI v) {
        this.partyNameScheme = v;
    }
}