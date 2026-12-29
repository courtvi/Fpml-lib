package org.fpml.shared;

/**
 * <pre>{@code
 * <xsd:complexType name="PartyId">
 *   <xsd:simpleContent>
 *     <xsd:extension base="NonEmptyScheme">
 *       <xsd:attribute name="partyIdScheme" type="NonEmptyURI" use="required"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * The data type used for party identifiers.
 */
public final class PartyId {

    private NonEmptyScheme value;
    private NonEmptyURI partyIdScheme;

    public PartyId(NonEmptyScheme value, NonEmptyURI partyIdScheme) {
        if (value == null) {
            throw new IllegalArgumentException("partyId value must not be null");
        }
        if (partyIdScheme == null) {
            throw new IllegalArgumentException("partyIdScheme is required");
        }
        this.value = value;
        this.partyIdScheme = partyIdScheme;
    }

    public NonEmptyScheme getPartyId() {
        return value;
    }

    public void setPartyId(NonEmptyScheme v) {
        if (v == null) {
            throw new IllegalArgumentException("partyId value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getPartyIdScheme() {
        return partyIdScheme;
    }

    public void setPartyIdScheme(NonEmptyURI v) {
        if (v == null) {
            throw new IllegalArgumentException("partyIdScheme is required");
        }
        this.partyIdScheme = v;
    }
}