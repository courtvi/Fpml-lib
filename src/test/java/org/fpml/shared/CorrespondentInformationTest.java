package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CorrespondentInformationTest {

    @Test
    void shouldKeepEveryElement() {
        Routing routing = SampleValues.routing();
        PartyReference correspondentPartyReference = SampleValues.partyReference();

        CorrespondentInformation correspondentInformation = new CorrespondentInformation(routing, correspondentPartyReference);

        assertThat(correspondentInformation.getRouting()).isSameAs(routing);
        assertThat(correspondentInformation.getCorrespondentPartyReference()).isSameAs(correspondentPartyReference);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        CorrespondentInformation correspondentInformation = new CorrespondentInformation(SampleValues.routing(), null);

        assertThat(correspondentInformation.getCorrespondentPartyReference()).isNull();
    }

    @Test
    void shouldRejectANullRouting() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new CorrespondentInformation(null, SampleValues.partyReference()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("routing is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        CorrespondentInformation correspondentInformation = new CorrespondentInformation(SampleValues.routing(), SampleValues.partyReference());
        Routing newRouting = SampleValues.routing();
        PartyReference newCorrespondentPartyReference = SampleValues.partyReference();

        correspondentInformation.setRouting(newRouting);
        assertThat(correspondentInformation.getRouting()).isSameAs(newRouting);
        correspondentInformation.setCorrespondentPartyReference(newCorrespondentPartyReference);
        assertThat(correspondentInformation.getCorrespondentPartyReference()).isSameAs(newCorrespondentPartyReference);
    }

    @Test
    void shouldRejectANullRoutingInTheSetterAndKeepThePreviousOne() {
        CorrespondentInformation correspondentInformation = new CorrespondentInformation(SampleValues.routing(), SampleValues.partyReference());
        Routing before = correspondentInformation.getRouting();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> correspondentInformation.setRouting(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("routing is required");
        assertThat(correspondentInformation.getRouting()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheCorrespondentPartyReference() {
        CorrespondentInformation correspondentInformation = new CorrespondentInformation(SampleValues.routing(), SampleValues.partyReference());

        correspondentInformation.setCorrespondentPartyReference(null);

        assertThat(correspondentInformation.getCorrespondentPartyReference()).isNull();
    }
}
