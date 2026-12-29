package org.fpml.xsd;

import java.util.regex.Pattern;

/**
 * Check for XML {@code NCName} values (the lexical space of {@code xsd:ID} and {@code xsd:IDREF}):
 * a letter or underscore first, then letters, digits, '.', '-' or '_'.
 */
final class NcNames {

    private static final Pattern NC_NAME = Pattern.compile("[\\p{L}_][\\p{L}\\p{N}._-]*");

    private NcNames() {
    }

    static String require(String value, String attributeName) {
        if (value == null) {
            throw new IllegalArgumentException(attributeName + " must not be null");
        }
        if (!NC_NAME.matcher(value).matches()) {
            throw new IllegalArgumentException("Invalid " + attributeName + " (XML NCName expected): " + value);
        }
        return value;
    }
}
