package org.fpml.fx;

import org.fpml.shared.SettlementRateOption;

import java.util.List;
/**
 * FpML complexType {@code FxFallbackReferencePrice} (fpml-fx), element {@code fallbackReferencePrice}:
 * extension of {@code FxDisruptionFallback} with the {@code PrioritizedRateSource.model} group
 * ({@code primaryRateSource, secondaryRateSource*}).
 */
public final class FxFallbackReferencePrice extends FxDisruptionFallback {

    public static final String FALLBACK_REFERENCE_PRICE = "fallbackReferencePrice";

    private SettlementRateOption primaryRateSource;
    private List<SettlementRateOption> secondaryRateSources;

    public FxFallbackReferencePrice(SettlementRateOption primaryRateSource, List<SettlementRateOption> secondaryRateSources) {
        super(FALLBACK_REFERENCE_PRICE, true);
        if (primaryRateSource == null) {
            throw new IllegalArgumentException("primaryRateSource is required");
        }
        this.primaryRateSource = primaryRateSource;
        this.secondaryRateSources = secondaryRateSources == null ? List.of() : List.copyOf(secondaryRateSources);
    }

    public SettlementRateOption getPrimaryRateSource() { return primaryRateSource; }

    public List<SettlementRateOption> getSecondaryRateSources() { return secondaryRateSources; }

    public void setPrimaryRateSource(SettlementRateOption v) {
        if (v == null) {
            throw new IllegalArgumentException("primaryRateSource is required");
        }
        this.primaryRateSource = v;
    }

    public void setSecondaryRateSources(List<SettlementRateOption> v) {
        this.secondaryRateSources = v == null ? List.of() : List.copyOf(v);
    }
}
