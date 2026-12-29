package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.xsd.Id;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NonNegativeMoneyTest {

    @Test
    void shouldKeepEveryElement() {
        Currency currency = SampleValues.currency();
        NonNegativeDecimal amount = SampleValues.nonNegativeDecimal();
        Id id = SampleValues.id();

        NonNegativeMoney nonNegativeMoney = new NonNegativeMoney(currency, amount, id);

        assertThat(nonNegativeMoney.getCurrency()).isSameAs(currency);
        assertThat(nonNegativeMoney.getAmount()).isSameAs(amount);
        assertThat(nonNegativeMoney.getId()).isSameAs(id);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        NonNegativeMoney nonNegativeMoney = new NonNegativeMoney(SampleValues.currency(), SampleValues.nonNegativeDecimal(), null);

        assertThat(nonNegativeMoney.getId()).isNull();
    }

    @Test
    void shouldRejectANullCurrency() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new NonNegativeMoney(null, SampleValues.nonNegativeDecimal(), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("currency is required");
    }

    @Test
    void shouldRejectANullAmount() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new NonNegativeMoney(SampleValues.currency(), null, SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("amount is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        NonNegativeMoney nonNegativeMoney = new NonNegativeMoney(SampleValues.currency(), SampleValues.nonNegativeDecimal(), SampleValues.id());
        Currency newCurrency = SampleValues.currency();
        NonNegativeDecimal newAmount = SampleValues.nonNegativeDecimal();
        Id newId = SampleValues.id();

        nonNegativeMoney.setCurrency(newCurrency);
        assertThat(nonNegativeMoney.getCurrency()).isSameAs(newCurrency);
        nonNegativeMoney.setAmount(newAmount);
        assertThat(nonNegativeMoney.getAmount()).isSameAs(newAmount);
        nonNegativeMoney.setId(newId);
        assertThat(nonNegativeMoney.getId()).isSameAs(newId);
    }

    @Test
    void shouldRejectANullCurrencyInTheSetterAndKeepThePreviousOne() {
        NonNegativeMoney nonNegativeMoney = new NonNegativeMoney(SampleValues.currency(), SampleValues.nonNegativeDecimal(), SampleValues.id());
        Currency before = nonNegativeMoney.getCurrency();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> nonNegativeMoney.setCurrency(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("currency is required");
        assertThat(nonNegativeMoney.getCurrency()).isSameAs(before);
    }

    @Test
    void shouldRejectANullAmountInTheSetterAndKeepThePreviousOne() {
        NonNegativeMoney nonNegativeMoney = new NonNegativeMoney(SampleValues.currency(), SampleValues.nonNegativeDecimal(), SampleValues.id());
        NonNegativeDecimal before = nonNegativeMoney.getAmount();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> nonNegativeMoney.setAmount(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("amount is required");
        assertThat(nonNegativeMoney.getAmount()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheId() {
        NonNegativeMoney nonNegativeMoney = new NonNegativeMoney(SampleValues.currency(), SampleValues.nonNegativeDecimal(), SampleValues.id());

        nonNegativeMoney.setId(null);

        assertThat(nonNegativeMoney.getId()).isNull();
    }
}
