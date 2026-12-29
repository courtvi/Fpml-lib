package org.fpml.shared;

import java.time.LocalDate;
/**
 * FpML complexType {@code FxFixing} (fpml-shared): {@code quotedCurrencyPair, fixingDate?, fxSpotRateSource?}.
 */
public final class FxFixing {

    private QuotedCurrencyPair quotedCurrencyPair;
    private LocalDate fixingDate;
    private FxSpotRateSource fxSpotRateSource;

    public FxFixing(QuotedCurrencyPair quotedCurrencyPair, LocalDate fixingDate, FxSpotRateSource fxSpotRateSource) {
        if (quotedCurrencyPair == null) {
            throw new IllegalArgumentException("quotedCurrencyPair is required");
        }
        this.quotedCurrencyPair = quotedCurrencyPair;
        this.fixingDate = fixingDate;
        this.fxSpotRateSource = fxSpotRateSource;
    }

    public QuotedCurrencyPair getQuotedCurrencyPair() { return quotedCurrencyPair; }

    public LocalDate getFixingDate() { return fixingDate; }

    public FxSpotRateSource getFxSpotRateSource() { return fxSpotRateSource; }

    public void setQuotedCurrencyPair(QuotedCurrencyPair v) {
        if (v == null) {
            throw new IllegalArgumentException("quotedCurrencyPair is required");
        }
        this.quotedCurrencyPair = v;
    }

    public void setFixingDate(LocalDate v) {
        this.fixingDate = v;
    }

    public void setFxSpotRateSource(FxSpotRateSource v) {
        this.fxSpotRateSource = v;
    }

}
