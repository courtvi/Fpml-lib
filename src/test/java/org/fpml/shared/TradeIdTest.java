package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.xsd.Id;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TradeIdTest {

    @Test
    void shouldKeepEveryElement() {
        NonEmptyScheme value = SampleValues.nonEmptyScheme();
        NonEmptyURI tradeIdScheme = SampleValues.uri();
        Id id = SampleValues.id();

        TradeId tradeId = new TradeId(value, tradeIdScheme, id);

        assertThat(tradeId.getTradeId()).isSameAs(value);
        assertThat(tradeId.getTradeIdScheme()).isSameAs(tradeIdScheme);
        assertThat(tradeId.getId()).isSameAs(id);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        TradeId tradeId = new TradeId(SampleValues.nonEmptyScheme(), SampleValues.uri(), null);

        assertThat(tradeId.getId()).isNull();
    }

    @Test
    void shouldRejectANullTradeId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new TradeId(null, SampleValues.uri(), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("tradeId value must not be null");
    }

    @Test
    void shouldRejectANullTradeIdScheme() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new TradeId(SampleValues.nonEmptyScheme(), null, SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("tradeIdScheme is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        TradeId tradeId = new TradeId(SampleValues.nonEmptyScheme(), SampleValues.uri(), SampleValues.id());
        NonEmptyScheme newValue = SampleValues.nonEmptyScheme();
        NonEmptyURI newTradeIdScheme = SampleValues.uri();
        Id newId = SampleValues.id();

        tradeId.setTradeId(newValue);
        assertThat(tradeId.getTradeId()).isSameAs(newValue);
        tradeId.setTradeIdScheme(newTradeIdScheme);
        assertThat(tradeId.getTradeIdScheme()).isSameAs(newTradeIdScheme);
        tradeId.setId(newId);
        assertThat(tradeId.getId()).isSameAs(newId);
    }

    @Test
    void shouldRejectANullTradeIdInTheSetterAndKeepThePreviousOne() {
        TradeId tradeId = new TradeId(SampleValues.nonEmptyScheme(), SampleValues.uri(), SampleValues.id());
        NonEmptyScheme before = tradeId.getTradeId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> tradeId.setTradeId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("tradeId value must not be null");
        assertThat(tradeId.getTradeId()).isSameAs(before);
    }

    @Test
    void shouldRejectANullTradeIdSchemeInTheSetterAndKeepThePreviousOne() {
        TradeId tradeId = new TradeId(SampleValues.nonEmptyScheme(), SampleValues.uri(), SampleValues.id());
        NonEmptyURI before = tradeId.getTradeIdScheme();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> tradeId.setTradeIdScheme(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("tradeIdScheme is required");
        assertThat(tradeId.getTradeIdScheme()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheId() {
        TradeId tradeId = new TradeId(SampleValues.nonEmptyScheme(), SampleValues.uri(), SampleValues.id());

        tradeId.setId(null);

        assertThat(tradeId.getId()).isNull();
    }
}
