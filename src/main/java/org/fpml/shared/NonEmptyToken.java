package org.fpml.shared;

/**
 * FpML simpleType {@code NonEmptyToken}: restriction of {@code xsd:token}, minLength 1.
 * The value is collapsed like an xsd:token (single spaces, trimmed).
 */
public final class NonEmptyToken {

    private String value;

    public NonEmptyToken(String value) {
        String collapsed = Token.collapse(value, "NonEmptyToken");
        if (collapsed.isEmpty()) {
            throw new IllegalArgumentException("NonEmptyToken must not be empty");
        }
        this.value = collapsed;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String v) {
        this.value = new NonEmptyToken(v).value;
    }

}
