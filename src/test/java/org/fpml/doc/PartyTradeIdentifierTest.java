package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.shared.AccountReference;
import org.fpml.shared.PartyReference;
import org.fpml.shared.TradeId;
import org.fpml.xsd.Id;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PartyTradeIdentifierTest {

    @Test
    void shouldKeepEveryElement() {
        PartyReference partyReference = SampleValues.partyReference();
        AccountReference accountReference = SampleValues.accountReference();
        List<TradeId> tradeIds = List.of(SampleValues.tradeId());
        List<LinkId> linkIds = List.of(SampleValues.linkId());
        Id id = SampleValues.id();

        PartyTradeIdentifier partyTradeIdentifier = new PartyTradeIdentifier(null, partyReference, accountReference, tradeIds, linkIds, id);

        assertThat(partyTradeIdentifier.getPartyReference()).isSameAs(partyReference);
        assertThat(partyTradeIdentifier.getAccountReference()).isSameAs(accountReference);
        assertThat(partyTradeIdentifier.getTradeIds()).containsExactlyElementsOf(tradeIds);
        assertThat(partyTradeIdentifier.getLinkIds()).containsExactlyElementsOf(linkIds);
        assertThat(partyTradeIdentifier.getId()).isSameAs(id);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        PartyTradeIdentifier partyTradeIdentifier = new PartyTradeIdentifier(null, SampleValues.partyReference(), null, List.of(SampleValues.tradeId()), null, null);

        assertThat(partyTradeIdentifier.getIssuer()).isNull();
        assertThat(partyTradeIdentifier.getAccountReference()).isNull();
        assertThat(partyTradeIdentifier.getLinkIds()).isEmpty();
        assertThat(partyTradeIdentifier.getId()).isNull();
    }

    @Test
    void shouldRejectANullPartyReference() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PartyTradeIdentifier(null, null, SampleValues.accountReference(), List.of(SampleValues.tradeId()), List.of(SampleValues.linkId()), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("issuer or partyReference is required");
    }

    @Test
    void shouldRejectANullTradeIds() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PartyTradeIdentifier(null, SampleValues.partyReference(), SampleValues.accountReference(), null, List.of(SampleValues.linkId()), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one tradeId is required");
    }

    @Test
    void shouldRejectIssuerWithTheOtherChoice() {
        assertThatThrownBy(() -> new PartyTradeIdentifier(SampleValues.issuerId(), SampleValues.partyReference(), SampleValues.accountReference(), List.of(SampleValues.tradeId()), List.of(SampleValues.linkId()), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("issuer and partyReference/accountReference are mutually exclusive");
    }

    @Test
    void shouldReplaceEveryElement() {
        PartyTradeIdentifier partyTradeIdentifier = new PartyTradeIdentifier(null, SampleValues.partyReference(), SampleValues.accountReference(), List.of(SampleValues.tradeId()), List.of(SampleValues.linkId()), SampleValues.id());
        PartyReference newPartyReference = SampleValues.partyReference();
        AccountReference newAccountReference = SampleValues.accountReference();
        List<TradeId> newTradeIds = List.of(SampleValues.tradeId());
        List<LinkId> newLinkIds = List.of(SampleValues.linkId());
        Id newId = SampleValues.id();

        partyTradeIdentifier.setPartyReference(newPartyReference);
        assertThat(partyTradeIdentifier.getPartyReference()).isSameAs(newPartyReference);
        partyTradeIdentifier.setAccountReference(newAccountReference);
        assertThat(partyTradeIdentifier.getAccountReference()).isSameAs(newAccountReference);
        partyTradeIdentifier.setTradeIds(newTradeIds);
        assertThat(partyTradeIdentifier.getTradeIds()).containsExactlyElementsOf(newTradeIds);
        partyTradeIdentifier.setLinkIds(newLinkIds);
        assertThat(partyTradeIdentifier.getLinkIds()).containsExactlyElementsOf(newLinkIds);
        partyTradeIdentifier.setId(newId);
        assertThat(partyTradeIdentifier.getId()).isSameAs(newId);
    }

    @Test
    void shouldRejectANullPartyReferenceInTheSetterAndKeepThePreviousOne() {
        PartyTradeIdentifier partyTradeIdentifier = new PartyTradeIdentifier(null, SampleValues.partyReference(), SampleValues.accountReference(), List.of(SampleValues.tradeId()), List.of(SampleValues.linkId()), SampleValues.id());
        PartyReference before = partyTradeIdentifier.getPartyReference();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> partyTradeIdentifier.setPartyReference(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("issuer or partyReference is required");
        assertThat(partyTradeIdentifier.getPartyReference()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheAccountReference() {
        PartyTradeIdentifier partyTradeIdentifier = new PartyTradeIdentifier(null, SampleValues.partyReference(), SampleValues.accountReference(), List.of(SampleValues.tradeId()), List.of(SampleValues.linkId()), SampleValues.id());

        partyTradeIdentifier.setAccountReference(null);

        assertThat(partyTradeIdentifier.getAccountReference()).isNull();
    }

    @Test
    void shouldRemoveTheTradeIds() {
        PartyTradeIdentifier partyTradeIdentifier = new PartyTradeIdentifier(null, SampleValues.partyReference(), SampleValues.accountReference(), List.of(SampleValues.tradeId()), List.of(SampleValues.linkId()), SampleValues.id());

        partyTradeIdentifier.setTradeIds(null);

        assertThat(partyTradeIdentifier.getTradeIds()).isEmpty();
    }

    @Test
    void shouldRemoveTheLinkIds() {
        PartyTradeIdentifier partyTradeIdentifier = new PartyTradeIdentifier(null, SampleValues.partyReference(), SampleValues.accountReference(), List.of(SampleValues.tradeId()), List.of(SampleValues.linkId()), SampleValues.id());

        partyTradeIdentifier.setLinkIds(null);

        assertThat(partyTradeIdentifier.getLinkIds()).isEmpty();
    }

    @Test
    void shouldRemoveTheId() {
        PartyTradeIdentifier partyTradeIdentifier = new PartyTradeIdentifier(null, SampleValues.partyReference(), SampleValues.accountReference(), List.of(SampleValues.tradeId()), List.of(SampleValues.linkId()), SampleValues.id());

        partyTradeIdentifier.setId(null);

        assertThat(partyTradeIdentifier.getId()).isNull();
    }

    @Test
    void shouldCopyTheTradeIds() {
        List<TradeId> source = new ArrayList<>(List.of(SampleValues.tradeId()));
        PartyTradeIdentifier partyTradeIdentifier = new PartyTradeIdentifier(null, SampleValues.partyReference(), SampleValues.accountReference(), source, List.of(SampleValues.linkId()), SampleValues.id());
        source.add(SampleValues.tradeId());

        assertThat(partyTradeIdentifier.getTradeIds()).hasSize(1);
        assertThatThrownBy(() -> partyTradeIdentifier.getTradeIds().add(SampleValues.tradeId()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldCopyTheLinkIds() {
        List<LinkId> source = new ArrayList<>(List.of(SampleValues.linkId()));
        PartyTradeIdentifier partyTradeIdentifier = new PartyTradeIdentifier(null, SampleValues.partyReference(), SampleValues.accountReference(), List.of(SampleValues.tradeId()), source, SampleValues.id());
        source.add(SampleValues.linkId());

        assertThat(partyTradeIdentifier.getLinkIds()).hasSize(1);
        assertThatThrownBy(() -> partyTradeIdentifier.getLinkIds().add(SampleValues.linkId()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
