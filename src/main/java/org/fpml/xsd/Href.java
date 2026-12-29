package org.fpml.xsd;

/**
 * FpML attribute {@code href} of type {@code xsd} (XML NCName).
 * IDREF:Reference to the {@code id} of another element of the document. E.g. {@code <payerPartyReference href="party1"/>}.
 */
public final class Href {

    private String value;

    public Href(String value) {
        this.value = NcNames.require(value, "href");
    }

    public String getHref() {
        return value;
    }
    public void setHref(String v) {
        this.value = new Href(v).value;
    }

}
