package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.fx.FxSingleLeg;
import org.fpml.shared.PartyReference;
import org.fpml.shared.Payment;
import org.fpml.xsd.Id;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TradeTest {

    @Test
    void shouldKeepEveryElement() {
        TradeHeader tradeHeader = SampleValues.tradeHeader();
        FxSingleLeg fxSingleLeg = SampleValues.fxSingleLeg();
        List<Payment> otherPartyPayments = List.of(SampleValues.payment());
        List<PartyReference> brokerPartyReferences = List.of(SampleValues.partyReference());
        List<PartyReference> determiningParties = List.of(SampleValues.partyReference());
        PartyReference barrierDeterminationAgent = SampleValues.partyReference();
        List<PartyReference> hedgingParties = List.of(SampleValues.partyReference());
        Id id = SampleValues.id();

        Trade trade = new Trade(tradeHeader, fxSingleLeg, otherPartyPayments, brokerPartyReferences, determiningParties, barrierDeterminationAgent, hedgingParties, id);

        assertThat(trade.getTradeHeader()).isSameAs(tradeHeader);
        assertThat(trade.getFxSingleLeg()).isSameAs(fxSingleLeg);
        assertThat(trade.getOtherPartyPayments()).containsExactlyElementsOf(otherPartyPayments);
        assertThat(trade.getBrokerPartyReferences()).containsExactlyElementsOf(brokerPartyReferences);
        assertThat(trade.getDeterminingParties()).containsExactlyElementsOf(determiningParties);
        assertThat(trade.getBarrierDeterminationAgent()).isSameAs(barrierDeterminationAgent);
        assertThat(trade.getHedgingParties()).containsExactlyElementsOf(hedgingParties);
        assertThat(trade.getId()).isSameAs(id);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        Trade trade = new Trade(SampleValues.tradeHeader(), SampleValues.fxSingleLeg(), null, null, null, null, null, null);

        assertThat(trade.getOtherPartyPayments()).isEmpty();
        assertThat(trade.getBrokerPartyReferences()).isEmpty();
        assertThat(trade.getDeterminingParties()).isEmpty();
        assertThat(trade.getBarrierDeterminationAgent()).isNull();
        assertThat(trade.getHedgingParties()).isEmpty();
        assertThat(trade.getId()).isNull();
    }

    @Test
    void shouldRejectANullTradeHeader() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Trade(null, SampleValues.fxSingleLeg(), List.of(SampleValues.payment()), List.of(SampleValues.partyReference()), List.of(SampleValues.partyReference()), SampleValues.partyReference(), List.of(SampleValues.partyReference()), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("tradeHeader is required");
    }

    @Test
    void shouldRejectANullFxSingleLeg() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Trade(SampleValues.tradeHeader(), null, List.of(SampleValues.payment()), List.of(SampleValues.partyReference()), List.of(SampleValues.partyReference()), SampleValues.partyReference(), List.of(SampleValues.partyReference()), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("product (fxSingleLeg) is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        Trade trade = new Trade(SampleValues.tradeHeader(), SampleValues.fxSingleLeg(), List.of(SampleValues.payment()), List.of(SampleValues.partyReference()), List.of(SampleValues.partyReference()), SampleValues.partyReference(), List.of(SampleValues.partyReference()), SampleValues.id());
        TradeHeader newTradeHeader = SampleValues.tradeHeader();
        FxSingleLeg newFxSingleLeg = SampleValues.fxSingleLeg();
        List<Payment> newOtherPartyPayments = List.of(SampleValues.payment());
        List<PartyReference> newBrokerPartyReferences = List.of(SampleValues.partyReference());
        List<PartyReference> newDeterminingParties = List.of(SampleValues.partyReference());
        PartyReference newBarrierDeterminationAgent = SampleValues.partyReference();
        List<PartyReference> newHedgingParties = List.of(SampleValues.partyReference());
        Id newId = SampleValues.id();

        trade.setTradeHeader(newTradeHeader);
        assertThat(trade.getTradeHeader()).isSameAs(newTradeHeader);
        trade.setFxSingleLeg(newFxSingleLeg);
        assertThat(trade.getFxSingleLeg()).isSameAs(newFxSingleLeg);
        trade.setOtherPartyPayments(newOtherPartyPayments);
        assertThat(trade.getOtherPartyPayments()).containsExactlyElementsOf(newOtherPartyPayments);
        trade.setBrokerPartyReferences(newBrokerPartyReferences);
        assertThat(trade.getBrokerPartyReferences()).containsExactlyElementsOf(newBrokerPartyReferences);
        trade.setDeterminingParties(newDeterminingParties);
        assertThat(trade.getDeterminingParties()).containsExactlyElementsOf(newDeterminingParties);
        trade.setBarrierDeterminationAgent(newBarrierDeterminationAgent);
        assertThat(trade.getBarrierDeterminationAgent()).isSameAs(newBarrierDeterminationAgent);
        trade.setHedgingParties(newHedgingParties);
        assertThat(trade.getHedgingParties()).containsExactlyElementsOf(newHedgingParties);
        trade.setId(newId);
        assertThat(trade.getId()).isSameAs(newId);
    }

    @Test
    void shouldRejectANullTradeHeaderInTheSetterAndKeepThePreviousOne() {
        Trade trade = new Trade(SampleValues.tradeHeader(), SampleValues.fxSingleLeg(), List.of(SampleValues.payment()), List.of(SampleValues.partyReference()), List.of(SampleValues.partyReference()), SampleValues.partyReference(), List.of(SampleValues.partyReference()), SampleValues.id());
        TradeHeader before = trade.getTradeHeader();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> trade.setTradeHeader(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("tradeHeader is required");
        assertThat(trade.getTradeHeader()).isSameAs(before);
    }

    @Test
    void shouldRejectANullFxSingleLegInTheSetterAndKeepThePreviousOne() {
        Trade trade = new Trade(SampleValues.tradeHeader(), SampleValues.fxSingleLeg(), List.of(SampleValues.payment()), List.of(SampleValues.partyReference()), List.of(SampleValues.partyReference()), SampleValues.partyReference(), List.of(SampleValues.partyReference()), SampleValues.id());
        FxSingleLeg before = trade.getFxSingleLeg();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> trade.setFxSingleLeg(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("product (fxSingleLeg) is required");
        assertThat(trade.getFxSingleLeg()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheOtherPartyPayments() {
        Trade trade = new Trade(SampleValues.tradeHeader(), SampleValues.fxSingleLeg(), List.of(SampleValues.payment()), List.of(SampleValues.partyReference()), List.of(SampleValues.partyReference()), SampleValues.partyReference(), List.of(SampleValues.partyReference()), SampleValues.id());

        trade.setOtherPartyPayments(null);

        assertThat(trade.getOtherPartyPayments()).isEmpty();
    }

    @Test
    void shouldRemoveTheBrokerPartyReferences() {
        Trade trade = new Trade(SampleValues.tradeHeader(), SampleValues.fxSingleLeg(), List.of(SampleValues.payment()), List.of(SampleValues.partyReference()), List.of(SampleValues.partyReference()), SampleValues.partyReference(), List.of(SampleValues.partyReference()), SampleValues.id());

        trade.setBrokerPartyReferences(null);

        assertThat(trade.getBrokerPartyReferences()).isEmpty();
    }

    @Test
    void shouldRemoveTheDeterminingParties() {
        Trade trade = new Trade(SampleValues.tradeHeader(), SampleValues.fxSingleLeg(), List.of(SampleValues.payment()), List.of(SampleValues.partyReference()), List.of(SampleValues.partyReference()), SampleValues.partyReference(), List.of(SampleValues.partyReference()), SampleValues.id());

        trade.setDeterminingParties(null);

        assertThat(trade.getDeterminingParties()).isEmpty();
    }

    @Test
    void shouldRemoveTheBarrierDeterminationAgent() {
        Trade trade = new Trade(SampleValues.tradeHeader(), SampleValues.fxSingleLeg(), List.of(SampleValues.payment()), List.of(SampleValues.partyReference()), List.of(SampleValues.partyReference()), SampleValues.partyReference(), List.of(SampleValues.partyReference()), SampleValues.id());

        trade.setBarrierDeterminationAgent(null);

        assertThat(trade.getBarrierDeterminationAgent()).isNull();
    }

    @Test
    void shouldRemoveTheHedgingParties() {
        Trade trade = new Trade(SampleValues.tradeHeader(), SampleValues.fxSingleLeg(), List.of(SampleValues.payment()), List.of(SampleValues.partyReference()), List.of(SampleValues.partyReference()), SampleValues.partyReference(), List.of(SampleValues.partyReference()), SampleValues.id());

        trade.setHedgingParties(null);

        assertThat(trade.getHedgingParties()).isEmpty();
    }

    @Test
    void shouldRemoveTheId() {
        Trade trade = new Trade(SampleValues.tradeHeader(), SampleValues.fxSingleLeg(), List.of(SampleValues.payment()), List.of(SampleValues.partyReference()), List.of(SampleValues.partyReference()), SampleValues.partyReference(), List.of(SampleValues.partyReference()), SampleValues.id());

        trade.setId(null);

        assertThat(trade.getId()).isNull();
    }

    @Test
    void shouldCopyTheOtherPartyPayments() {
        List<Payment> source = new ArrayList<>(List.of(SampleValues.payment()));
        Trade trade = new Trade(SampleValues.tradeHeader(), SampleValues.fxSingleLeg(), source, List.of(SampleValues.partyReference()), List.of(SampleValues.partyReference()), SampleValues.partyReference(), List.of(SampleValues.partyReference()), SampleValues.id());
        source.add(SampleValues.payment());

        assertThat(trade.getOtherPartyPayments()).hasSize(1);
        assertThatThrownBy(() -> trade.getOtherPartyPayments().add(SampleValues.payment()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldCopyTheBrokerPartyReferences() {
        List<PartyReference> source = new ArrayList<>(List.of(SampleValues.partyReference()));
        Trade trade = new Trade(SampleValues.tradeHeader(), SampleValues.fxSingleLeg(), List.of(SampleValues.payment()), source, List.of(SampleValues.partyReference()), SampleValues.partyReference(), List.of(SampleValues.partyReference()), SampleValues.id());
        source.add(SampleValues.partyReference());

        assertThat(trade.getBrokerPartyReferences()).hasSize(1);
        assertThatThrownBy(() -> trade.getBrokerPartyReferences().add(SampleValues.partyReference()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldCopyTheDeterminingParties() {
        List<PartyReference> source = new ArrayList<>(List.of(SampleValues.partyReference()));
        Trade trade = new Trade(SampleValues.tradeHeader(), SampleValues.fxSingleLeg(), List.of(SampleValues.payment()), List.of(SampleValues.partyReference()), source, SampleValues.partyReference(), List.of(SampleValues.partyReference()), SampleValues.id());
        source.add(SampleValues.partyReference());

        assertThat(trade.getDeterminingParties()).hasSize(1);
        assertThatThrownBy(() -> trade.getDeterminingParties().add(SampleValues.partyReference()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldCopyTheHedgingParties() {
        List<PartyReference> source = new ArrayList<>(List.of(SampleValues.partyReference()));
        Trade trade = new Trade(SampleValues.tradeHeader(), SampleValues.fxSingleLeg(), List.of(SampleValues.payment()), List.of(SampleValues.partyReference()), List.of(SampleValues.partyReference()), SampleValues.partyReference(), source, SampleValues.id());
        source.add(SampleValues.partyReference());

        assertThat(trade.getHedgingParties()).hasSize(1);
        assertThatThrownBy(() -> trade.getHedgingParties().add(SampleValues.partyReference()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
