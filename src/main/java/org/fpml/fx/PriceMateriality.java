package org.fpml.fx;

import org.fpml.shared.Percentage;
import org.fpml.shared.SettlementRateOption;

import java.util.List;
/**
 * FpML complexType {@code PriceMateriality} (fpml-fx), element {@code priceMateriality}:
 * extension of {@code FxDisruptionEvent} with the {@code PrioritizedRateSource.model} group
 * ({@code primaryRateSource, secondaryRateSource*}) and {@code percentage}.
 */
public final class PriceMateriality extends FxDisruptionEvent {

    public static final String PRICE_MATERIALITY = "priceMateriality";

    private SettlementRateOption primaryRateSource;
    private List<SettlementRateOption> secondaryRateSources;
    private Percentage percentage;

    public PriceMateriality(
            SettlementRateOption primaryRateSource,
            List<SettlementRateOption> secondaryRateSources,
            Percentage percentage) {
        super(PRICE_MATERIALITY, true);
        secondaryRateSources = secondaryRateSources == null ? List.of() : secondaryRateSources;
        if (primaryRateSource == null) {
            throw new IllegalArgumentException("primaryRateSource is required");
        }
        if (percentage == null) {
            throw new IllegalArgumentException("percentage is required");
        }
        this.primaryRateSource = primaryRateSource;
        this.secondaryRateSources = List.copyOf(secondaryRateSources);
        this.percentage = percentage;
    }

    public SettlementRateOption getPrimaryRateSource() { return primaryRateSource; }

    public List<SettlementRateOption> getSecondaryRateSources() { return secondaryRateSources; }

    public Percentage getPercentage() { return percentage; }

    public void setPrimaryRateSource(SettlementRateOption v) {
        if (v == null) {
            throw new IllegalArgumentException("primaryRateSource is required");
        }
        this.primaryRateSource = v;
    }

    public void setSecondaryRateSources(List<SettlementRateOption> v) {
        this.secondaryRateSources = v == null ? List.of() : List.copyOf(v);
    }

    public void setPercentage(Percentage v) {
        if (v == null) {
            throw new IllegalArgumentException("percentage is required");
        }
        this.percentage = v;
    }
}
