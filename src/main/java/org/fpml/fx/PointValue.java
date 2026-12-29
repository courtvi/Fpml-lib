package org.fpml.fx;

import java.math.BigDecimal;
import java.util.regex.Pattern;

/**
 * FpML simpleType {@code PointValue} (fpml-fx): restriction of {@code xsd:decimal}
 * with the patterns {@code 1} and {@code 0.0*1}. Size of a point (pip), e.g. 0.0001, or 0.01 for JPY.
 */
public final class PointValue {

    private static final Pattern PATTERN = Pattern.compile("1|0\\.0*1");

    private BigDecimal value;

    public PointValue(String value) {
        if (value == null) {
            throw new IllegalArgumentException("PointValue value must not be null");
        }
        String trimmed = value.strip();
        if (!PATTERN.matcher(trimmed).matches()) {
            throw new IllegalArgumentException("Invalid PointValue format (1 or 0.0*1 expected): " + value);
        }
        this.value = new BigDecimal(trimmed);
    }

    /** @param value 1, 0.1, 0.01... */
    public PointValue(BigDecimal value) {
        this(plain(value));
    }

    private static String plain(BigDecimal value) {
        if (value == null) {
            throw new IllegalArgumentException("PointValue value must not be null");
        }
        return value.stripTrailingZeros().toPlainString();
    }

    public BigDecimal getValue() {
        return value;
    }

    public void setValue(String v) {
        this.value = new PointValue(v).value;
    }

    public void setValue(BigDecimal v) {
        this.value = new PointValue(v).value;
    }

}
