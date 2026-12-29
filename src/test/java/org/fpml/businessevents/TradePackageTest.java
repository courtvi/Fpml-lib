package org.fpml.businessevents;

import org.fpml.doc.SampleTrades;
import org.fpml.doc.Trade;
import org.fpml.doc.TradeIdentifier;
import org.fpml.shared.NonEmptyScheme;
import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.PartyReference;
import org.fpml.shared.TradeId;
import org.fpml.xsd.Href;

import org.junit.jupiter.api.Test;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TradePackageTest {

    private static final String CHOICE_MESSAGE =
            "exactly one of trades, tradeReferenceInformations or tradeIdentifiers is required";

    private static TradeIdentifier tradeIdentifier() {
        TradeId tradeId = new TradeId(new NonEmptyScheme("TRADE-1"), new NonEmptyURI(URI.create("http://www.example.com/trade-id")), null);
        return new TradeIdentifier(new PartyReference(new Href("party1")), null, List.of(tradeId), null, null);
    }

    @Test
    void shouldKeepTradesAndOptionalElements() {
        PackageHeader header = new PackageHeader(null, null, null, null, null, null);        Trade trade1 = SampleTrades.trade();
        Trade trade2 = SampleTrades.trade();

        TradePackage tradePackage = new TradePackage(header, List.of(trade1, trade2), null, null, null);

        assertThat(tradePackage.getPackageHeader()).isSameAs(header);
        assertThat(tradePackage.getTrades()).containsExactly(trade1, trade2);
        assertThat(tradePackage.getTradeReferenceInformations()).isEmpty();
        assertThat(tradePackage.getTradeIdentifiers()).isEmpty();
        assertThat(tradePackage.getApprovals()).isNull();
    }

    @Test
    void shouldKeepTradeIdentifiers() {
        TradeIdentifier identifier = tradeIdentifier();

        TradePackage tradePackage = new TradePackage(null, null, null, List.of(identifier), null);

        assertThat(tradePackage.getTradeIdentifiers()).containsExactly(identifier);
        assertThat(tradePackage.getTrades()).isEmpty();
    }

    @Test
    void shouldRejectAPackageWithoutAnyBranch() {
        assertThatThrownBy(() -> new TradePackage(null, null, null, null, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(CHOICE_MESSAGE);
    }

    @Test
    void shouldRejectAPackageWithEmptyBranches() {
        assertThatThrownBy(() -> new TradePackage(null, List.of(), List.of(), List.of(), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(CHOICE_MESSAGE);
    }

    @Test
    void shouldRejectAPackageWithTwoBranches() {
        List<Trade> trades = List.of(SampleTrades.trade());
        List<TradeIdentifier> identifiers = List.of(tradeIdentifier());

        assertThatThrownBy(() -> new TradePackage(null, trades, null, identifiers, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(CHOICE_MESSAGE);
    }

    @Test
    void shouldReplaceTheTradesOfTheChosenBranch() {
        TradePackage tradePackage = new TradePackage(null, List.of(SampleTrades.trade()), null, null, null);
        Trade other = SampleTrades.trade();

        tradePackage.setTrades(List.of(other));

        assertThat(tradePackage.getTrades()).containsExactly(other);
    }

    @Test
    void shouldRejectEmptyingTheChosenBranchAndKeepThePreviousValue() {
        Trade trade = SampleTrades.trade();
        TradePackage tradePackage = new TradePackage(null, List.of(trade), null, null, null);

        assertThatThrownBy(() -> tradePackage.setTrades(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(CHOICE_MESSAGE);
        assertThat(tradePackage.getTrades()).containsExactly(trade);
    }

    @Test
    void shouldRejectFillingASecondBranchAndKeepThePreviousValue() {
        Trade trade = SampleTrades.trade();
        TradePackage tradePackage = new TradePackage(null, List.of(trade), null, null, null);
        List<TradeIdentifier> identifiers = List.of(tradeIdentifier());

        assertThatThrownBy(() -> tradePackage.setTradeIdentifiers(identifiers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(CHOICE_MESSAGE);
        assertThat(tradePackage.getTradeIdentifiers()).isEmpty();
        assertThat(tradePackage.getTrades()).containsExactly(trade);
    }

    @Test
    void shouldAcceptEmptyingABranchThatIsNotChosen() {
        TradePackage tradePackage = new TradePackage(null, List.of(SampleTrades.trade()), null, null, null);

        tradePackage.setTradeIdentifiers(null);
        tradePackage.setTradeReferenceInformations(List.of());

        assertThat(tradePackage.getTradeIdentifiers()).isEmpty();
        assertThat(tradePackage.getTradeReferenceInformations()).isEmpty();
    }

    @Test
    void shouldCopyTheList() {
        List<Trade> trades = new ArrayList<>(List.of(SampleTrades.trade()));

        TradePackage tradePackage = new TradePackage(null, trades, null, null, null);
        trades.add(SampleTrades.trade());

        assertThat(tradePackage.getTrades()).hasSize(1);
        assertThatThrownBy(() -> tradePackage.getTrades().add(SampleTrades.trade()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldReplaceAndRemoveTheOptionalElements() {
        TradePackage tradePackage = new TradePackage(null, List.of(SampleTrades.trade()), null, null, null);
        PackageHeader header = new PackageHeader(null, null, null, null, null, null);

        tradePackage.setPackageHeader(header);
        assertThat(tradePackage.getPackageHeader()).isSameAs(header);

        tradePackage.setPackageHeader(null);
        tradePackage.setApprovals(null);
        assertThat(tradePackage.getPackageHeader()).isNull();
        assertThat(tradePackage.getApprovals()).isNull();
    }
}