package org.fpml.xsd;

/**
 * FpML attribute {@code id} of type {@code xsd} (XML NCName).
 * ID:Identifier of an element, unique in the document, referenced by an {@code href} elsewhere. E.g. {@code <exchangedCurrency1 id="payment1">}.
 */
public final class Id {

    private String value;

    public Id(String value) {
        this.value = NcNames.require(collapse(value), "id");
    }

    public String getId() {
        return value;
    }

    public void setId(String v) {
        this.value = new Id(v).value;
    }

    private static String collapse(String v) {
        return v == null ? null : v.strip().replaceAll("[ \\t\\r\\n]+", " ");
    }

}
