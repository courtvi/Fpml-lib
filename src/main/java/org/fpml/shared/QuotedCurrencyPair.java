package org.fpml.shared;

import org.fpml.enums.QuoteBasisEnum;

/**
 * FpML complexType {@code QuotedCurrencyPair}: sequence {@code currency1}, {@code currency2}, {@code quoteBasis}.
 *
 * <pre>{@code
 * <quotedCurrencyPair>
 *   <currency1>EUR</currency1>
 *   <currency2>USD</currency2>
 *   <quoteBasis>Currency2PerCurrency1</quoteBasis>
 * </quotedCurrencyPair>
 * }</pre>
 */
public final class QuotedCurrencyPair {

    private Currency currency1;
    private Currency currency2;
    private QuoteBasisEnum quoteBasis;

    public QuotedCurrencyPair(Currency currency1, Currency currency2, QuoteBasisEnum quoteBasis) {
        if (currency1 == null) {
            throw new IllegalArgumentException("currency1 is required");
        }
        if (currency2 == null) {
            throw new IllegalArgumentException("currency2 is required");
        }
        if (quoteBasis == null) {
            throw new IllegalArgumentException("quoteBasis is required");
        }
        this.currency1 = currency1;
        this.currency2 = currency2;
        this.quoteBasis = quoteBasis;
    }

    public Currency getCurrency1() {
        return currency1;
    }

    public Currency getCurrency2() {
        return currency2;
    }

    public QuoteBasisEnum getQuoteBasis() {
        return quoteBasis;
    }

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
}
