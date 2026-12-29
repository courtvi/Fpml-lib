package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class IssuerTradeIdTest {

    @Test
    void shouldKeepEveryElement() {
        IssuerId issuer = SampleValues.issuerId();
        TradeId tradeId = SampleValues.tradeId();

        IssuerTradeId issuerTradeId = new IssuerTradeId(issuer, tradeId);

        assertThat(issuerTradeId.getIssuer()).isSameAs(issuer);
        assertThat(issuerTradeId.getTradeId()).isSameAs(tradeId);
    }

    @Test
    void shouldRejectANullIssuer() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new IssuerTradeId(null, SampleValues.tradeId()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("issuer is required");
    }

    @Test
    void shouldRejectANullTradeId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new IssuerTradeId(SampleValues.issuerId(), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("tradeId is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        IssuerTradeId issuerTradeId = new IssuerTradeId(SampleValues.issuerId(), SampleValues.tradeId());
        IssuerId newIssuer = SampleValues.issuerId();
        TradeId newTradeId = SampleValues.tradeId();

        issuerTradeId.setIssuer(newIssuer);
        assertThat(issuerTradeId.getIssuer()).isSameAs(newIssuer);
        issuerTradeId.setTradeId(newTradeId);
        assertThat(issuerTradeId.getTradeId()).isSameAs(newTradeId);
    }

    @Test
    void shouldRejectANullIssuerInTheSetterAndKeepThePreviousOne() {
        IssuerTradeId issuerTradeId = new IssuerTradeId(SampleValues.issuerId(), SampleValues.tradeId());
        IssuerId before = issuerTradeId.getIssuer();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> issuerTradeId.setIssuer(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("issuer is required");
        assertThat(issuerTradeId.getIssuer()).isSameAs(before);
    }

    @Test
    void shouldRejectANullTradeIdInTheSetterAndKeepThePreviousOne() {
        IssuerTradeId issuerTradeId = new IssuerTradeId(SampleValues.issuerId(), SampleValues.tradeId());
        TradeId before = issuerTradeId.getTradeId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> issuerTradeId.setTradeId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("tradeId is required");
        assertThat(issuerTradeId.getTradeId()).isSameAs(before);
    }
}
