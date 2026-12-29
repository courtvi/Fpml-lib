package org.fpml.fx;

import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;

import java.net.URI;

/**
 * <pre>{@code
 * <xsd:complexType name="FxTemplateTerms">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="fxTemplateTermsScheme" type="NonEmptyURI"
 *                      default="http://www.fpml.org/coding-scheme/fx-template-terms"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * Reference a code defining the origin of the trade template terms
 */
public final class FxTemplateTerms {

    private Scheme value;
    private NonEmptyURI fxTemplateTermsScheme;

    public FxTemplateTerms(Scheme value) {
        if (value == null) {
            throw new IllegalArgumentException("fxTemplateTerms value must not be null");
        }
        this.fxTemplateTermsScheme = new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/fx-template-terms"));
        this.value = value;
    }

    public FxTemplateTerms(Scheme value, NonEmptyURI fxTemplateTermsScheme) {
        this(value);
        this.fxTemplateTermsScheme = fxTemplateTermsScheme;
    }

    public Scheme getFxTemplateTerms() {
        return value;
    }

    public void setFxTemplateTerms(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("fxTemplateTerms value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getFxTemplateTermsScheme() {
        return fxTemplateTermsScheme;
    }

    public void setFxTemplateTermsScheme(NonEmptyURI v) {
        this.fxTemplateTermsScheme = v;
    }
}