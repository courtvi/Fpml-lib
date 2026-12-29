package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.xsd.Id;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MoneyTest {

    @Test
    void shouldKeepEveryElement() {
        Currency currency = SampleValues.currency();
        BigDecimal amount = new BigDecimal("1.5");
        Id id = SampleValues.id();

        Money money = new Money(currency, amount, id);

        assertThat(money.getCurrency()).isSameAs(currency);
        assertThat(money.getAmount()).isSameAs(amount);
        assertThat(money.getId()).isSameAs(id);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        Money money = new Money(SampleValues.currency(), new BigDecimal("1.5"), null);

        assertThat(money.getId()).isNull();
    }

    @Test
    void shouldRejectANullCurrency() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Money(null, new BigDecimal("1.5"), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("currency is required");
    }

    @Test
    void shouldRejectANullAmount() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Money(SampleValues.currency(), null, SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("amount is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        Money money = new Money(SampleValues.currency(), new BigDecimal("1.5"), SampleValues.id());
        Currency newCurrency = SampleValues.currency();
        BigDecimal newAmount = new BigDecimal("2.5");
        Id newId = SampleValues.id();

        money.setCurrency(newCurrency);
        assertThat(money.getCurrency()).isSameAs(newCurrency);
        money.setAmount(newAmount);
        assertThat(money.getAmount()).isSameAs(newAmount);
        money.setId(newId);
        assertThat(money.getId()).isSameAs(newId);
    }

    @Test
    void shouldRejectANullCurrencyInTheSetterAndKeepThePreviousOne() {
        Money money = new Money(SampleValues.currency(), new BigDecimal("1.5"), SampleValues.id());
        Currency before = money.getCurrency();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> money.setCurrency(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("currency is required");
        assertThat(money.getCurrency()).isSameAs(before);
    }

    @Test
    void shouldRejectANullAmountInTheSetterAndKeepThePreviousOne() {
        Money money = new Money(SampleValues.currency(), new BigDecimal("1.5"), SampleValues.id());
        BigDecimal before = money.getAmount();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> money.setAmount(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("amount is required");
        assertThat(money.getAmount()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheId() {
        Money money = new Money(SampleValues.currency(), new BigDecimal("1.5"), SampleValues.id());

        money.setId(null);

        assertThat(money.getId()).isNull();
    }
}
