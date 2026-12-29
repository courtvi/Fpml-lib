package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.shared.IdentifiedDate;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TradeHeaderTest {

    @Test
    void shouldKeepEveryElement() {
        List<PartyTradeIdentifier> partyTradeIdentifiers = List.of(SampleValues.partyTradeIdentifier());
        List<PartyTradeInformation> partyTradeInformation = List.of(SampleValues.partyTradeInformation());
        IdentifiedDate tradeDate = SampleValues.identifiedDate();
        IdentifiedDate clearedDate = SampleValues.identifiedDate();

        TradeHeader tradeHeader = new TradeHeader(partyTradeIdentifiers, partyTradeInformation, tradeDate, clearedDate);

        assertThat(tradeHeader.getPartyTradeIdentifiers()).containsExactlyElementsOf(partyTradeIdentifiers);
        assertThat(tradeHeader.getPartyTradeInformation()).containsExactlyElementsOf(partyTradeInformation);
        assertThat(tradeHeader.getTradeDate()).isSameAs(tradeDate);
        assertThat(tradeHeader.getClearedDate()).isSameAs(clearedDate);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        TradeHeader tradeHeader = new TradeHeader(List.of(SampleValues.partyTradeIdentifier()), null, SampleValues.identifiedDate(), null);

        assertThat(tradeHeader.getPartyTradeInformation()).isEmpty();
        assertThat(tradeHeader.getClearedDate()).isNull();
    }

    @Test
    void shouldRejectANullPartyTradeIdentifiers() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new TradeHeader(null, List.of(SampleValues.partyTradeInformation()), SampleValues.identifiedDate(), SampleValues.identifiedDate()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one partyTradeIdentifier is required");
    }

    @Test
    void shouldRejectANullTradeDate() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new TradeHeader(List.of(SampleValues.partyTradeIdentifier()), List.of(SampleValues.partyTradeInformation()), null, SampleValues.identifiedDate()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("tradeDate is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        TradeHeader tradeHeader = new TradeHeader(List.of(SampleValues.partyTradeIdentifier()), List.of(SampleValues.partyTradeInformation()), SampleValues.identifiedDate(), SampleValues.identifiedDate());
        List<PartyTradeIdentifier> newPartyTradeIdentifiers = List.of(SampleValues.partyTradeIdentifier());
        List<PartyTradeInformation> newPartyTradeInformation = List.of(SampleValues.partyTradeInformation());
        IdentifiedDate newTradeDate = SampleValues.identifiedDate();
        IdentifiedDate newClearedDate = SampleValues.identifiedDate();

        tradeHeader.setPartyTradeIdentifiers(newPartyTradeIdentifiers);
        assertThat(tradeHeader.getPartyTradeIdentifiers()).containsExactlyElementsOf(newPartyTradeIdentifiers);
        tradeHeader.setPartyTradeInformation(newPartyTradeInformation);
        assertThat(tradeHeader.getPartyTradeInformation()).containsExactlyElementsOf(newPartyTradeInformation);
        tradeHeader.setTradeDate(newTradeDate);
        assertThat(tradeHeader.getTradeDate()).isSameAs(newTradeDate);
        tradeHeader.setClearedDate(newClearedDate);
        assertThat(tradeHeader.getClearedDate()).isSameAs(newClearedDate);
    }

    @Test
    void shouldRejectANullTradeDateInTheSetterAndKeepThePreviousOne() {
        TradeHeader tradeHeader = new TradeHeader(List.of(SampleValues.partyTradeIdentifier()), List.of(SampleValues.partyTradeInformation()), SampleValues.identifiedDate(), SampleValues.identifiedDate());
        IdentifiedDate before = tradeHeader.getTradeDate();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> tradeHeader.setTradeDate(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("tradeDate is required");
        assertThat(tradeHeader.getTradeDate()).isSameAs(before);
    }

    @Test
    void shouldRemoveThePartyTradeIdentifiers() {
        TradeHeader tradeHeader = new TradeHeader(List.of(SampleValues.partyTradeIdentifier()), List.of(SampleValues.partyTradeInformation()), SampleValues.identifiedDate(), SampleValues.identifiedDate());

        tradeHeader.setPartyTradeIdentifiers(null);

        assertThat(tradeHeader.getPartyTradeIdentifiers()).isEmpty();
    }

    @Test
    void shouldRemoveThePartyTradeInformation() {
        TradeHeader tradeHeader = new TradeHeader(List.of(SampleValues.partyTradeIdentifier()), List.of(SampleValues.partyTradeInformation()), SampleValues.identifiedDate(), SampleValues.identifiedDate());

        tradeHeader.setPartyTradeInformation(null);

        assertThat(tradeHeader.getPartyTradeInformation()).isEmpty();
    }

    @Test
    void shouldRemoveTheClearedDate() {
        TradeHeader tradeHeader = new TradeHeader(List.of(SampleValues.partyTradeIdentifier()), List.of(SampleValues.partyTradeInformation()), SampleValues.identifiedDate(), SampleValues.identifiedDate());

        tradeHeader.setClearedDate(null);

        assertThat(tradeHeader.getClearedDate()).isNull();
    }

    @Test
    void shouldCopyThePartyTradeIdentifiers() {
        List<PartyTradeIdentifier> source = new ArrayList<>(List.of(SampleValues.partyTradeIdentifier()));
        TradeHeader tradeHeader = new TradeHeader(source, List.of(SampleValues.partyTradeInformation()), SampleValues.identifiedDate(), SampleValues.identifiedDate());
        source.add(SampleValues.partyTradeIdentifier());

        assertThat(tradeHeader.getPartyTradeIdentifiers()).hasSize(1);
        assertThatThrownBy(() -> tradeHeader.getPartyTradeIdentifiers().add(SampleValues.partyTradeIdentifier()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldCopyThePartyTradeInformation() {
        List<PartyTradeInformation> source = new ArrayList<>(List.of(SampleValues.partyTradeInformation()));
        TradeHeader tradeHeader = new TradeHeader(List.of(SampleValues.partyTradeIdentifier()), source, SampleValues.identifiedDate(), SampleValues.identifiedDate());
        source.add(SampleValues.partyTradeInformation());

        assertThat(tradeHeader.getPartyTradeInformation()).hasSize(1);
        assertThatThrownBy(() -> tradeHeader.getPartyTradeInformation().add(SampleValues.partyTradeInformation()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
