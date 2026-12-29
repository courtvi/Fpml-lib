package org.fpml.shared;

import java.net.URI;

/**
 * <pre>{@code
 * <xsd:complexType name="SettlementMethod">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="settlementMethodScheme" type="NonEmptyURI"
 *                      default="http://www.fpml.org/coding-scheme/settlement-method"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 */
public final class SettlementMethod {

    private Scheme value;
    private NonEmptyURI settlementMethodScheme;

    public SettlementMethod(Scheme value) {
        if (value == null) {
            throw new IllegalArgumentException("settlementMethod value must not be null");
        }
        this.settlementMethodScheme = new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/settlement-method"));
        this.value = value;
    }

    public SettlementMethod(Scheme value, NonEmptyURI settlementMethodScheme) {
        this(value);
        this.settlementMethodScheme = settlementMethodScheme;
    }

    public Scheme getSettlementMethod() {
        return value;
    }

    public void setSettlementMethod(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("settlementMethod value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getSettlementMethodScheme() {
        return settlementMethodScheme;
    }

    public void setSettlementMethodScheme(NonEmptyURI v) {
        this.settlementMethodScheme = v;
    }
}