package org.fpml.shared;

import org.fpml.xsd.Id;

/**
 * FpML complexType {@code NonNegativeMoney}: extension of {@code MoneyBase}
 * (element {@code currency}, attribute {@code id}) with the element {@code amount} of type {@code NonNegativeDecimal}.
 *
 * <pre>{@code
 * <paymentAmount>
 *   <currency>EUR</currency>
 *   <amount>10000000</amount>
 * </paymentAmount>
 * }</pre>
 */
public final class NonNegativeMoney {

    private Currency currency;
    private NonNegativeDecimal amount;
    private Id id;

    public NonNegativeMoney(Currency currency, NonNegativeDecimal amount, Id id) {
        if (currency == null) {
            throw new IllegalArgumentException("currency is required");
        }
        if (amount == null) {
            throw new IllegalArgumentException("amount is required");
        }
        this.currency = currency;
        this.amount = amount;
        this.id = id;
    }

    public Currency getCurrency() {
        return currency;
    }

    public NonNegativeDecimal getAmount() {
        return amount;
    }

    public Id getId() {
        return id;
    }

    public void setCurrency(Currency v) {
        if (v == null) {
            throw new IllegalArgumentException("currency is required");
        }
        this.currency = v;
    }

    public void setAmount(NonNegativeDecimal v) {
        if (v == null) {
            throw new IllegalArgumentException("amount is required");
        }
        this.amount = v;
    }

    public void setId(Id v) {
        this.id = v;
    }

}
