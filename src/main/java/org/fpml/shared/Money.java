package org.fpml.shared;

import org.fpml.xsd.Id;

import java.math.BigDecimal;

/**
 * FpML complexType {@code Money} (fpml-shared): extension of {@code MoneyBase}
 * (element {@code currency}, attribute {@code id}) with the element {@code amount} of type {@code xsd:decimal}.
 * The amount may be negative.
 */
public final class Money {

    private Currency currency;
    private BigDecimal amount;
    private Id id;

    public Money(Currency currency, BigDecimal amount, Id id) {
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

    public Currency getCurrency() { return currency; }

    public BigDecimal getAmount() { return amount; }

    public Id getId() { return id; }

    public void setCurrency(Currency v) {
        if (v == null) {
            throw new IllegalArgumentException("currency is required");
        }
        this.currency = v;
    }

    public void setAmount(BigDecimal v) {
        if (v == null) {
            throw new IllegalArgumentException("amount is required");
        }
        this.amount = v;
    }

    public void setId(Id v) {
        this.id = v;
    }

}
