package org.fpml.shared;

import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PartyRoleTest {

    private static final String MESSAGE = "partyRole value must not be null";
    private static final URI DEFAULT_SCHEME = URI.create("http://www.fpml.org/coding-scheme/party-role");
    private static final URI OTHER_SCHEME = URI.create("http://www.example.com/coding-scheme/party-role");

    @Test
    void shouldKeepTheValue() {
        PartyRole role = new PartyRole(new Scheme("Guarantor"));

        assertThat(role.getPartyRole().getValue()).isEqualTo("Guarantor");
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PartyRole(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
    }

    @Test
    void shouldRejectANullValueWithAnExplicitScheme() {
        NonEmptyURI scheme = new NonEmptyURI(OTHER_SCHEME);

        assertThatThrownBy(() -> new PartyRole(null, scheme))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        PartyRole role = new PartyRole(new Scheme("Guarantor"));

        assertThat(role.getPartyRoleScheme().getNonEmptyURI()).isEqualTo(DEFAULT_SCHEME);
    }

    @Test
    void shouldKeepAnExplicitScheme() {
        PartyRole role = new PartyRole(new Scheme("Guarantor"), new NonEmptyURI(OTHER_SCHEME));

        assertThat(role.getPartyRoleScheme().getNonEmptyURI()).isEqualTo(OTHER_SCHEME);
    }

    @Test
    void shouldReplaceTheValue() {
        PartyRole role = new PartyRole(new Scheme("Guarantor"));

        role.setPartyRole(new Scheme("Custodian"));

        assertThat(role.getPartyRole().getValue()).isEqualTo("Custodian");
    }

    @Test
    void shouldRejectANullValueInTheSetterAndKeepThePreviousOne() {
        PartyRole role = new PartyRole(new Scheme("Guarantor"));
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> role.setPartyRole(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
        assertThat(role.getPartyRole().getValue()).isEqualTo("Guarantor");
    }

    @Test
    void shouldReplaceTheScheme() {
        PartyRole role = new PartyRole(new Scheme("Guarantor"));

        role.setPartyRoleScheme(new NonEmptyURI(OTHER_SCHEME));

        assertThat(role.getPartyRoleScheme().getNonEmptyURI()).isEqualTo(OTHER_SCHEME);
    }
}