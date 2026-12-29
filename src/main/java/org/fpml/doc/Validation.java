package org.fpml.doc;

import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;

/**
 * <pre>{@code
 * <xsd:complexType name="Validation">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="validationScheme" type="NonEmptyURI"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * A reference identifying a rule within a validation scheme.
 */
public final class Validation {

    private Scheme value;
    private NonEmptyURI validationScheme;

    public Validation(Scheme value, NonEmptyURI validationScheme) {
        if (value == null) {
            throw new IllegalArgumentException("validation value must not be null");
        }
        this.validationScheme = validationScheme;
        this.value = value;
    }

    public Scheme getValidation() {
        return value;
    }

    public void setValidation(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("validation value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getValidationScheme() {
        return validationScheme;
    }
    public void setValidationScheme(NonEmptyURI v) {
        this.validationScheme = v;
    }

}
