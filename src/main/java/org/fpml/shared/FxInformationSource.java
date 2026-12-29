package org.fpml.shared;

/**
 * FpML complexType {@code FxInformationSource} (fpml-shared): extension of {@code InformationSource}
 * ({@code rateSource, rateSourcePage?, rateSourcePageHeading?}) with {@code fixingTime?}.
 */
public final class FxInformationSource {

    private InformationProvider rateSource;
    private RateSourcePage rateSourcePage;
    private NonEmptyToken rateSourcePageHeading;
    private BusinessCenterTime fixingTime;

    public FxInformationSource(
            InformationProvider rateSource,
            RateSourcePage rateSourcePage,
            NonEmptyToken rateSourcePageHeading,
            BusinessCenterTime fixingTime) {
        if (rateSource == null) {
            throw new IllegalArgumentException("rateSource is required");
        }
        this.rateSource = rateSource;
        this.rateSourcePage = rateSourcePage;
        this.fixingTime = fixingTime;
        this.rateSourcePageHeading = rateSourcePageHeading;
    }

    public InformationProvider getRateSource() { return rateSource; }

    public RateSourcePage getRateSourcePage() { return rateSourcePage; }

    public NonEmptyToken getRateSourcePageHeading() { return rateSourcePageHeading; }

    public BusinessCenterTime getFixingTime() { return fixingTime; }

    public void setRateSource(InformationProvider v) {
        if (v == null) {
            throw new IllegalArgumentException("rateSource is required");
        }
        this.rateSource = v;
    }

    public void setRateSourcePage(RateSourcePage v) {
        this.rateSourcePage = v;
    }

    public void setRateSourcePageHeading(NonEmptyToken v) {
        this.rateSourcePageHeading = v;
    }

    public void setFixingTime(BusinessCenterTime v) {
        this.fixingTime = v;
    }

}
