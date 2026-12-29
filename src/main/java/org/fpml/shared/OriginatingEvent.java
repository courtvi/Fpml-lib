package org.fpml.shared;

import java.net.URI;

/**
 * <pre>{@code
 * <xsd:complexType name="OriginatingEvent">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="originatingEventScheme" type="NonEmptyURI"
 *                      default="http://www.fpml.org/coding-scheme/originating-event"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 */
public final class OriginatingEvent {

    private Scheme value;
    private NonEmptyURI originatingEventScheme;

    public OriginatingEvent(Scheme value) {
        if (value == null) {
            throw new IllegalArgumentException("originatingEvent value must not be null");
        }
        this.originatingEventScheme = new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/originating-event"));
        this.value = value;
    }

    public OriginatingEvent(Scheme value, NonEmptyURI originatingEventScheme) {
        this(value);
        this.originatingEventScheme = originatingEventScheme;
    }

    public Scheme getOriginatingEvent() {
        return value;
    }

    public void setOriginatingEvent(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("originatingEvent value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getOriginatingEventScheme() {
        return originatingEventScheme;
    }

    public void setOriginatingEventScheme(NonEmptyURI v) {
        this.originatingEventScheme = v;
    }
}