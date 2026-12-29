package org.fpml.fx;

import org.fpml.enums.QuoteBasisEnum;
import org.fpml.shared.Currency;
import org.fpml.shared.PositiveDecimal;

import java.math.BigDecimal;

/**
 * FpML complexType {@code CrossRate} (fpml-fx): extension of {@code QuotedCurrencyPair}
 * ({@code currency1, currency2, quoteBasis}) with {@code rate, (spotRate, forwardPoints?)?}.
 */
public final class CrossRate {

    private Currency currency1;
    private Currency currency2;
    private QuoteBasisEnum quoteBasis;
    private PositiveDecimal rate;
    private PositiveDecimal spotRate;
    private BigDecimal forwardPoints;

    public CrossRate(
            Currency currency1,
            Currency currency2,
            QuoteBasisEnum quoteBasis,
            PositiveDecimal rate,
            PositiveDecimal spotRate,
            BigDecimal forwardPoints) {
        if (currency1 == null) throw new IllegalArgumentException("currency1 is required");
        if (currency2 == null) throw new IllegalArgumentException("currency2 is required");
        if (quoteBasis == null) throw new IllegalArgumentException("quoteBasis is required");
        if (rate == null) throw new IllegalArgumentException("rate is required");
        if (forwardPoints != null && spotRate == null) {
            throw new IllegalArgumentException("forwardPoints requires spotRate");
        }
        this.currency1 = currency1;
        this.currency2 = currency2;
        this.quoteBasis = quoteBasis;
        this.rate = rate;
        this.spotRate = spotRate;
        this.forwardPoints = forwardPoints;
    }

    public Currency getCurrency1() { return currency1; }
    public Currency getCurrency2() { return currency2; }
    public QuoteBasisEnum getQuoteBasis() { return quoteBasis; }
    public PositiveDecimal getRate() { return rate; }
    public PositiveDecimal getSpotRate() { return spotRate; }
    public BigDecimal getForwardPoints() { return forwardPoints; }

    public void setCurrency1(Currency v) {
        if (v == null) {
            throw new IllegalArgumentException("currency1 is required");
        }
        this.currency1 = v;
    }

    public void setCurrency2(Currency v) {
        if (v == null) {
            throw new IllegalArgumentException("currency2 is required");
        }
        this.currency2 = v;
    }

    public void setQuoteBasis(QuoteBasisEnum v) {
        if (v == null) {
            throw new IllegalArgumentException("quoteBasis is required");
        }
        this.quoteBasis = v;
    }

    public void setRate(PositiveDecimal v) {
        if (v == null) {
            throw new IllegalArgumentException("rate is required");
        }
        this.rate = v;
    }

    public void setSpotRate(PositiveDecimal v) {
        this.spotRate = v;
    }

    public void setForwardPoints(BigDecimal v) {
        this.forwardPoints = v;
    }

}
