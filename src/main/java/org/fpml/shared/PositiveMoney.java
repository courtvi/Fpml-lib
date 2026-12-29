package org.fpml.shared;

import org.fpml.xsd.Id;

/**
 * FpML complexType {@code PositiveMoney} (fpml-shared): extension of {@code MoneyBase}
 * (element {@code currency}, attribute {@code id}) with the element {@code amount} of type {@code PositiveDecimal}.
 */
public final class PositiveMoney {

    private Currency currency;
    private PositiveDecimal amount;
    private Id id;

    public PositiveMoney(Currency currency, PositiveDecimal amount, Id id) {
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

    public PositiveDecimal getAmount() { return amount; }

    public Id getId() { return id; }

    public void setCurrency(Currency v) {
        if (v == null) {
            throw new IllegalArgumentException("currency is required");
        }
        this.currency = v;
    }

    public void setAmount(PositiveDecimal v) {
        if (v == null) {
            throw new IllegalArgumentException("amount is required");
        }
        this.amount = v;
    }

    public void setId(Id v) {
        this.id = v;
    }

}
