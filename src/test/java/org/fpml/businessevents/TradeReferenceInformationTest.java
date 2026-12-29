package org.fpml.businessevents;

import org.fpml.doc.PartyTradeIdentifier;
import org.fpml.doc.PartyTradeInformation;
import org.fpml.doc.SampleTrades;
import org.fpml.shared.OriginatingEvent;
import org.fpml.shared.PartyReference;
import org.fpml.shared.Scheme;
import org.fpml.xsd.Href;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TradeReferenceInformationTest {

    private static final String EXCLUSIVE = "originatingEvent and terminatingEvent are mutually exclusive";
    private static final String IDENTIFIER_REQUIRED = "at least one partyTradeIdentifier is required";

    private static List<PartyTradeIdentifier> identifiers() {
        return List.of(SampleTrades.partyTradeIdentifier());
    }

    private static PartyTradeInformation information() {
        return new PartyTradeInformation(new PartyReference(new Href("party1")),
                null, null, null, null, null, null, null, null);
    }

    private static TradeReferenceInformation minimal() {
        return new TradeReferenceInformation(null, null, identifiers(), null, null, null);
    }

    // --- partyTradeIdentifier+ ---

    @Test
    void shouldKeepThePartyTradeIdentifiers() {
        List<PartyTradeIdentifier> ids = identifiers();

        TradeReferenceInformation info = new TradeReferenceInformation(null, null, ids, null, null, null);

        assertThat(info.getPartyTradeIdentifiers()).containsExactlyElementsOf(ids);
    }

    @Test
    void shouldRequireAtLeastOnePartyTradeIdentifier() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new TradeReferenceInformation(null, null, null, null, null, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(IDENTIFIER_REQUIRED);
        assertThatThrownBy(() -> new TradeReferenceInformation(null, null, List.of(), null, null, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(IDENTIFIER_REQUIRED);
    }

    @Test
    void shouldRejectAnEmptyListInTheSetterAndKeepThePreviousOne() {
        TradeReferenceInformation info = minimal();
        List<PartyTradeIdentifier> before = info.getPartyTradeIdentifiers();

        assertThatThrownBy(() -> info.setPartyTradeIdentifiers(List.of()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(IDENTIFIER_REQUIRED);
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> info.setPartyTradeIdentifiers(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(IDENTIFIER_REQUIRED);
        assertThat(info.getPartyTradeIdentifiers()).isSameAs(before);
    }

    @Test
    void shouldCopyTheListOfIdentifiers() {
        List<PartyTradeIdentifier> ids = new ArrayList<>(identifiers());
        TradeReferenceInformation info = new TradeReferenceInformation(null, null, ids, null, null, null);

        ids.add(SampleTrades.partyTradeIdentifier());

        assertThat(info.getPartyTradeIdentifiers()).hasSize(1);
        assertThatThrownBy(() -> info.getPartyTradeIdentifiers().add(SampleTrades.partyTradeIdentifier()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldHaveNoPartyTradeInformationByDefault() {
        assertThat(minimal().getPartyTradeInformations()).isEmpty();
    }

    @Test
    void shouldKeepAndReplaceThePartyTradeInformations() {
        PartyTradeInformation first = information();
        TradeReferenceInformation info = new TradeReferenceInformation(null, null, identifiers(), List.of(first), null, null);
        assertThat(info.getPartyTradeInformations()).containsExactly(first);

        info.setPartyTradeInformations(null);

        assertThat(info.getPartyTradeInformations()).isEmpty();
    }

    @Test
    void shouldAcceptNoEvent() {
        TradeReferenceInformation info = minimal();

        assertThat(info.getOriginatingEvent()).isNull();
        assertThat(info.getTerminatingEvent()).isNull();
    }

    @Test
    void shouldAcceptATerminatingEvent() {
        TerminatingEvent netting = new TerminatingEvent(new Scheme("Netting"));

        TradeReferenceInformation info = new TradeReferenceInformation(null, netting, identifiers(), null, null, null);

        assertThat(info.getTerminatingEvent()).isSameAs(netting);
    }

    @Test
    void shouldRejectBothEventsInTheConstructor() {
        OriginatingEvent origin = new OriginatingEvent(new Scheme("Trade"), null);
        TerminatingEvent netting = new TerminatingEvent(new Scheme("Netting"));
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new TradeReferenceInformation(origin, netting, identifiers(), null, null, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(EXCLUSIVE);
    }

    @Test
    void shouldRejectAnOriginatingEventWhenATerminatingEventIsSet() {
        TradeReferenceInformation info = minimal();
        TerminatingEvent netting = new TerminatingEvent(new Scheme("Netting"));
        info.setTerminatingEvent(netting);

        assertThatThrownBy(() -> info.setOriginatingEvent(new OriginatingEvent(new Scheme("Trade"), null)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(EXCLUSIVE);
        assertThat(info.getOriginatingEvent()).isNull();
        assertThat(info.getTerminatingEvent()).isSameAs(netting);
    }

    @Test
    void shouldRejectATerminatingEventWhenAnOriginatingEventIsSet() {
        TradeReferenceInformation info = minimal();
        info.setOriginatingEvent(new OriginatingEvent(new Scheme("Trade"), null));

        assertThatThrownBy(() -> info.setTerminatingEvent(new TerminatingEvent(new Scheme("Netting"))))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(EXCLUSIVE);
        assertThat(info.getTerminatingEvent()).isNull();
    }

    @Test
    void shouldSwitchEventsAfterClearingTheFirstOne() {
        TradeReferenceInformation info = minimal();
        info.setOriginatingEvent(new OriginatingEvent(new Scheme("Trade"), null));
        TerminatingEvent netting = new TerminatingEvent(new Scheme("Netting"));

        info.setOriginatingEvent(null);
        info.setTerminatingEvent(netting);

        assertThat(info.getOriginatingEvent()).isNull();
        assertThat(info.getTerminatingEvent()).isSameAs(netting);
    }

    @Test
    void shouldHaveNoProductByDefault() {
        TradeReferenceInformation info = minimal();

        assertThat(info.getProductType()).isNull();
        assertThat(info.getProductId()).isNull();
    }
}