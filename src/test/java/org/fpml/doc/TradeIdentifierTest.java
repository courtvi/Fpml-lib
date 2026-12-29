package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.shared.AccountReference;
import org.fpml.shared.IssuerId;
import org.fpml.shared.PartyReference;
import org.fpml.shared.TradeId;
import org.fpml.xsd.Id;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TradeIdentifierTest {

    @Test
    void shouldKeepEveryElementWithIssuer() {
        IssuerId issuer = SampleValues.issuerId();
        TradeId tradeId = SampleValues.tradeId();
        Id id = SampleValues.id();

        TradeIdentifier tradeIdentifier = new TradeIdentifier(issuer, tradeId, id);

        assertThat(tradeIdentifier.getIssuer()).isSameAs(issuer);
        assertThat(tradeIdentifier.getTradeId()).isSameAs(tradeId);
        assertThat(tradeIdentifier.getId()).isSameAs(id);
    }

    @Test
    void shouldAcceptTheMinimalContentWithIssuer() {
        TradeIdentifier tradeIdentifier = new TradeIdentifier(SampleValues.issuerId(), SampleValues.tradeId(), null);

        assertThat(tradeIdentifier.getId()).isNull();
    }

    @Test
    void shouldRejectANullIssuerWithIssuer() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new TradeIdentifier(null, SampleValues.tradeId(), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("issuer is required");
    }

    @Test
    void shouldRejectANullTradeIdWithIssuer() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new TradeIdentifier(SampleValues.issuerId(), null, SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("tradeId is required");
    }

    @Test
    void shouldReplaceEveryElementWithIssuer() {
        TradeIdentifier tradeIdentifier = new TradeIdentifier(SampleValues.issuerId(), SampleValues.tradeId(), SampleValues.id());
        IssuerId newIssuer = SampleValues.issuerId();
        TradeId newTradeId = SampleValues.tradeId();
        Id newId = SampleValues.id();

        tradeIdentifier.setIssuer(newIssuer);
        assertThat(tradeIdentifier.getIssuer()).isSameAs(newIssuer);
        tradeIdentifier.setTradeId(newTradeId);
        assertThat(tradeIdentifier.getTradeId()).isSameAs(newTradeId);
        tradeIdentifier.setId(newId);
        assertThat(tradeIdentifier.getId()).isSameAs(newId);
    }

    @Test
    void shouldRejectANullIssuerInTheSetterAndKeepThePreviousOneWithIssuer() {
        TradeIdentifier tradeIdentifier = new TradeIdentifier(SampleValues.issuerId(), SampleValues.tradeId(), SampleValues.id());
        IssuerId before = tradeIdentifier.getIssuer();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> tradeIdentifier.setIssuer(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("issuer is required");
        assertThat(tradeIdentifier.getIssuer()).isSameAs(before);
    }

    @Test
    void shouldRejectANullTradeIdInTheSetterAndKeepThePreviousOneWithIssuer() {
        TradeIdentifier tradeIdentifier = new TradeIdentifier(SampleValues.issuerId(), SampleValues.tradeId(), SampleValues.id());
        TradeId before = tradeIdentifier.getTradeId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> tradeIdentifier.setTradeId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("tradeId is required");
        assertThat(tradeIdentifier.getTradeId()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheIdWithIssuer() {
        TradeIdentifier tradeIdentifier = new TradeIdentifier(SampleValues.issuerId(), SampleValues.tradeId(), SampleValues.id());

        tradeIdentifier.setId(null);

        assertThat(tradeIdentifier.getId()).isNull();
    }

    @Test
    void shouldKeepEveryElementWithPartyReference() {
        PartyReference partyReference = SampleValues.partyReference();
        AccountReference accountReference = SampleValues.accountReference();
        List<TradeId> tradeIds = List.of(SampleValues.tradeId());
        List<VersionedTradeId> versionedTradeIds = List.of(SampleValues.versionedTradeId());
        Id id = SampleValues.id();

        TradeIdentifier tradeIdentifier = new TradeIdentifier(partyReference, accountReference, tradeIds, versionedTradeIds, id);

        assertThat(tradeIdentifier.getPartyReference()).isSameAs(partyReference);
        assertThat(tradeIdentifier.getAccountReference()).isSameAs(accountReference);
        assertThat(tradeIdentifier.getTradeIds()).containsExactlyElementsOf(tradeIds);
        assertThat(tradeIdentifier.getVersionedTradeIds()).containsExactlyElementsOf(versionedTradeIds);
        assertThat(tradeIdentifier.getId()).isSameAs(id);
    }

    @Test
    void shouldRejectANullPartyReferenceWithPartyReference() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new TradeIdentifier(null, SampleValues.accountReference(), List.of(SampleValues.tradeId()), List.of(SampleValues.versionedTradeId()), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("partyReference is required");
    }

    @Test
    void shouldReplaceEveryElementWithPartyReference() {
        TradeIdentifier tradeIdentifier = new TradeIdentifier(SampleValues.partyReference(), SampleValues.accountReference(), List.of(SampleValues.tradeId()), List.of(SampleValues.versionedTradeId()), SampleValues.id());
        PartyReference newPartyReference = SampleValues.partyReference();
        AccountReference newAccountReference = SampleValues.accountReference();
        List<TradeId> newTradeIds = List.of(SampleValues.tradeId());
        List<VersionedTradeId> newVersionedTradeIds = List.of(SampleValues.versionedTradeId());
        Id newId = SampleValues.id();

        tradeIdentifier.setPartyReference(newPartyReference);
        assertThat(tradeIdentifier.getPartyReference()).isSameAs(newPartyReference);
        tradeIdentifier.setAccountReference(newAccountReference);
        assertThat(tradeIdentifier.getAccountReference()).isSameAs(newAccountReference);
        tradeIdentifier.setTradeIds(newTradeIds);
        assertThat(tradeIdentifier.getTradeIds()).containsExactlyElementsOf(newTradeIds);
        tradeIdentifier.setVersionedTradeIds(newVersionedTradeIds);
        assertThat(tradeIdentifier.getVersionedTradeIds()).containsExactlyElementsOf(newVersionedTradeIds);
        tradeIdentifier.setId(newId);
        assertThat(tradeIdentifier.getId()).isSameAs(newId);
    }

    @Test
    void shouldRejectANullPartyReferenceInTheSetterAndKeepThePreviousOneWithPartyReference() {
        TradeIdentifier tradeIdentifier = new TradeIdentifier(SampleValues.partyReference(), SampleValues.accountReference(), List.of(SampleValues.tradeId()), List.of(SampleValues.versionedTradeId()), SampleValues.id());
        PartyReference before = tradeIdentifier.getPartyReference();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> tradeIdentifier.setPartyReference(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("partyReference is required");
        assertThat(tradeIdentifier.getPartyReference()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheAccountReferenceWithPartyReference() {
        TradeIdentifier tradeIdentifier = new TradeIdentifier(SampleValues.partyReference(), SampleValues.accountReference(), List.of(SampleValues.tradeId()), List.of(SampleValues.versionedTradeId()), SampleValues.id());

        tradeIdentifier.setAccountReference(null);

        assertThat(tradeIdentifier.getAccountReference()).isNull();
    }

    @Test
    void shouldRemoveTheTradeIdsWithPartyReference() {
        TradeIdentifier tradeIdentifier = new TradeIdentifier(SampleValues.partyReference(), SampleValues.accountReference(), List.of(SampleValues.tradeId()), List.of(SampleValues.versionedTradeId()), SampleValues.id());

        tradeIdentifier.setTradeIds(null);

        assertThat(tradeIdentifier.getTradeIds()).isEmpty();
    }

    @Test
    void shouldRemoveTheVersionedTradeIdsWithPartyReference() {
        TradeIdentifier tradeIdentifier = new TradeIdentifier(SampleValues.partyReference(), SampleValues.accountReference(), List.of(SampleValues.tradeId()), List.of(SampleValues.versionedTradeId()), SampleValues.id());

        tradeIdentifier.setVersionedTradeIds(null);

        assertThat(tradeIdentifier.getVersionedTradeIds()).isEmpty();
    }

    @Test
    void shouldRemoveTheIdWithPartyReference() {
        TradeIdentifier tradeIdentifier = new TradeIdentifier(SampleValues.partyReference(), SampleValues.accountReference(), List.of(SampleValues.tradeId()), List.of(SampleValues.versionedTradeId()), SampleValues.id());

        tradeIdentifier.setId(null);

        assertThat(tradeIdentifier.getId()).isNull();
    }

    @Test
    void shouldCopyTheTradeIdsWithPartyReference() {
        List<TradeId> source = new ArrayList<>(List.of(SampleValues.tradeId()));
        TradeIdentifier tradeIdentifier = new TradeIdentifier(SampleValues.partyReference(), SampleValues.accountReference(), source, List.of(SampleValues.versionedTradeId()), SampleValues.id());
        source.add(SampleValues.tradeId());

        assertThat(tradeIdentifier.getTradeIds()).hasSize(1);
        assertThatThrownBy(() -> tradeIdentifier.getTradeIds().add(SampleValues.tradeId()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldCopyTheVersionedTradeIdsWithPartyReference() {
        List<VersionedTradeId> source = new ArrayList<>(List.of(SampleValues.versionedTradeId()));
        TradeIdentifier tradeIdentifier = new TradeIdentifier(SampleValues.partyReference(), SampleValues.accountReference(), List.of(SampleValues.tradeId()), source, SampleValues.id());
        source.add(SampleValues.versionedTradeId());

        assertThat(tradeIdentifier.getVersionedTradeIds()).hasSize(1);
        assertThatThrownBy(() -> tradeIdentifier.getVersionedTradeIds().add(SampleValues.versionedTradeId()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
