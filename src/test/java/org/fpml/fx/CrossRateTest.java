package org.fpml.fx;

import org.fpml.SampleValues;
import org.fpml.enums.QuoteBasisEnum;
import org.fpml.shared.Currency;
import org.fpml.shared.PositiveDecimal;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CrossRateTest {

    @Test
    void shouldKeepEveryElement() {
        Currency currency1 = SampleValues.currency();
        Currency currency2 = SampleValues.currency();
        QuoteBasisEnum quoteBasis = QuoteBasisEnum.CURRENCY1_PER_CURRENCY2;
        PositiveDecimal rate = SampleValues.positiveDecimal();
        PositiveDecimal spotRate = SampleValues.positiveDecimal();
        BigDecimal forwardPoints = new BigDecimal("1.5");

        CrossRate crossRate = new CrossRate(currency1, currency2, quoteBasis, rate, spotRate, forwardPoints);

        assertThat(crossRate.getCurrency1()).isSameAs(currency1);
        assertThat(crossRate.getCurrency2()).isSameAs(currency2);
        assertThat(crossRate.getQuoteBasis()).isSameAs(quoteBasis);
        assertThat(crossRate.getRate()).isSameAs(rate);
        assertThat(crossRate.getSpotRate()).isSameAs(spotRate);
        assertThat(crossRate.getForwardPoints()).isSameAs(forwardPoints);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        CrossRate crossRate = new CrossRate(SampleValues.currency(), SampleValues.currency(), QuoteBasisEnum.CURRENCY1_PER_CURRENCY2, SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), null);

        assertThat(crossRate.getForwardPoints()).isNull();
    }

    @Test
    void shouldRejectANullCurrency1() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new CrossRate(null, SampleValues.currency(), QuoteBasisEnum.CURRENCY1_PER_CURRENCY2, SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), new BigDecimal("1.5")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("currency1 is required");
    }

    @Test
    void shouldRejectANullCurrency2() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new CrossRate(SampleValues.currency(), null, QuoteBasisEnum.CURRENCY1_PER_CURRENCY2, SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), new BigDecimal("1.5")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("currency2 is required");
    }

    @Test
    void shouldRejectANullQuoteBasis() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new CrossRate(SampleValues.currency(), SampleValues.currency(), null, SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), new BigDecimal("1.5")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("quoteBasis is required");
    }

    @Test
    void shouldRejectANullRate() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new CrossRate(SampleValues.currency(), SampleValues.currency(), QuoteBasisEnum.CURRENCY1_PER_CURRENCY2, null, SampleValues.positiveDecimal(), new BigDecimal("1.5")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("rate is required");
    }

    @Test
    void shouldRejectANullSpotRate() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new CrossRate(SampleValues.currency(), SampleValues.currency(), QuoteBasisEnum.CURRENCY1_PER_CURRENCY2, SampleValues.positiveDecimal(), null, new BigDecimal("1.5")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("forwardPoints requires spotRate");
    }

    @Test
    void shouldReplaceEveryElement() {
        CrossRate crossRate = new CrossRate(SampleValues.currency(), SampleValues.currency(), QuoteBasisEnum.CURRENCY1_PER_CURRENCY2, SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), new BigDecimal("1.5"));
        Currency newCurrency1 = SampleValues.currency();
        Currency newCurrency2 = SampleValues.currency();
        QuoteBasisEnum newQuoteBasis = QuoteBasisEnum.CURRENCY2_PER_CURRENCY1;
        PositiveDecimal newRate = SampleValues.positiveDecimal();
        PositiveDecimal newSpotRate = SampleValues.positiveDecimal();
        BigDecimal newForwardPoints = new BigDecimal("2.5");

        crossRate.setCurrency1(newCurrency1);
        assertThat(crossRate.getCurrency1()).isSameAs(newCurrency1);
        crossRate.setCurrency2(newCurrency2);
        assertThat(crossRate.getCurrency2()).isSameAs(newCurrency2);
        crossRate.setQuoteBasis(newQuoteBasis);
        assertThat(crossRate.getQuoteBasis()).isSameAs(newQuoteBasis);
        crossRate.setRate(newRate);
        assertThat(crossRate.getRate()).isSameAs(newRate);
        crossRate.setSpotRate(newSpotRate);
        assertThat(crossRate.getSpotRate()).isSameAs(newSpotRate);
        crossRate.setForwardPoints(newForwardPoints);
        assertThat(crossRate.getForwardPoints()).isSameAs(newForwardPoints);
    }

    @Test
    void shouldRejectANullCurrency1InTheSetterAndKeepThePreviousOne() {
        CrossRate crossRate = new CrossRate(SampleValues.currency(), SampleValues.currency(), QuoteBasisEnum.CURRENCY1_PER_CURRENCY2, SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), new BigDecimal("1.5"));
        Currency before = crossRate.getCurrency1();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> crossRate.setCurrency1(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("currency1 is required");
        assertThat(crossRate.getCurrency1()).isSameAs(before);
    }

    @Test
    void shouldRejectANullCurrency2InTheSetterAndKeepThePreviousOne() {
        CrossRate crossRate = new CrossRate(SampleValues.currency(), SampleValues.currency(), QuoteBasisEnum.CURRENCY1_PER_CURRENCY2, SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), new BigDecimal("1.5"));
        Currency before = crossRate.getCurrency2();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> crossRate.setCurrency2(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("currency2 is required");
        assertThat(crossRate.getCurrency2()).isSameAs(before);
    }

    @Test
    void shouldRejectANullQuoteBasisInTheSetterAndKeepThePreviousOne() {
        CrossRate crossRate = new CrossRate(SampleValues.currency(), SampleValues.currency(), QuoteBasisEnum.CURRENCY1_PER_CURRENCY2, SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), new BigDecimal("1.5"));
        QuoteBasisEnum before = crossRate.getQuoteBasis();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> crossRate.setQuoteBasis(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("quoteBasis is required");
        assertThat(crossRate.getQuoteBasis()).isSameAs(before);
    }

    @Test
    void shouldRejectANullRateInTheSetterAndKeepThePreviousOne() {
        CrossRate crossRate = new CrossRate(SampleValues.currency(), SampleValues.currency(), QuoteBasisEnum.CURRENCY1_PER_CURRENCY2, SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), new BigDecimal("1.5"));
        PositiveDecimal before = crossRate.getRate();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> crossRate.setRate(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("rate is required");
        assertThat(crossRate.getRate()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheSpotRate() {
        CrossRate crossRate = new CrossRate(SampleValues.currency(), SampleValues.currency(), QuoteBasisEnum.CURRENCY1_PER_CURRENCY2, SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), new BigDecimal("1.5"));

        crossRate.setSpotRate(null);

        assertThat(crossRate.getSpotRate()).isNull();
    }

    @Test
    void shouldRemoveTheForwardPoints() {
        CrossRate crossRate = new CrossRate(SampleValues.currency(), SampleValues.currency(), QuoteBasisEnum.CURRENCY1_PER_CURRENCY2, SampleValues.positiveDecimal(), SampleValues.positiveDecimal(), new BigDecimal("1.5"));

        crossRate.setForwardPoints(null);

        assertThat(crossRate.getForwardPoints()).isNull();
    }
}
