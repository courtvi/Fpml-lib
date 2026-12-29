package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.xsd.PositiveInteger;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class IntermediaryInformationTest {

    @Test
    void shouldKeepEveryElement() {
        Routing routing = SampleValues.routing();
        PositiveInteger intermediarySequenceNumber = SampleValues.positiveInteger();
        PartyReference intermediaryPartyReference = SampleValues.partyReference();

        IntermediaryInformation intermediaryInformation = new IntermediaryInformation(routing, intermediarySequenceNumber, intermediaryPartyReference);

        assertThat(intermediaryInformation.getRouting()).isSameAs(routing);
        assertThat(intermediaryInformation.getIntermediarySequenceNumber()).isSameAs(intermediarySequenceNumber);
        assertThat(intermediaryInformation.getIntermediaryPartyReference()).isSameAs(intermediaryPartyReference);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        IntermediaryInformation intermediaryInformation = new IntermediaryInformation(SampleValues.routing(), SampleValues.positiveInteger(), null);

        assertThat(intermediaryInformation.getIntermediaryPartyReference()).isNull();
    }

    @Test
    void shouldRejectANullRouting() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new IntermediaryInformation(null, SampleValues.positiveInteger(), SampleValues.partyReference()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("routing is required");
    }

    @Test
    void shouldRejectANullIntermediarySequenceNumber() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new IntermediaryInformation(SampleValues.routing(), null, SampleValues.partyReference()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("intermediarySequenceNumber is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        IntermediaryInformation intermediaryInformation = new IntermediaryInformation(SampleValues.routing(), SampleValues.positiveInteger(), SampleValues.partyReference());
        Routing newRouting = SampleValues.routing();
        PositiveInteger newIntermediarySequenceNumber = SampleValues.positiveInteger();
        PartyReference newIntermediaryPartyReference = SampleValues.partyReference();

        intermediaryInformation.setRouting(newRouting);
        assertThat(intermediaryInformation.getRouting()).isSameAs(newRouting);
        intermediaryInformation.setIntermediarySequenceNumber(newIntermediarySequenceNumber);
        assertThat(intermediaryInformation.getIntermediarySequenceNumber()).isSameAs(newIntermediarySequenceNumber);
        intermediaryInformation.setIntermediaryPartyReference(newIntermediaryPartyReference);
        assertThat(intermediaryInformation.getIntermediaryPartyReference()).isSameAs(newIntermediaryPartyReference);
    }

    @Test
    void shouldRejectANullRoutingInTheSetterAndKeepThePreviousOne() {
        IntermediaryInformation intermediaryInformation = new IntermediaryInformation(SampleValues.routing(), SampleValues.positiveInteger(), SampleValues.partyReference());
        Routing before = intermediaryInformation.getRouting();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> intermediaryInformation.setRouting(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("routing is required");
        assertThat(intermediaryInformation.getRouting()).isSameAs(before);
    }

    @Test
    void shouldRejectANullIntermediarySequenceNumberInTheSetterAndKeepThePreviousOne() {
        IntermediaryInformation intermediaryInformation = new IntermediaryInformation(SampleValues.routing(), SampleValues.positiveInteger(), SampleValues.partyReference());
        PositiveInteger before = intermediaryInformation.getIntermediarySequenceNumber();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> intermediaryInformation.setIntermediarySequenceNumber(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("intermediarySequenceNumber is required");
        assertThat(intermediaryInformation.getIntermediarySequenceNumber()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheIntermediaryPartyReference() {
        IntermediaryInformation intermediaryInformation = new IntermediaryInformation(SampleValues.routing(), SampleValues.positiveInteger(), SampleValues.partyReference());

        intermediaryInformation.setIntermediaryPartyReference(null);

        assertThat(intermediaryInformation.getIntermediaryPartyReference()).isNull();
    }
}
