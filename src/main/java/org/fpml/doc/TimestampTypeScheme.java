package org.fpml.doc;

import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;

/**
 * <pre>{@code
 * <xsd:complexType name="TimestampTypeScheme">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="timestampScheme" type="NonEmptyURI"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * The type or meaning of a timestamp.
 */
public final class TimestampTypeScheme {

    private Scheme value;
    private NonEmptyURI timestampScheme;

    public TimestampTypeScheme(Scheme value, NonEmptyURI timestampScheme) {
        if (value == null) {
            throw new IllegalArgumentException("timestampTypeScheme value must not be null");
        }
        this.value = value;
        this.timestampScheme = timestampScheme;
    }

    public Scheme getTimestampTypeScheme() {
        return value;
    }

    public void setTimestampTypeScheme(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("timestampTypeScheme value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getTimestampScheme() {
        return timestampScheme;
    }

    public void setTimestampScheme(NonEmptyURI v) {
        this.timestampScheme = v;
    }
}