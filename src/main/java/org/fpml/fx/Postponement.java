package org.fpml.fx;

import org.fpml.xsd.PositiveInteger;

/**
 * FpML complexType {@code Postponement} (fpml-fx), elements {@code settlementPostponement} and
 * {@code valuationPostponement}: extension of {@code FxDisruptionFallback} with
 * {@code maximumNumberOfDays?} ({@link PositiveInteger}).
 */
public final class Postponement extends FxDisruptionFallback {

    public static final String SETTLEMENT_POSTPONEMENT = "settlementPostponement";
    public static final String VALUATION_POSTPONEMENT = "valuationPostponement";

    private PositiveInteger maximumNumberOfDays;

    public Postponement(String elementName, PositiveInteger maximumNumberOfDays) {
        super(checkName(elementName), true);
        this.maximumNumberOfDays = maximumNumberOfDays;
    }

    private static String checkName(String elementName) {
        if (!SETTLEMENT_POSTPONEMENT.equals(elementName) && !VALUATION_POSTPONEMENT.equals(elementName)) {
            throw new IllegalArgumentException("elementName must be " + SETTLEMENT_POSTPONEMENT + " or "
                    + VALUATION_POSTPONEMENT + ": " + elementName);
        }
        return elementName;
    }

    public static Postponement settlementPostponement(PositiveInteger maximumNumberOfDays) {
        return new Postponement(SETTLEMENT_POSTPONEMENT, maximumNumberOfDays);
    }

    public static Postponement valuationPostponement(PositiveInteger maximumNumberOfDays) {
        return new Postponement(VALUATION_POSTPONEMENT, maximumNumberOfDays);
    }

    public PositiveInteger getMaximumNumberOfDays() { return maximumNumberOfDays; }

    public void setMaximumNumberOfDays(PositiveInteger v) {
        this.maximumNumberOfDays = v;
    }

}
