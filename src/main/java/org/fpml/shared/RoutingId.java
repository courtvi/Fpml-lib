package org.fpml.shared;

import java.net.URI;

/**
 * <pre>{@code
 * <xsd:complexType name="RoutingId">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="routingIdCodeScheme" type="NonEmptyURI"
 *                      default="http://www.fpml.org/coding-scheme/external/iso9362"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 */
public final class RoutingId {

    private Scheme value;
    private NonEmptyURI routingIdCodeScheme;

    public RoutingId(Scheme value) {
        if (value == null) {
            throw new IllegalArgumentException("routingId value must not be null");
        }
        this.routingIdCodeScheme = new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/external/iso9362"));
        this.value = value;
    }

    public RoutingId(Scheme value, NonEmptyURI routingIdCodeScheme) {
        this(value);
        this.routingIdCodeScheme = routingIdCodeScheme;
    }

    public Scheme getRoutingId() {
        return value;
    }

    public void setRoutingId(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("routingId value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getRoutingIdCodeScheme() {
        return routingIdCodeScheme;
    }

    public void setRoutingIdCodeScheme(NonEmptyURI v) {
        this.routingIdCodeScheme = v;
    }
}