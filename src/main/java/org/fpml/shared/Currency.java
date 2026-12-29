package org.fpml.shared;

import java.net.URI;

/**
 * <pre>{@code
 * <xsd:complexType name="Currency">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="currencyScheme" type="NonEmptyURI"
 *                      default="http://www.fpml.org/coding-scheme/external/iso4217"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * The code representation of a currency or fund. By default it is a valid currency code as defined by the ISO standard
 * 4217 - Codes for representation of currencies and funds
 * http://www.iso.org/iso/en/prods-services/popstds/currencycodeslist.html.
 */
public final class Currency {

    private Scheme value;
    private NonEmptyURI currencyScheme;

    public Currency(Scheme value) {
        if (value == null) {
            throw new IllegalArgumentException("currency value must not be null");
        }
        this.currencyScheme = new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/external/iso4217"));
        this.value = value;
    }

    public Currency(Scheme value, NonEmptyURI currencyScheme) {
        this(value);
        this.currencyScheme = currencyScheme;
    }

    public Scheme getCurrency() {
        return value;
    }

    public void setCurrency(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("currency value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getCurrencyScheme() {
        return currencyScheme;
    }

    public void setCurrencyScheme(NonEmptyURI v) {
        this.currencyScheme = v;
    }
}