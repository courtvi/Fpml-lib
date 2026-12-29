package org.fpml.shared;

/**
 * FpML simpleType {@code NonEmptyScheme}: restriction of {@code NormalizedString}, minLength 1, maxLength 255.
 */
public final class NonEmptyScheme {

    private String value;

    public NonEmptyScheme(String value) {
        String normalized = NormalizedString.requireNormalized(value, "NonEmptyScheme");
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException("NonEmptyScheme must not be empty");
        }
        if (normalized.length() > Scheme.MAX_LENGTH) {
            throw new IllegalArgumentException("NonEmptyScheme exceeds max length " + Scheme.MAX_LENGTH);
        }
        this.value = normalized;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String v) {
        this.value = new NonEmptyScheme(v).value;
    }

}
