package org.fpml.doc;

import org.fpml.shared.NonEmptyScheme;
import org.fpml.shared.NonEmptyURI;
import org.fpml.xsd.Id;

/**
 * <pre>{@code
 * <xsd:complexType name="LinkId">
 *   <xsd:simpleContent>
 *     <xsd:extension base="NonEmptyScheme">
 *       <xsd:attribute name="id" type="xsd:ID"/>
 *       <xsd:attribute name="linkIdScheme" type="NonEmptyURI" use="required"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * The data type used for link identifiers.
 */
public final class LinkId {

    private NonEmptyScheme value;
    private NonEmptyURI linkIdScheme;
    private Id id;

    public LinkId(NonEmptyScheme value, NonEmptyURI linkIdScheme, Id id) {
        if (value == null) {
            throw new IllegalArgumentException("linkId value must not be null");
        }
        if (linkIdScheme == null) {
            throw new IllegalArgumentException("linkIdScheme is required");
        }
        this.value = value;
        this.linkIdScheme = linkIdScheme;
        this.id = id;
    }

    public NonEmptyScheme getLinkId() {
        return value;
    }

    public void setLinkId(NonEmptyScheme v) {
        if (v == null) {
            throw new IllegalArgumentException("linkId value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getLinkIdScheme() {
        return linkIdScheme;
    }

    public void setLinkIdScheme(NonEmptyURI v) {
        if (v == null) {
            throw new IllegalArgumentException("linkIdScheme is required");
        }
        this.linkIdScheme = v;
    }

    public Id getId() {
        return id;
    }

    public void setId(Id v) {
        this.id = v;
    }
}