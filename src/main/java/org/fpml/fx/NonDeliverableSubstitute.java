package org.fpml.fx;

import org.fpml.shared.Currency;

/**
 * FpML complexType {@code NonDeliverableSubstitute} (fpml-fx), element {@code nonDeliverableSubstitute}:
 * extension of {@code FxDisruptionFallback} with the element {@code currency}.
 */
public final class NonDeliverableSubstitute extends FxDisruptionFallback {

    public static final String NON_DELIVERABLE_SUBSTITUTE = "nonDeliverableSubstitute";

    private Currency currency;

    public NonDeliverableSubstitute(Currency currency) {
        super(NON_DELIVERABLE_SUBSTITUTE, true);
        if (currency == null) {
            throw new IllegalArgumentException("currency is required");
        }
        this.currency = currency;
    }

    public Currency getCurrency() { return currency; }

    public void setCurrency(Currency v) {
        this.currency = new NonDeliverableSubstitute(v).currency;
    }

}
