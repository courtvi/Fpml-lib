package org.fpml.shared;

/**
 * <pre>{@code
 * <xsd:complexType name="IssuerId">
 *   <xsd:simpleContent>
 *     <xsd:extension base="NonEmptyScheme">
 *       <xsd:attribute name="issuerIdScheme" type="NonEmptyURI"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * The data type used for issuer identifiers.
 */
public final class IssuerId {

    private NonEmptyScheme value;
    private NonEmptyURI issuerIdScheme;

    public IssuerId(NonEmptyScheme value, NonEmptyURI issuerIdScheme) {
        if (value == null) {
            throw new IllegalArgumentException("issuerId value must not be null");
        }
        this.value = value;
        this.issuerIdScheme = issuerIdScheme;
    }

    public NonEmptyScheme getIssuerId() {
        return value;
    }

    public void setIssuerId(NonEmptyScheme v) {
        if (v == null) {
            throw new IllegalArgumentException("issuerId value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getIssuerIdScheme() {
        return issuerIdScheme;
    }

    public void setIssuerIdScheme(NonEmptyURI v) {
        this.issuerIdScheme = v;
    }
}