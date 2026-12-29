package org.fpml.doc;

import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;

import java.net.URI;

/**
 * <pre>{@code
 * <xsd:complexType name="ReasonCode">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="reasonCodeScheme" type="NonEmptyURI"
 *                      default="http://www.fpml.org/coding-scheme/reason-code"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * Defines a list of machine interpretable error codes.
 */
public final class ReasonCode {

    private Scheme value;
    private NonEmptyURI reasonCodeScheme;

    public ReasonCode(Scheme value) {
        if (value == null) {
            throw new IllegalArgumentException("reasonCode value must not be null");
        }
        this.reasonCodeScheme = new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/reason-code"));
        this.value = value;
    }

    public ReasonCode(Scheme value, NonEmptyURI reasonCodeScheme) {
        this(value);
        this.reasonCodeScheme = reasonCodeScheme;
    }

    public Scheme getReasonCode() {
        return value;
    }

    public void setReasonCode(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("reasonCode value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getReasonCodeScheme() {
        return reasonCodeScheme;
    }

    public void setReasonCodeScheme(NonEmptyURI v) {
        this.reasonCodeScheme = v;
    }
}