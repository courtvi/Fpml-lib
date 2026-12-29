package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.enums.QuoteBasisEnum;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class QuotedCurrencyPairTest {

    @Test
    void shouldKeepEveryElement() {
        Currency currency1 = SampleValues.currency();
        Currency currency2 = SampleValues.currency();
        QuoteBasisEnum quoteBasis = QuoteBasisEnum.CURRENCY1_PER_CURRENCY2;

        QuotedCurrencyPair quotedCurrencyPair = new QuotedCurrencyPair(currency1, currency2, quoteBasis);

        assertThat(quotedCurrencyPair.getCurrency1()).isSameAs(currency1);
        assertThat(quotedCurrencyPair.getCurrency2()).isSameAs(currency2);
        assertThat(quotedCurrencyPair.getQuoteBasis()).isSameAs(quoteBasis);
    }

    @Test
    void shouldRejectANullCurrency1() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new QuotedCurrencyPair(null, SampleValues.currency(), QuoteBasisEnum.CURRENCY1_PER_CURRENCY2))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("currency1 is required");
    }

    @Test
    void shouldRejectANullCurrency2() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new QuotedCurrencyPair(SampleValues.currency(), null, QuoteBasisEnum.CURRENCY1_PER_CURRENCY2))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("currency2 is required");
    }

    @Test
    void shouldRejectANullQuoteBasis() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new QuotedCurrencyPair(SampleValues.currency(), SampleValues.currency(), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("quoteBasis is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        QuotedCurrencyPair quotedCurrencyPair = new QuotedCurrencyPair(SampleValues.currency(), SampleValues.currency(), QuoteBasisEnum.CURRENCY1_PER_CURRENCY2);
        Currency newCurrency1 = SampleValues.currency();
        Currency newCurrency2 = SampleValues.currency();
        QuoteBasisEnum newQuoteBasis = QuoteBasisEnum.CURRENCY2_PER_CURRENCY1;

        quotedCurrencyPair.setCurrency1(newCurrency1);
        assertThat(quotedCurrencyPair.getCurrency1()).isSameAs(newCurrency1);
        quotedCurrencyPair.setCurrency2(newCurrency2);
        assertThat(quotedCurrencyPair.getCurrency2()).isSameAs(newCurrency2);
        quotedCurrencyPair.setQuoteBasis(newQuoteBasis);
        assertThat(quotedCurrencyPair.getQuoteBasis()).isSameAs(newQuoteBasis);
    }

    @Test
    void shouldRejectANullCurrency1InTheSetterAndKeepThePreviousOne() {
        QuotedCurrencyPair quotedCurrencyPair = new QuotedCurrencyPair(SampleValues.currency(), SampleValues.currency(), QuoteBasisEnum.CURRENCY1_PER_CURRENCY2);
        Currency before = quotedCurrencyPair.getCurrency1();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> quotedCurrencyPair.setCurrency1(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("currency1 is required");
        assertThat(quotedCurrencyPair.getCurrency1()).isSameAs(before);
    }

    @Test
    void shouldRejectANullCurrency2InTheSetterAndKeepThePreviousOne() {
        QuotedCurrencyPair quotedCurrencyPair = new QuotedCurrencyPair(SampleValues.currency(), SampleValues.currency(), QuoteBasisEnum.CURRENCY1_PER_CURRENCY2);
        Currency before = quotedCurrencyPair.getCurrency2();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> quotedCurrencyPair.setCurrency2(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("currency2 is required");
        assertThat(quotedCurrencyPair.getCurrency2()).isSameAs(before);
    }

    @Test
    void shouldRejectANullQuoteBasisInTheSetterAndKeepThePreviousOne() {
        QuotedCurrencyPair quotedCurrencyPair = new QuotedCurrencyPair(SampleValues.currency(), SampleValues.currency(), QuoteBasisEnum.CURRENCY1_PER_CURRENCY2);
        QuoteBasisEnum before = quotedCurrencyPair.getQuoteBasis();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> quotedCurrencyPair.setQuoteBasis(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("quoteBasis is required");
        assertThat(quotedCurrencyPair.getQuoteBasis()).isSameAs(before);
    }
}
