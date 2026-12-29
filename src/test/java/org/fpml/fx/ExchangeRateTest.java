package org.fpml.fx;

import org.fpml.SampleValues;
import org.fpml.shared.PositiveDecimal;
import org.fpml.shared.QuotedCurrencyPair;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ExchangeRateTest {

    @Test
    void shouldKeepEveryElement() {
        QuotedCurrencyPair quotedCurrencyPair = SampleValues.quotedCurrencyPair();
        PositiveDecimal rate = SampleValues.positiveDecimal();
        PositiveDecimal spotRate = SampleValues.positiveDecimal();
        BigDecimal forwardPoints = new BigDecimal("1.5");
        PointValue pointValue = SampleValues.pointValue();
        List<CrossRate> crossRates = List.of(SampleValues.crossRate());

        ExchangeRate exchangeRate = new ExchangeRate(quotedCurrencyPair, rate, spotRate, forwardPoints, pointValue, crossRates);

        assertThat(exchangeRate.getQuotedCurrencyPair()).isSameAs(quotedCurrencyPair);
        assertThat(exchangeRate.getRate()).isSameAs(rate);
        assertThat(exchangeRate.getSpotRate()).isSameAs(spotRate);
        assertThat(exchangeRate.getForwardPoints()).isSameAs(forwardPoints);
        assertThat(exchangeRate.getPointValue()).isSameAs(pointValue);
        assertThat(exchangeRate.getCrossRates()).containsExactlyElementsOf(crossRates);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        ExchangeRate exchangeRate = new ExchangeRate(SampleValues.quotedCurrencyPair(), SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), new BigDecimal("1.5"), null, null);

        assertThat(exchangeRate.getPointValue()).isNull();
        assertThat(exchangeRate.getCrossRates()).isEmpty();
    }

    @Test
    void shouldRejectANullQuotedCurrencyPair() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExchangeRate(null, SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), new BigDecimal("1.5"), SampleValues.pointValue(), List.of(SampleValues.crossRate())))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("quotedCurrencyPair is required");
    }

    @Test
    void shouldRejectANullRate() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExchangeRate(SampleValues.quotedCurrencyPair(), null, SampleValues.positiveDecimal(), new BigDecimal("1.5"), SampleValues.pointValue(), List.of(SampleValues.crossRate())))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("rate is required");
    }

    @Test
    void shouldRejectANullSpotRate() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExchangeRate(SampleValues.quotedCurrencyPair(), SampleValues.positiveDecimal(), null, new BigDecimal("1.5"), SampleValues.pointValue(), List.of(SampleValues.crossRate())))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("forwardPoints requires spotRate");
    }

    @Test
    void shouldRejectANullForwardPoints() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExchangeRate(SampleValues.quotedCurrencyPair(), SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), null, SampleValues.pointValue(), List.of(SampleValues.crossRate())))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("pointValue requires forwardPoints");
    }

    @Test
    void shouldReplaceEveryElement() {
        ExchangeRate exchangeRate = new ExchangeRate(SampleValues.quotedCurrencyPair(), SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), new BigDecimal("1.5"), SampleValues.pointValue(), List.of(SampleValues.crossRate()));
        QuotedCurrencyPair newQuotedCurrencyPair = SampleValues.quotedCurrencyPair();
        PositiveDecimal newRate = SampleValues.positiveDecimal();
        PositiveDecimal newSpotRate = SampleValues.positiveDecimal();
        BigDecimal newForwardPoints = new BigDecimal("2.5");
        PointValue newPointValue = SampleValues.pointValue();
        List<CrossRate> newCrossRates = List.of(SampleValues.crossRate());

        exchangeRate.setQuotedCurrencyPair(newQuotedCurrencyPair);
        assertThat(exchangeRate.getQuotedCurrencyPair()).isSameAs(newQuotedCurrencyPair);
        exchangeRate.setRate(newRate);
        assertThat(exchangeRate.getRate()).isSameAs(newRate);
        exchangeRate.setSpotRate(newSpotRate);
        assertThat(exchangeRate.getSpotRate()).isSameAs(newSpotRate);
        exchangeRate.setForwardPoints(newForwardPoints);
        assertThat(exchangeRate.getForwardPoints()).isSameAs(newForwardPoints);
        exchangeRate.setPointValue(newPointValue);
        assertThat(exchangeRate.getPointValue()).isSameAs(newPointValue);
        exchangeRate.setCrossRates(newCrossRates);
        assertThat(exchangeRate.getCrossRates()).containsExactlyElementsOf(newCrossRates);
    }

    @Test
    void shouldRejectANullQuotedCurrencyPairInTheSetterAndKeepThePreviousOne() {
        ExchangeRate exchangeRate = new ExchangeRate(SampleValues.quotedCurrencyPair(), SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), new BigDecimal("1.5"), SampleValues.pointValue(), List.of(SampleValues.crossRate()));
        QuotedCurrencyPair before = exchangeRate.getQuotedCurrencyPair();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> exchangeRate.setQuotedCurrencyPair(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("quotedCurrencyPair is required");
        assertThat(exchangeRate.getQuotedCurrencyPair()).isSameAs(before);
    }

    @Test
    void shouldRejectANullRateInTheSetterAndKeepThePreviousOne() {
        ExchangeRate exchangeRate = new ExchangeRate(SampleValues.quotedCurrencyPair(), SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), new BigDecimal("1.5"), SampleValues.pointValue(), List.of(SampleValues.crossRate()));
        PositiveDecimal before = exchangeRate.getRate();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> exchangeRate.setRate(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("rate is required");
        assertThat(exchangeRate.getRate()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheSpotRate() {
        ExchangeRate exchangeRate = new ExchangeRate(SampleValues.quotedCurrencyPair(), SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), new BigDecimal("1.5"), SampleValues.pointValue(), List.of(SampleValues.crossRate()));

        exchangeRate.setSpotRate(null);

        assertThat(exchangeRate.getSpotRate()).isNull();
    }

    @Test
    void shouldRemoveTheForwardPoints() {
        ExchangeRate exchangeRate = new ExchangeRate(SampleValues.quotedCurrencyPair(), SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), new BigDecimal("1.5"), SampleValues.pointValue(), List.of(SampleValues.crossRate()));

        exchangeRate.setForwardPoints(null);

        assertThat(exchangeRate.getForwardPoints()).isNull();
    }

    @Test
    void shouldRemoveThePointValue() {
        ExchangeRate exchangeRate = new ExchangeRate(SampleValues.quotedCurrencyPair(), SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), new BigDecimal("1.5"), SampleValues.pointValue(), List.of(SampleValues.crossRate()));

        exchangeRate.setPointValue(null);

        assertThat(exchangeRate.getPointValue()).isNull();
    }

    @Test
    void shouldRemoveTheCrossRates() {
        ExchangeRate exchangeRate = new ExchangeRate(SampleValues.quotedCurrencyPair(), SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), new BigDecimal("1.5"), SampleValues.pointValue(), List.of(SampleValues.crossRate()));

        exchangeRate.setCrossRates(null);

        assertThat(exchangeRate.getCrossRates()).isEmpty();
    }

    @Test
    void shouldCopyTheCrossRates() {
        List<CrossRate> source = new ArrayList<>(List.of(SampleValues.crossRate()));
        ExchangeRate exchangeRate = new ExchangeRate(SampleValues.quotedCurrencyPair(), SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), new BigDecimal("1.5"), SampleValues.pointValue(), source);
        source.add(SampleValues.crossRate());

        assertThat(exchangeRate.getCrossRates()).hasSize(1);
        assertThatThrownBy(() -> exchangeRate.getCrossRates().add(SampleValues.crossRate()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
