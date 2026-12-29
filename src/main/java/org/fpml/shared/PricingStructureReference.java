package org.fpml.shared;

import org.fpml.xsd.Href;

/**
 * FpML complexType {@code PricingStructureReference} (fpml-shared): extension of {@code Reference}
 * with the required attribute {@code href} (xsd:IDREF) pointing to a pricing structure element.
 */
public final class PricingStructureReference extends Reference {

    private Href href;

    public PricingStructureReference(Href href) {
        if (href == null) {
            throw new IllegalArgumentException("href must not be null");
        }
        this.href = href;
    }

    public Href getHref() {
        return href;
    }

    public void setHref(Href v) {
        this.href = new PricingStructureReference(v).href;
    }

}
