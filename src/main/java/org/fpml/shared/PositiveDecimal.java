package org.fpml.shared;

import java.math.BigDecimal;

/**
 * FpML simpleType {@code PositiveDecimal}: restriction of {@code xsd:decimal}, minExclusive 0.
 * Used for exchange rates ({@code rate}, {@code spotRate}).
 */
public final class PositiveDecimal {

    private BigDecimal value;

    public PositiveDecimal(BigDecimal value) {
        if (value == null) {
            throw new IllegalArgumentException("PositiveDecimal value must not be null");
        }
        if (value.signum() <= 0) {
            throw new IllegalArgumentException("PositiveDecimal must be > 0: " + value.toPlainString());
        }
        this.value = value;
    }

    public BigDecimal getValue() {
        return value;
    }

    /** Equality ignores scale: 1.48 and 1.4800 are the same rate. */
    public void setValue(BigDecimal v) {
        this.value = new PositiveDecimal(v).value;
    }

}
