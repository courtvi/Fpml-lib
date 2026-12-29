package org.fpml.shared;

/**
 * FpML simpleType {@code NonEmptyString}: restriction of {@code xsd:string}, minLength 1 (no maximum length).
 */
public final class NonEmptyString {

    private String nonEmptyString;

    public NonEmptyString(String value) {
        if (value == null) {
            throw new IllegalArgumentException("NonEmptyString value must not be null");
        }
        if (value.isEmpty()) {
            throw new IllegalArgumentException("NonEmptyString must not be empty");
        }
        this.nonEmptyString = value;
    }

    public String getNonEmptyString() {
        return nonEmptyString;
    }

    public void setNonEmptyString(String v) {
        this.nonEmptyString = new NonEmptyString(v).nonEmptyString;
    }

}
