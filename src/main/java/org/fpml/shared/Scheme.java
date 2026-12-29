package org.fpml.shared;

/**
 * FpML simpleType {@code Scheme}: restriction of {@code NormalizedString}, maxLength 255.
 */
public final class Scheme {

    static final int MAX_LENGTH = 255;

    private String value;

    public Scheme(String value) {
        String normalized = NormalizedString.requireNormalized(value, "Scheme");
        if (normalized.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("Scheme exceeds max length " + MAX_LENGTH);
        }
        this.value = normalized;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String v) {
        this.value = new Scheme(v).value;
    }
}
