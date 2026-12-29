package org.fpml.shared;

/**
 * FpML complexType {@code InformationSource} (fpml-shared):
 * {@code rateSource, rateSourcePage?, rateSourcePageHeading?}.
 */
public final class InformationSource {

    private InformationProvider rateSource;
    private RateSourcePage rateSourcePage;
    private NonEmptyToken rateSourcePageHeading;

    public InformationSource(
            InformationProvider rateSource,
            RateSourcePage rateSourcePage,
            NonEmptyToken rateSourcePageHeading) {
        if (rateSource == null) {
            throw new IllegalArgumentException("rateSource is required");
        }
        this.rateSource = rateSource;
        this.rateSourcePage = rateSourcePage;
        this.rateSourcePageHeading = rateSourcePageHeading;
    }

    public InformationProvider getRateSource() { return rateSource; }
    public RateSourcePage getRateSourcePage() { return rateSourcePage; }
    public NonEmptyToken getRateSourcePageHeading() { return rateSourcePageHeading; }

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

}
