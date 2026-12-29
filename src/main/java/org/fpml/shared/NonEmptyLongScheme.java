package org.fpml.shared;

/**
 * FpML simpleType {@code NonEmptyLongScheme}: restriction of {@code NormalizedString}, minLength 1, maxLength 1023.
 */
public final class NonEmptyLongScheme {

    static final int MAX_LENGTH = 1023;

    private String value;

    public NonEmptyLongScheme(String value) {
        String normalized = NormalizedString.requireNormalized(value, "NonEmptyLongScheme");
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException("NonEmptyLongScheme must not be empty");
        }
        if (normalized.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("NonEmptyLongScheme exceeds max length " + MAX_LENGTH);
        }
        this.value = normalized;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String v) {
        this.value = new NonEmptyLongScheme(v).value;
    }

}
