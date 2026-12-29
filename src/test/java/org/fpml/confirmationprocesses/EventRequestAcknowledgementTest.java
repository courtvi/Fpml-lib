package org.fpml.confirmationprocesses;

import org.fpml.doc.FpMLVersion;
import org.fpml.doc.Validation;
import org.fpml.doc.VersionAttributes;
import org.fpml.msg.CorrelationId;
import org.fpml.msg.MessageAddress;
import org.fpml.msg.MessageId;
import org.fpml.msg.ResponseMessageHeader;
import org.fpml.shared.Account;
import org.fpml.shared.AccountId;
import org.fpml.shared.NonEmptyScheme;
import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Party;
import org.fpml.shared.PartyId;
import org.fpml.shared.PartyReference;
import org.fpml.shared.Scheme;
import org.fpml.xsd.Href;
import org.fpml.xsd.Id;
import org.fpml.xsd.PositiveInteger;
import org.fpml.xsd.XsdDateTime;

import org.junit.jupiter.api.Test;

import java.net.URI;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class EventRequestAcknowledgementTest {

    private static NonEmptyURI uri(String s) {
        return new NonEmptyURI(URI.create(s));
    }

    private static VersionAttributes version() {
        return new VersionAttributes(new FpMLVersion("5-13"));
    }

    private static ResponseMessageHeader header() {
        return new ResponseMessageHeader(
                new MessageId(new NonEmptyScheme("BO-ACK-1"), uri("http://www.example.com/coding-scheme/message-id")),
                new MessageId(new NonEmptyScheme("MX-1"), uri("http://www.example.com/coding-scheme/message-id")),
                new MessageAddress(new Scheme("BACKOFFICE"), null),
                null, null,
                new XsdDateTime(LocalDateTime.of(2026, 12, 19, 9, 30, 16), ZoneOffset.UTC),
                null);
    }

    private static CorrelationId correlationId() {
        return new CorrelationId(new NonEmptyScheme("MX123456"), uri("http://www.example.com/coding-scheme/correlation-id"));
    }

    private static Party party() {
        return new Party(new Id("party1"),
                List.of(new PartyId(new NonEmptyScheme("549300ABCDEF"), uri("http://www.fpml.org/coding-scheme/external/iso17442"))),
                null);
    }

    private static Account account() {
        return new Account(new Id("account1"), List.of(new AccountId(new NonEmptyScheme("ACC-1"), null)), null, null,
                new PartyReference(new Href("party1")), null);
    }

    /** Required content only: header, correlationId (and the fpmlVersion attribute). */
    private static EventRequestAcknowledgement minimal() {
        return new EventRequestAcknowledgement(version(), header(), null, null, correlationId(),
                null, null, null, null, null, null);
    }

    @Test
    void shouldKeepTheRequiredContent() {
        VersionAttributes version = version();
        ResponseMessageHeader header = header();
        CorrelationId correlationId = correlationId();

        EventRequestAcknowledgement ack = new EventRequestAcknowledgement(version, header, null, null,
                correlationId, null, null, null, null, null, null);

        assertThat(ack.getVersionAttributes()).isSameAs(version);
        assertThat(ack.getHeader()).isSameAs(header);
        assertThat(ack.getCorrelationId()).isSameAs(correlationId);
    }

    @Test
    void shouldRequireTheVersionAttributes() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new EventRequestAcknowledgement(null, header(), null, null, correlationId(),
                null, null, null, null, null, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("fpmlVersion is required");
    }

    @Test
    void shouldRequireTheHeader() {
        assertThatThrownBy(() -> new EventRequestAcknowledgement(version(), null, null, null, correlationId(),
                null, null, null, null, null, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("header is required");
    }

    @Test
    void shouldRequireTheCorrelationId() {
        assertThatThrownBy(() -> new EventRequestAcknowledgement(version(), header(), null, null, null,
                null, null, null, null, null, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("correlationId is required");
    }

    @Test
    void shouldRejectNullForTheRequiredContentInTheSettersAndKeepThePreviousValue() {
        EventRequestAcknowledgement ack = minimal();
        VersionAttributes version = ack.getVersionAttributes();
        ResponseMessageHeader header = ack.getHeader();
        CorrelationId correlationId = ack.getCorrelationId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> ack.setVersionAttributes(null)).hasMessage("fpmlVersion is required");
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> ack.setHeader(null)).hasMessage("header is required");
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> ack.setCorrelationId(null)).hasMessage("correlationId is required");

        assertThat(ack.getVersionAttributes()).isSameAs(version);
        assertThat(ack.getHeader()).isSameAs(header);
        assertThat(ack.getCorrelationId()).isSameAs(correlationId);
    }

    @Test
    void shouldHaveNoOptionalContentByDefault() {
        EventRequestAcknowledgement ack = minimal();

        assertThat(ack.getParentCorrelationId()).isNull();
        assertThat(ack.getSequenceNumber()).isNull();
        assertThat(ack.getOnBehalfOf()).isNull();
        assertThat(ack.getOriginalMessage()).isNull();
        assertThat(ack.getTradeReferenceInformation()).isNull();
        assertThat(ack.getParties()).isEmpty();
        assertThat(ack.getAccounts()).isEmpty();
    }

    @Test
    void shouldSetTheSequenceNumber() {
        EventRequestAcknowledgement ack = minimal();
        PositiveInteger one = new PositiveInteger(1);

        ack.setSequenceNumber(one);

        assertThat(ack.getSequenceNumber()).isSameAs(one);
    }

    @Test
    @SuppressWarnings("deprecation")
    void shouldHaveNoValidationByDefaultAndKeepTheOnesSet() {
        EventRequestAcknowledgement ack = minimal();
        assertThat(ack.getValidations()).isEmpty();

        Validation validation = new Validation(new Scheme("rules"), uri("http://www.example.com/validation"));
        ack.setValidations(List.of(validation));

        assertThat(ack.getValidations()).containsExactly(validation);
    }

    @Test
    void shouldKeepPartiesAndAccounts() {
        Party party = party();
        Account account = account();

        EventRequestAcknowledgement ack = new EventRequestAcknowledgement(version(), header(), null, null,
                correlationId(), null, null, null, null, List.of(party), List.of(account));

        assertThat(ack.getParties()).containsExactly(party);
        assertThat(ack.getAccounts()).containsExactly(account);
    }

    @Test
    void shouldRejectAccountsWithoutPartyInTheConstructor() {
        assertThatThrownBy(() -> new EventRequestAcknowledgement(version(), header(), null, null, correlationId(),
                null, null, null, null, null, List.of(account())))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("accounts require at least one party");
    }

    @Test
    void shouldRejectAccountsWithoutPartyInTheSetter() {
        EventRequestAcknowledgement ack = minimal();

        assertThatThrownBy(() -> ack.setAccounts(List.of(account())))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("accounts require at least one party");
        assertThat(ack.getAccounts()).isEmpty();
    }

    @Test
    void shouldRejectRemovingThePartiesWhileAccountsRemain() {
        EventRequestAcknowledgement ack = minimal();
        ack.setParties(List.of(party()));
        ack.setAccounts(List.of(account()));

        assertThatThrownBy(() -> ack.setParties(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("accounts require at least one party");
        assertThat(ack.getParties()).hasSize(1);
    }

    @Test
    void shouldClearAccountsThenParties() {
        EventRequestAcknowledgement ack = minimal();
        ack.setParties(List.of(party()));
        ack.setAccounts(List.of(account()));

        ack.setAccounts(null);
        ack.setParties(null);

        assertThat(ack.getAccounts()).isEmpty();
        assertThat(ack.getParties()).isEmpty();
    }
}