package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PartyIdTest {

    @Test
    void shouldKeepEveryElement() {
        NonEmptyScheme value = SampleValues.nonEmptyScheme();
        NonEmptyURI partyIdScheme = SampleValues.uri();

        PartyId partyId = new PartyId(value, partyIdScheme);

        assertThat(partyId.getPartyId()).isSameAs(value);
        assertThat(partyId.getPartyIdScheme()).isSameAs(partyIdScheme);
    }

    @Test
    void shouldRejectANullPartyId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PartyId(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("partyId value must not be null");
    }

    @Test
    void shouldRejectANullPartyIdScheme() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PartyId(SampleValues.nonEmptyScheme(), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("partyIdScheme is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        PartyId partyId = new PartyId(SampleValues.nonEmptyScheme(), SampleValues.uri());
        NonEmptyScheme newValue = SampleValues.nonEmptyScheme();
        NonEmptyURI newPartyIdScheme = SampleValues.uri();

        partyId.setPartyId(newValue);
        assertThat(partyId.getPartyId()).isSameAs(newValue);
        partyId.setPartyIdScheme(newPartyIdScheme);
        assertThat(partyId.getPartyIdScheme()).isSameAs(newPartyIdScheme);
    }

    @Test
    void shouldRejectANullPartyIdInTheSetterAndKeepThePreviousOne() {
        PartyId partyId = new PartyId(SampleValues.nonEmptyScheme(), SampleValues.uri());
        NonEmptyScheme before = partyId.getPartyId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> partyId.setPartyId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("partyId value must not be null");
        assertThat(partyId.getPartyId()).isSameAs(before);
    }

    @Test
    void shouldRejectANullPartyIdSchemeInTheSetterAndKeepThePreviousOne() {
        PartyId partyId = new PartyId(SampleValues.nonEmptyScheme(), SampleValues.uri());
        NonEmptyURI before = partyId.getPartyIdScheme();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> partyId.setPartyIdScheme(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("partyIdScheme is required");
        assertThat(partyId.getPartyIdScheme()).isSameAs(before);
    }
}
