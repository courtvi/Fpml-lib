package org.fpml.doc;

import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;

import java.net.URI;

/**
 * <pre>{@code
 * <xsd:complexType name="PackageType">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="packageTypeScheme" type="NonEmptyURI"
 *                      default="http://www.fpml.org/coding-scheme/package-type"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * A type that describes what thpe of package this is, e.g. Butterfly.
 */
public final class PackageType {

    private Scheme value;
    private NonEmptyURI packageTypeScheme;

    public PackageType(Scheme value) {
        if (value == null) {
            throw new IllegalArgumentException("packageType value must not be null");
        }
        this.packageTypeScheme = new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/package-type"));
        this.value = value;
    }

    public PackageType(Scheme value, NonEmptyURI packageTypeScheme) {
        this(value);
        this.packageTypeScheme = packageTypeScheme;
    }

    public Scheme getPackageType() {
        return value;
    }

    public void setPackageType(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("packageType value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getPackageTypeScheme() {
        return packageTypeScheme;
    }

    public void setPackageTypeScheme(NonEmptyURI v) {
        this.packageTypeScheme = v;
    }
}