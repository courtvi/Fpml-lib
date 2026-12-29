package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.xsd.Id;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PartyTest {

    @Test
    void shouldKeepEveryElement() {
        Id id = SampleValues.id();
        List<PartyId> partyIds = List.of(SampleValues.partyId());
        PartyName partyName = SampleValues.partyName();

        Party party = new Party(id, partyIds, partyName);

        assertThat(party.getId()).isSameAs(id);
        assertThat(party.getPartyIds()).containsExactlyElementsOf(partyIds);
        assertThat(party.getPartyName()).isSameAs(partyName);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        Party party = new Party(SampleValues.id(), List.of(SampleValues.partyId()), null);

        assertThat(party.getPartyName()).isNull();
    }

    @Test
    void shouldRejectANullId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Party(null, List.of(SampleValues.partyId()), SampleValues.partyName()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("id is required");
    }

    @Test
    void shouldRejectANullPartyIds() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Party(SampleValues.id(), null, SampleValues.partyName()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one partyId is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        Party party = new Party(SampleValues.id(), List.of(SampleValues.partyId()), SampleValues.partyName());
        Id newId = SampleValues.id();
        List<PartyId> newPartyIds = List.of(SampleValues.partyId());
        PartyName newPartyName = SampleValues.partyName();

        party.setId(newId);
        assertThat(party.getId()).isSameAs(newId);
        party.setPartyIds(newPartyIds);
        assertThat(party.getPartyIds()).containsExactlyElementsOf(newPartyIds);
        party.setPartyName(newPartyName);
        assertThat(party.getPartyName()).isSameAs(newPartyName);
    }

    @Test
    void shouldRejectANullIdInTheSetterAndKeepThePreviousOne() {
        Party party = new Party(SampleValues.id(), List.of(SampleValues.partyId()), SampleValues.partyName());
        Id before = party.getId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> party.setId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("id is required");
        assertThat(party.getId()).isSameAs(before);
    }

    @Test
    void shouldRemoveThePartyIds() {
        Party party = new Party(SampleValues.id(), List.of(SampleValues.partyId()), SampleValues.partyName());

        party.setPartyIds(null);

        assertThat(party.getPartyIds()).isEmpty();
    }

    @Test
    void shouldRemoveThePartyName() {
        Party party = new Party(SampleValues.id(), List.of(SampleValues.partyId()), SampleValues.partyName());

        party.setPartyName(null);

        assertThat(party.getPartyName()).isNull();
    }

    @Test
    void shouldCopyThePartyIds() {
        List<PartyId> source = new ArrayList<>(List.of(SampleValues.partyId()));
        Party party = new Party(SampleValues.id(), source, SampleValues.partyName());
        source.add(SampleValues.partyId());

        assertThat(party.getPartyIds()).hasSize(1);
        assertThatThrownBy(() -> party.getPartyIds().add(SampleValues.partyId()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
