package org.fpml.fx;

import org.fpml.shared.PositiveDecimal;
import org.fpml.shared.QuotedCurrencyPair;

import java.math.BigDecimal;
import java.util.List;
/**
 * FpML complexType {@code ExchangeRate} (fpml-fx):
 * {@code quotedCurrencyPair, rate, (spotRate, (forwardPoints, pointValue?)?)?, crossRate*}.
 *
 * <pre>{@code
 * <exchangeRate>
 *   <quotedCurrencyPair>...</quotedCurrencyPair>
 *   <rate>0.9175</rate>
 *   <spotRate>0.9130</spotRate>
 *   <forwardPoints>0.0045</forwardPoints>
 * </exchangeRate>
 * }</pre>
 */
public final class ExchangeRate {

    private QuotedCurrencyPair quotedCurrencyPair;
    private PositiveDecimal rate;
    private PositiveDecimal spotRate;
    private BigDecimal forwardPoints;
    private PointValue pointValue;
    private List<CrossRate> crossRates;

    public ExchangeRate(
            QuotedCurrencyPair quotedCurrencyPair,
            PositiveDecimal rate,
            PositiveDecimal spotRate,
            BigDecimal forwardPoints,
            PointValue pointValue,
            List<CrossRate> crossRates) {
        crossRates = crossRates == null ? List.of() : crossRates;
        if (quotedCurrencyPair == null) {
            throw new IllegalArgumentException("quotedCurrencyPair is required");
        }
        if (rate == null) {
            throw new IllegalArgumentException("rate is required");
        }
        if (forwardPoints != null && spotRate == null) {
            throw new IllegalArgumentException("forwardPoints requires spotRate");
        }
        if (pointValue != null && forwardPoints == null) {
            throw new IllegalArgumentException("pointValue requires forwardPoints");
        }
        this.quotedCurrencyPair = quotedCurrencyPair;
        this.rate = rate;
        this.spotRate = spotRate;
        this.forwardPoints = forwardPoints;
        this.pointValue = pointValue;
        this.crossRates = List.copyOf(crossRates);
    }

    public QuotedCurrencyPair getQuotedCurrencyPair() { return quotedCurrencyPair; }

    public PositiveDecimal getRate() { return rate; }

    public PositiveDecimal getSpotRate() { return spotRate; }

    public BigDecimal getForwardPoints() { return forwardPoints; }

    public PointValue getPointValue() { return pointValue; }

    public List<CrossRate> getCrossRates() { return crossRates; }

    public void setQuotedCurrencyPair(QuotedCurrencyPair v) {
        if (v == null) {
            throw new IllegalArgumentException("quotedCurrencyPair is required");
        }
        this.quotedCurrencyPair = v;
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

    public void setPointValue(PointValue v) {
        this.pointValue = v;
    }

    public void setCrossRates(List<CrossRate> v) {
        this.crossRates = v == null ? List.of() : List.copyOf(v);
    }

}
