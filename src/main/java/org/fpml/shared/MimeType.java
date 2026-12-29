package org.fpml.shared;

/**
 * <pre>{@code
 * <xsd:complexType name="MimeType">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="mimeTypeScheme" type="NonEmptyURI"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * The type that indicates the type of media used to store the content. MimeType is used to determine the software
 * product(s) that can read the content. MIME types are described in RFC 2046.
 */
public final class MimeType {

    private Scheme value;
    private NonEmptyURI mimeTypeScheme;

    public MimeType(Scheme value, NonEmptyURI mimeTypeScheme) {
        if (value == null) {
            throw new IllegalArgumentException("mimeType value must not be null");
        }
        this.value = value;
        this.mimeTypeScheme = mimeTypeScheme;
    }

    public Scheme getMimeType() {
        return value;
    }

    public void setMimeType(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("mimeType value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getMimeTypeScheme() {
        return mimeTypeScheme;
    }

    public void setMimeTypeScheme(NonEmptyURI v) {
        this.mimeTypeScheme = v;
    }
}