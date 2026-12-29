package org.fpml.shared;

/**
 * FpML simpleType {@code NormalizedString}: restriction of {@code xsd:normalizedString}, minLength 0.
 * A normalized string contains no carriage return, line feed or tab.
 */
public final class NormalizedString {

    private String value;

    public NormalizedString(String value) {
        this.value = requireNormalized(value, "NormalizedString");
    }

    static String requireNormalized(String value, String typeName) {
        if (value == null) {
            throw new IllegalArgumentException(typeName + " value must not be null");
        }
        if (value.indexOf('\r') >= 0 || value.indexOf('\n') >= 0 || value.indexOf('\t') >= 0) {
            throw new IllegalArgumentException(typeName + " must not contain carriage return, line feed or tab");
        }
        return value;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String v) {
        this.value = new NormalizedString(v).value;
    }

}
