package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PartyRoleTypeTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI partyRoleTypeScheme = SampleValues.uri();

        PartyRoleType partyRoleType = new PartyRoleType(value, partyRoleTypeScheme);

        assertThat(partyRoleType.getPartyRoleType()).isSameAs(value);
        assertThat(partyRoleType.getPartyRoleTypeScheme()).isSameAs(partyRoleTypeScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        PartyRoleType partyRoleType = new PartyRoleType(SampleValues.scheme(), null);

        assertThat(partyRoleType.getPartyRoleTypeScheme()).isNull();
    }

    @Test
    void shouldRejectANullPartyRoleType() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PartyRoleType(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("partyRoleType value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        PartyRoleType partyRoleType = new PartyRoleType(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newPartyRoleTypeScheme = SampleValues.uri();

        partyRoleType.setPartyRoleType(newValue);
        assertThat(partyRoleType.getPartyRoleType()).isSameAs(newValue);
        partyRoleType.setPartyRoleTypeScheme(newPartyRoleTypeScheme);
        assertThat(partyRoleType.getPartyRoleTypeScheme()).isSameAs(newPartyRoleTypeScheme);
    }

    @Test
    void shouldRejectANullPartyRoleTypeInTheSetterAndKeepThePreviousOne() {
        PartyRoleType partyRoleType = new PartyRoleType(SampleValues.scheme(), SampleValues.uri());
        Scheme before = partyRoleType.getPartyRoleType();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> partyRoleType.setPartyRoleType(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("partyRoleType value must not be null");
        assertThat(partyRoleType.getPartyRoleType()).isSameAs(before);
    }

    @Test
    void shouldRemoveThePartyRoleTypeScheme() {
        PartyRoleType partyRoleType = new PartyRoleType(SampleValues.scheme(), SampleValues.uri());

        partyRoleType.setPartyRoleTypeScheme(null);

        assertThat(partyRoleType.getPartyRoleTypeScheme()).isNull();
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        PartyRoleType partyRoleType = new PartyRoleType(SampleValues.scheme());

        assertThat(partyRoleType.getPartyRoleTypeScheme().getNonEmptyURI()).isEqualTo(URI.create("http://www.fpml.org/coding-scheme/party-role-type"));
    }

    @Test
    void shouldRejectANullPartyRoleTypeWithTheShortConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PartyRoleType(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("partyRoleType value must not be null");
    }
}
