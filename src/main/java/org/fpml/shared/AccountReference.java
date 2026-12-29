package org.fpml.shared;

import org.fpml.xsd.Href;

/**
 * FpML complexType {@code AccountReference} (fpml-shared): extension of {@code Reference}
 * with the required attribute {@code href} (xsd:IDREF) pointing to a account element.
 */
public final class AccountReference extends Reference {

    private Href href;

    public AccountReference(Href href) {
        if (href == null) {
            throw new IllegalArgumentException("href must not be null");
        }
        this.href = href;
    }

    public Href getHref() {
        return href;
    }

    public void setHref(Href v) {
        this.href = new AccountReference(v).href;
    }

}
