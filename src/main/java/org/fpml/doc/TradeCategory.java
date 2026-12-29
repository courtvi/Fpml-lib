package org.fpml.doc;

import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;

import java.net.URI;

/**
 * <pre>{@code
 * <xsd:complexType name="TradeCategory">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="categoryScheme" type="NonEmptyURI"
 *                      default="http://www.fpml.org/coding-scheme/org-type-category"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * A scheme used to categorize positions.
 */
public final class TradeCategory {

    private Scheme value;
    private NonEmptyURI categoryScheme;

    public TradeCategory(Scheme value) {
        if (value == null) {
            throw new IllegalArgumentException("tradeCategory value must not be null");
        }
        this.categoryScheme = new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/org-type-category"));
        this.value = value;
    }

    public TradeCategory(Scheme value, NonEmptyURI categoryScheme) {
        this(value);
        this.categoryScheme = categoryScheme;
    }

    public Scheme getTradeCategory() {
        return value;
    }

    public void setTradeCategory(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("tradeCategory value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getCategoryScheme() {
        return categoryScheme;
    }

    public void setCategoryScheme(NonEmptyURI v) {
        this.categoryScheme = v;
    }
}