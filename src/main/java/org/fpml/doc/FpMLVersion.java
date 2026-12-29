package org.fpml.doc;

import org.fpml.shared.Token;
import java.util.regex.Pattern;

/**
 * FpML simpleType {@code FpMLVersion} (fpml-doc): restriction of {@code Token}
 * with the pattern {@code 5-(0|[1-9][0-9]{0,2})}, e.g. {@code 5-13}.
 */
public final class FpMLVersion {

    private static final Pattern PATTERN = Pattern.compile("5-(0|[1-9][0-9]{0,2})");

    private String value;

    public FpMLVersion(String value) {
        if (value == null) {
            throw new IllegalArgumentException("FpMLVersion value must not be null");
        }
        String token = new Token(value).getValue();
        if (!PATTERN.matcher(token).matches()) {
            throw new IllegalArgumentException("Invalid FpMLVersion (5-n expected): " + value);
        }
        this.value = token;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String v) {
        this.value = new FpMLVersion(v).value;
    }

}
