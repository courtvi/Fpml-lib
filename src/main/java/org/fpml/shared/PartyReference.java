package org.fpml.shared;

import org.fpml.xsd.Href;

/**
 * FpML complexType {@code PartyReference}: extension of {@code Reference}
 * with the required attribute {@code href} (xsd:IDREF) pointing to a {@code party} element.
 */
public final class PartyReference extends Reference {

    private Href href;

    public PartyReference(Href href) {
        if (href == null) {
            throw new IllegalArgumentException("href must not be null");
        }
        this.href = href;
    }

    public Href getHref() {
        return href;
    }

    public void setHref(Href v) {
        this.href = new PartyReference(v).href;
    }

}
