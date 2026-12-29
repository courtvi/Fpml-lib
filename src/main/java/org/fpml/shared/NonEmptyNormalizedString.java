package org.fpml.shared;

/**
 * FpML simpleType {@code NonEmptyNormalizedString}: restriction of {@code xsd:normalizedString}, minLength 1.
 * A normalized string contains no carriage return, line feed or tab.
 */
public final class NonEmptyNormalizedString {

    private String value;

    public NonEmptyNormalizedString(String value) {
        String normalized = NormalizedString.requireNormalized(value, "NonEmptyNormalizedString");
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException("NonEmptyNormalizedString must not be empty");
        }
        this.value = normalized;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String v) {
        this.value = new NonEmptyNormalizedString(v).value;
    }
}
