package org.fpml.shared;
/**
 * FpML complexType {@code FxSpotRateSource} (fpml-shared):
 * {@code primaryRateSource, secondaryRateSource?, fixingTime?}.
 */
public final class FxSpotRateSource {

    private InformationSource primaryRateSource;
    private InformationSource secondaryRateSource;
    private BusinessCenterTime fixingTime;

    public FxSpotRateSource(
            InformationSource primaryRateSource,
            InformationSource secondaryRateSource,
            BusinessCenterTime fixingTime) {
        if (primaryRateSource == null) {
            throw new IllegalArgumentException("primaryRateSource is required");
        }
        this.primaryRateSource = primaryRateSource;
        this.secondaryRateSource = secondaryRateSource;
        this.fixingTime = fixingTime;
    }

    public InformationSource getPrimaryRateSource() { return primaryRateSource; }

    public InformationSource getSecondaryRateSource() { return secondaryRateSource; }

    public BusinessCenterTime getFixingTime() { return fixingTime; }

    public void setPrimaryRateSource(InformationSource v) {
        if (v == null) {
            throw new IllegalArgumentException("primaryRateSource is required");
        }
        this.primaryRateSource = v;
    }

    public void setSecondaryRateSource(InformationSource v) {
        this.secondaryRateSource = v;
    }

    public void setFixingTime(BusinessCenterTime v) {
        this.fixingTime = v;
    }

}
