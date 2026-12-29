package org.fpml.doc;

import org.fpml.shared.NormalizedString;
import org.fpml.shared.Token;

/**
 * <pre>{@code
 * <xsd:complexType name="ProblemLocation">
 *   <xsd:simpleContent>
 *     <xsd:extension base="NormalizedString">
 *       <xsd:attribute name="locationType" type="Token"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * Provides a lexical location (i.e. a line number and character for bad XML) or an XPath location (i.e. place to
 * identify the bad location for valid XML).
 */
public final class ProblemLocation {

    private NormalizedString value;
    private Token locationType;

    public ProblemLocation(NormalizedString value, Token locationType) {
        if (value == null) {
            throw new IllegalArgumentException("problemLocation value must not be null");
        }
        this.value = value;
        this.locationType = locationType;
    }

    public NormalizedString getProblemLocation() {
        return value;
    }

    public void setProblemLocation(NormalizedString v) {
        if (v == null) {
            throw new IllegalArgumentException("problemLocation value must not be null");
        }
        this.value = v;
    }

    public Token getLocationType() {
        return locationType;
    }

    public void setLocationType(Token v) {
        this.locationType = v;
    }
}