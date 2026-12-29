package org.fpml.fx;

import java.util.List;

/**
 * FpML complexType {@code FxDisruptionFallbacks} (fpml-fx): {@code fxDisruptionFallback} 1..n (substitution group).
 */
public final class FxDisruptionFallbacks {

    private List<FxDisruptionFallback> fxDisruptionFallbacks;

    public FxDisruptionFallbacks(List<FxDisruptionFallback> fallbacks) {
        if (fallbacks == null || fallbacks.isEmpty()) {
            throw new IllegalArgumentException("at least one fxDisruptionFallback is required");
        }
        this.fxDisruptionFallbacks = List.copyOf(fallbacks);
    }

    public List<FxDisruptionFallback> getFxDisruptionFallbacks() {
        return fxDisruptionFallbacks;
    }

    public void setFxDisruptionFallbacks(List<FxDisruptionFallback> v) {
        this.fxDisruptionFallbacks = new FxDisruptionFallbacks(v).fxDisruptionFallbacks;
    }
}
