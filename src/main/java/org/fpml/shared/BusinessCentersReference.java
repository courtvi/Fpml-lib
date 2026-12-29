package org.fpml.shared;

import org.fpml.xsd.Href;

/**
 * FpML complexType {@code BusinessCentersReference} (fpml-shared): extension of {@code Reference}
 * with the required attribute {@code href} (xsd:IDREF) pointing to a business centers element.
 */
public final class BusinessCentersReference extends Reference {

    private Href href;

    public BusinessCentersReference(Href href) {
        if (href == null) {
            throw new IllegalArgumentException("href must not be null");
        }
        this.href = href;
    }

    public Href getHref() {
        return href;
    }

    public void setHref(Href v) {
        this.href = new BusinessCentersReference(v).href;
    }

}
