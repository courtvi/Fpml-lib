package org.fpml.shared;

import java.math.BigDecimal;

/**
 * FpML simpleType {@code Percentage}: restriction of {@code xsd:decimal} without facets.
 * FpML expresses percentages as decimals: 5% is 0.05.
 */
public final class Percentage {

    private BigDecimal value;

    public Percentage(BigDecimal value) {
        if (value == null) {
            throw new IllegalArgumentException("Percentage value must not be null");
        }
        this.value = value;
    }

    public BigDecimal getValue() {
        return value;
    }

    public void setValue(BigDecimal v) {
        this.value = new Percentage(v).value;
    }

}
