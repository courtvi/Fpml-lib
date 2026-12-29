package org.fpml.fx;

import org.fpml.shared.Currency;

import java.util.List;
/**
 * FpML complexType {@code FxDisruption} (fpml-fx), element {@code disruption} of {@code FxSingleLeg}:
 * {@code baseCurrency, referenceCurrency, provisions 1..n}.
 */
public final class FxDisruption {

    private Currency baseCurrency;
    private Currency referenceCurrency;
    private List<FxDisruptionProvisions> provisions;

    public FxDisruption(Currency baseCurrency, Currency referenceCurrency, List<FxDisruptionProvisions> provisions) {
        provisions = provisions == null ? List.of() : provisions;
        if (baseCurrency == null) {
            throw new IllegalArgumentException("baseCurrency is required");
        }
        if (referenceCurrency == null) {
            throw new IllegalArgumentException("referenceCurrency is required");
        }
        if (provisions.isEmpty()) {
            throw new IllegalArgumentException("at least one provisions is required");
        }
        this.baseCurrency = baseCurrency;
        this.referenceCurrency = referenceCurrency;
        this.provisions = List.copyOf(provisions);
    }

    public Currency getBaseCurrency() { return baseCurrency; }
    public Currency getReferenceCurrency() { return referenceCurrency; }
    public List<FxDisruptionProvisions> getProvisions() { return provisions; }

    public void setBaseCurrency(Currency v) {
        if (v == null) {
            throw new IllegalArgumentException("baseCurrency is required");
        }
        this.baseCurrency = v;
    }

    public void setReferenceCurrency(Currency v) {
        if (v == null) {
            throw new IllegalArgumentException("referenceCurrency is required");
        }
        this.referenceCurrency = v;
    }

    public void setProvisions(List<FxDisruptionProvisions> v) {
        this.provisions = v == null ? List.of() : List.copyOf(v);
    }
}
