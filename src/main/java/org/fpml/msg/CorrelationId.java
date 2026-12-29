package org.fpml.msg;

import org.fpml.shared.NonEmptyScheme;
import org.fpml.shared.NonEmptyURI;

/**
 * <pre>{@code
 * <xsd:complexType name="CorrelationId">
 *   <xsd:simpleContent>
 *     <xsd:extension base="NonEmptyScheme">
 *       <xsd:attribute name="correlationIdScheme" type="NonEmptyURI" use="required"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * A type defining a correlation identifier and qualifying scheme
 */
public final class CorrelationId {

    private NonEmptyScheme value;
    private NonEmptyURI correlationIdScheme;

    public CorrelationId(NonEmptyScheme value, NonEmptyURI correlationIdScheme) {
        if (value == null) {
            throw new IllegalArgumentException("correlationId value must not be null");
        }
        if (correlationIdScheme == null) {
            throw new IllegalArgumentException("correlationIdScheme is required");
        }
        this.value = value;
        this.correlationIdScheme = correlationIdScheme;
    }

    public NonEmptyScheme getCorrelationId() {
        return value;
    }

    public void setCorrelationId(NonEmptyScheme v) {
        if (v == null) {
            throw new IllegalArgumentException("correlationId value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getCorrelationIdScheme() {
        return correlationIdScheme;
    }

    public void setCorrelationIdScheme(NonEmptyURI v) {
        if (v == null) {
            throw new IllegalArgumentException("correlationIdScheme is required");
        }
        this.correlationIdScheme = v;
    }
}