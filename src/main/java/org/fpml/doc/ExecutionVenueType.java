package org.fpml.doc;

import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;

import java.net.URI;

/**
 * <pre>{@code
 * <xsd:complexType name="ExecutionVenueType">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="executionVenueTypeScheme" type="NonEmptyURI"
 *                      default="http://www.fpml.org/coding-scheme/execution-venue-type"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * A type used to represent the type of market where a trade can be executed.
 */
public final class ExecutionVenueType {

    private Scheme value;
    private NonEmptyURI executionVenueTypeScheme;

    public ExecutionVenueType(Scheme value) {
        if (value == null) {
            throw new IllegalArgumentException("executionVenueType value must not be null");
        }
        this.executionVenueTypeScheme =
                new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/execution-venue-type"));
        this.value = value;
    }

    public ExecutionVenueType(Scheme value, NonEmptyURI executionVenueTypeScheme) {
        this(value);
        this.executionVenueTypeScheme = executionVenueTypeScheme;
    }

    public Scheme getExecutionVenueType() {
        return value;
    }

    public void setExecutionVenueType(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("executionVenueType value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getExecutionVenueTypeScheme() {
        return executionVenueTypeScheme;
    }

    public void setExecutionVenueTypeScheme(NonEmptyURI v) {
        this.executionVenueTypeScheme = v;
    }
}