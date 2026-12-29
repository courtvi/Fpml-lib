package org.fpml.doc;

import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;

import java.net.URI;

/**
 * <pre>{@code
 * <xsd:complexType name="ClearingStatusValue">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="clearingStatusScheme" type="NonEmptyURI"
 *                      default="http://www.fpml.org/coding-scheme/clearing-status"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * The current status value of a clearing request.
 */
public final class ClearingStatusValue {

    private Scheme value;
    private NonEmptyURI clearingStatusScheme;

    public ClearingStatusValue(Scheme value) {
        if (value == null) {
            throw new IllegalArgumentException("clearingStatusValue value must not be null");
        }
        this.clearingStatusScheme = new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/clearing-status"));
        this.value = value;
    }

    public ClearingStatusValue(Scheme value, NonEmptyURI clearingStatusScheme) {
        this(value);
        this.clearingStatusScheme = clearingStatusScheme;
    }

    public Scheme getClearingStatusValue() {
        return value;
    }

    public void setClearingStatusValue(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("clearingStatusValue value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getClearingStatusScheme() {
        return clearingStatusScheme;
    }

    public void setClearingStatusScheme(NonEmptyURI v) {
        this.clearingStatusScheme = v;
    }
}