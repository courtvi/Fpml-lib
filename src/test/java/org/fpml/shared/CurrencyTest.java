package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CurrencyTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI currencyScheme = SampleValues.uri();

        Currency currency = new Currency(value, currencyScheme);

        assertThat(currency.getCurrency()).isSameAs(value);
        assertThat(currency.getCurrencyScheme()).isSameAs(currencyScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        Currency currency = new Currency(SampleValues.scheme(), null);

        assertThat(currency.getCurrencyScheme()).isNull();
    }

    @Test
    void shouldRejectANullCurrency() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Currency(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("currency value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        Currency currency = new Currency(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newCurrencyScheme = SampleValues.uri();

        currency.setCurrency(newValue);
        assertThat(currency.getCurrency()).isSameAs(newValue);
        currency.setCurrencyScheme(newCurrencyScheme);
        assertThat(currency.getCurrencyScheme()).isSameAs(newCurrencyScheme);
    }

    @Test
    void shouldRejectANullCurrencyInTheSetterAndKeepThePreviousOne() {
        Currency currency = new Currency(SampleValues.scheme(), SampleValues.uri());
        Scheme before = currency.getCurrency();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> currency.setCurrency(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("currency value must not be null");
        assertThat(currency.getCurrency()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheCurrencyScheme() {
        Currency currency = new Currency(SampleValues.scheme(), SampleValues.uri());

        currency.setCurrencyScheme(null);

        assertThat(currency.getCurrencyScheme()).isNull();
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        Currency currency = new Currency(SampleValues.scheme());

        assertThat(currency.getCurrencyScheme().getNonEmptyURI()).isEqualTo(URI.create("http://www.fpml.org/coding-scheme/external/iso4217"));
    }

    @Test
    void shouldRejectANullCurrencyWithTheShortConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Currency(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("currency value must not be null");
    }
}
