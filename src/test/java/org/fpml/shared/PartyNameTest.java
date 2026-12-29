package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PartyNameTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI partyNameScheme = SampleValues.uri();

        PartyName partyName = new PartyName(value, partyNameScheme);

        assertThat(partyName.getPartyName()).isSameAs(value);
        assertThat(partyName.getPartyNameScheme()).isSameAs(partyNameScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        PartyName partyName = new PartyName(SampleValues.scheme(), null);

        assertThat(partyName.getPartyNameScheme()).isNull();
    }

    @Test
    void shouldRejectANullPartyName() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PartyName(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("partyName value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        PartyName partyName = new PartyName(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newPartyNameScheme = SampleValues.uri();

        partyName.setPartyName(newValue);
        assertThat(partyName.getPartyName()).isSameAs(newValue);
        partyName.setPartyNameScheme(newPartyNameScheme);
        assertThat(partyName.getPartyNameScheme()).isSameAs(newPartyNameScheme);
    }

    @Test
    void shouldRejectANullPartyNameInTheSetterAndKeepThePreviousOne() {
        PartyName partyName = new PartyName(SampleValues.scheme(), SampleValues.uri());
        Scheme before = partyName.getPartyName();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> partyName.setPartyName(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("partyName value must not be null");
        assertThat(partyName.getPartyName()).isSameAs(before);
    }

    @Test
    void shouldRemoveThePartyNameScheme() {
        PartyName partyName = new PartyName(SampleValues.scheme(), SampleValues.uri());

        partyName.setPartyNameScheme(null);

        assertThat(partyName.getPartyNameScheme()).isNull();
    }
}
