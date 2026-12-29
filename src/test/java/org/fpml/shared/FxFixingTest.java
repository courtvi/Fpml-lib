package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FxFixingTest {

    @Test
    void shouldKeepEveryElement() {
        QuotedCurrencyPair quotedCurrencyPair = SampleValues.quotedCurrencyPair();
        LocalDate fixingDate = LocalDate.of(2026, 12, 30);
        FxSpotRateSource fxSpotRateSource = SampleValues.fxSpotRateSource();

        FxFixing fxFixing = new FxFixing(quotedCurrencyPair, fixingDate, fxSpotRateSource);

        assertThat(fxFixing.getQuotedCurrencyPair()).isSameAs(quotedCurrencyPair);
        assertThat(fxFixing.getFixingDate()).isSameAs(fixingDate);
        assertThat(fxFixing.getFxSpotRateSource()).isSameAs(fxSpotRateSource);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        FxFixing fxFixing = new FxFixing(SampleValues.quotedCurrencyPair(), null, null);

        assertThat(fxFixing.getFixingDate()).isNull();
        assertThat(fxFixing.getFxSpotRateSource()).isNull();
    }

    @Test
    void shouldRejectANullQuotedCurrencyPair() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxFixing(null, LocalDate.of(2026, 12, 30), SampleValues.fxSpotRateSource()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("quotedCurrencyPair is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        FxFixing fxFixing = new FxFixing(SampleValues.quotedCurrencyPair(), LocalDate.of(2026, 12, 30), SampleValues.fxSpotRateSource());
        QuotedCurrencyPair newQuotedCurrencyPair = SampleValues.quotedCurrencyPair();
        LocalDate newFixingDate = LocalDate.of(2026, 12, 31);
        FxSpotRateSource newFxSpotRateSource = SampleValues.fxSpotRateSource();

        fxFixing.setQuotedCurrencyPair(newQuotedCurrencyPair);
        assertThat(fxFixing.getQuotedCurrencyPair()).isSameAs(newQuotedCurrencyPair);
        fxFixing.setFixingDate(newFixingDate);
        assertThat(fxFixing.getFixingDate()).isSameAs(newFixingDate);
        fxFixing.setFxSpotRateSource(newFxSpotRateSource);
        assertThat(fxFixing.getFxSpotRateSource()).isSameAs(newFxSpotRateSource);
    }

    @Test
    void shouldRejectANullQuotedCurrencyPairInTheSetterAndKeepThePreviousOne() {
        FxFixing fxFixing = new FxFixing(SampleValues.quotedCurrencyPair(), LocalDate.of(2026, 12, 30), SampleValues.fxSpotRateSource());
        QuotedCurrencyPair before = fxFixing.getQuotedCurrencyPair();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> fxFixing.setQuotedCurrencyPair(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("quotedCurrencyPair is required");
        assertThat(fxFixing.getQuotedCurrencyPair()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheFixingDate() {
        FxFixing fxFixing = new FxFixing(SampleValues.quotedCurrencyPair(), LocalDate.of(2026, 12, 30), SampleValues.fxSpotRateSource());

        fxFixing.setFixingDate(null);

        assertThat(fxFixing.getFixingDate()).isNull();
    }

    @Test
    void shouldRemoveTheFxSpotRateSource() {
        FxFixing fxFixing = new FxFixing(SampleValues.quotedCurrencyPair(), LocalDate.of(2026, 12, 30), SampleValues.fxSpotRateSource());

        fxFixing.setFxSpotRateSource(null);

        assertThat(fxFixing.getFxSpotRateSource()).isNull();
    }
}
