package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.xsd.Id;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PositiveMoneyTest {

    @Test
    void shouldKeepEveryElement() {
        Currency currency = SampleValues.currency();
        PositiveDecimal amount = SampleValues.positiveDecimal();
        Id id = SampleValues.id();

        PositiveMoney positiveMoney = new PositiveMoney(currency, amount, id);

        assertThat(positiveMoney.getCurrency()).isSameAs(currency);
        assertThat(positiveMoney.getAmount()).isSameAs(amount);
        assertThat(positiveMoney.getId()).isSameAs(id);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        PositiveMoney positiveMoney = new PositiveMoney(SampleValues.currency(), SampleValues.positiveDecimal(), null);

        assertThat(positiveMoney.getId()).isNull();
    }

    @Test
    void shouldRejectANullCurrency() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PositiveMoney(null, SampleValues.positiveDecimal(), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("currency is required");
    }

    @Test
    void shouldRejectANullAmount() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PositiveMoney(SampleValues.currency(), null, SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("amount is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        PositiveMoney positiveMoney = new PositiveMoney(SampleValues.currency(), SampleValues.positiveDecimal(), SampleValues.id());
        Currency newCurrency = SampleValues.currency();
        PositiveDecimal newAmount = SampleValues.positiveDecimal();
        Id newId = SampleValues.id();

        positiveMoney.setCurrency(newCurrency);
        assertThat(positiveMoney.getCurrency()).isSameAs(newCurrency);
        positiveMoney.setAmount(newAmount);
        assertThat(positiveMoney.getAmount()).isSameAs(newAmount);
        positiveMoney.setId(newId);
        assertThat(positiveMoney.getId()).isSameAs(newId);
    }

    @Test
    void shouldRejectANullCurrencyInTheSetterAndKeepThePreviousOne() {
        PositiveMoney positiveMoney = new PositiveMoney(SampleValues.currency(), SampleValues.positiveDecimal(), SampleValues.id());
        Currency before = positiveMoney.getCurrency();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> positiveMoney.setCurrency(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("currency is required");
        assertThat(positiveMoney.getCurrency()).isSameAs(before);
    }

    @Test
    void shouldRejectANullAmountInTheSetterAndKeepThePreviousOne() {
        PositiveMoney positiveMoney = new PositiveMoney(SampleValues.currency(), SampleValues.positiveDecimal(), SampleValues.id());
        PositiveDecimal before = positiveMoney.getAmount();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> positiveMoney.setAmount(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("amount is required");
        assertThat(positiveMoney.getAmount()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheId() {
        PositiveMoney positiveMoney = new PositiveMoney(SampleValues.currency(), SampleValues.positiveDecimal(), SampleValues.id());

        positiveMoney.setId(null);

        assertThat(positiveMoney.getId()).isNull();
    }
}
