package org.fpml.shared;

/**
 * FpML simpleType {@code String}: restriction of {@code xsd:string}, maxLength 255.
 * Named FpmlString to avoid hiding {@link java.lang.String} in this package.
 */
public final class FpmlString {

    static final int MAX_LENGTH = 255;

    private String value;

    public FpmlString(String value) {
        if (value == null) {
            throw new IllegalArgumentException("String value must not be null");
        }
        if (value.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("String exceeds max length " + MAX_LENGTH);
        }
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String v) {
        this.value = new FpmlString(v).value;
    }

}
