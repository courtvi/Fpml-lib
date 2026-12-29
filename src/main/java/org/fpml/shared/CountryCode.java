package org.fpml.shared;

import java.net.URI;

/**
 * <pre>{@code
 * <xsd:complexType name="CountryCode">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Token">
 *       <xsd:attribute name="countryScheme" type="NonEmptyURI"
 *                      default="http://www.fpml.org/coding-scheme/external/iso3166"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * The code representation of a country or an area of special sovereignty. By default it is a valid 2 character
 * country code as defined by the ISO standard 3166-1 alpha-2 - Codes for representation of countries
 * http://www.niso.org/standards/resources/3166.html.
 */
public final class CountryCode {

    private Token value;
    private NonEmptyURI countryScheme;

    public CountryCode(Token value) {
        if (value == null) {
            throw new IllegalArgumentException("countryCode value must not be null");
        }
        this.countryScheme = new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/external/iso3166"));
        this.value = value;
    }

    public CountryCode(Token value, NonEmptyURI countryScheme) {
        this(value);
        this.countryScheme = countryScheme;
    }

    public Token getCountryCode() {
        return value;
    }

    public void setCountryCode(Token v) {
        if (v == null) {
            throw new IllegalArgumentException("countryCode value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getCountryScheme() {
        return countryScheme;
    }

    public void setCountryScheme(NonEmptyURI v) {
        this.countryScheme = v;
    }
}