package org.fpml.shared;

/**
 * FpML simpleType {@code Token}: restriction of {@code xsd:token}, minLength 0.
 * Like XML Schema, the value is collapsed: no leading or trailing spaces, single spaces only.
 */
public final class Token {

    private String value;

    public Token(String value) {
        this.value = collapse(value, "Token");
    }

    static String collapse(String value, String typeName) {
        if (value == null) {
            throw new IllegalArgumentException(typeName + " value must not be null");
        }
        return value.replaceAll("[\\t\\n\\r ]+", " ").strip();
    }

    public String getValue() {
        return value;
    }

    public void setValue(String v) {
        this.value = new Token(v).value;
    }

}
