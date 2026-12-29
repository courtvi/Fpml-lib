package org.fpml.shared;

import java.net.URI;

/**
 * <pre>{@code
 * <xsd:complexType name="InformationProvider">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="informationProviderScheme" type="NonEmptyURI"
 *                      default="http://www.fpml.org/coding-scheme/information-provider"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 */
public final class InformationProvider {

    private Scheme value;
    private NonEmptyURI informationProviderScheme;

    public InformationProvider(Scheme value) {
        if (value == null) {
            throw new IllegalArgumentException("informationProvider value must not be null");
        }
        this.informationProviderScheme =
                new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/information-provider"));
        this.value = value;
    }

    public InformationProvider(Scheme value, NonEmptyURI informationProviderScheme) {
        this(value);
        this.informationProviderScheme = informationProviderScheme;
    }

    public Scheme getInformationProvider() {
        return value;
    }

    public void setInformationProvider(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("informationProvider value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getInformationProviderScheme() {
        return informationProviderScheme;
    }

    public void setInformationProviderScheme(NonEmptyURI v) {
        this.informationProviderScheme = v;
    }
}