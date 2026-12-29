package org.fpml.shared;

import java.math.BigDecimal;

/**
 * FpML simpleType {@code NonNegativeDecimal}: restriction of {@code xsd:decimal}, minInclusive 0.
 */
public final class NonNegativeDecimal {

    private BigDecimal value;

    public NonNegativeDecimal(BigDecimal value) {
        if (value == null) {
            throw new IllegalArgumentException("NonNegativeDecimal value must not be null");
        }
        if (value.signum() < 0) {
            throw new IllegalArgumentException("NonNegativeDecimal must be >= 0: " + value.toPlainString());
        }
        this.value = value;
    }

    public BigDecimal getValue() {
        return value;
    }

    /** Equality ignores scale: 100 and 100.00 are the same amount. */
    public void setValue(BigDecimal v) {
        this.value = new NonNegativeDecimal(v).value;
    }

}
