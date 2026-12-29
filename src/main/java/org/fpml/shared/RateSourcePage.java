package org.fpml.shared;

/**
 * <pre>{@code
 * <xsd:complexType name="RateSourcePage">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="rateSourcePageScheme" type="NonEmptyURI"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 */
public final class RateSourcePage {

    private Scheme value;
    private NonEmptyURI rateSourcePageScheme;

    public RateSourcePage(Scheme value, NonEmptyURI rateSourcePageScheme) {
        if (value == null) {
            throw new IllegalArgumentException("rateSourcePage value must not be null");
        }
        this.value = value;
        this.rateSourcePageScheme = rateSourcePageScheme;
    }

    public Scheme getRateSourcePage() {
        return value;
    }

    public void setRateSourcePage(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("rateSourcePage value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getRateSourcePageScheme() {
        return rateSourcePageScheme;
    }

    public void setRateSourcePageScheme(NonEmptyURI v) {
        this.rateSourcePageScheme = v;
    }
}