package org.fpml.confirmationprocesses;

import org.fpml.doc.FpMLVersion;
import org.fpml.doc.SampleTrades;
import org.fpml.doc.Trade;
import org.fpml.doc.Validation;
import org.fpml.doc.VersionAttributes;
import org.fpml.msg.CorrelationId;
import org.fpml.msg.MessageAddress;
import org.fpml.msg.MessageId;
import org.fpml.msg.RequestMessageHeader;
import org.fpml.shared.Account;
import org.fpml.shared.AccountId;
import org.fpml.shared.NonEmptyScheme;
import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.OnBehalfOf;
import org.fpml.shared.OriginatingEvent;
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

class ExecutionNotificationTest {

    private static NonEmptyURI uri(String s) {
        return new NonEmptyURI(URI.create(s));
    }

    private static VersionAttributes version() {
        return new VersionAttributes(new FpMLVersion("5-13"));
    }

    private static RequestMessageHeader header() {
        return new RequestMessageHeader(
                new MessageId(new NonEmptyScheme("MX-1"), uri("http://www.example.com/coding-scheme/message-id")),
                new MessageAddress(new Scheme("MUREX"), null),
                null, null,
                new XsdDateTime(LocalDateTime.of(2026, 12, 19, 9, 30, 15), ZoneOffset.UTC),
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

    private static ExecutionNotification minimal() {
        return new ExecutionNotification(version(), header(), null, false, null, null, null,
                null, null, SampleTrades.trade(), List.of(party()), null);
    }

    private static ExecutionNotification correlated() {
        return new ExecutionNotification(version(), header(), null, false, null, correlationId(),
                new PositiveInteger(1), null, null, SampleTrades.trade(), List.of(party()), null);
    }

    @Test
    void shouldKeepTheRequiredContent() {
        VersionAttributes version = version();
        RequestMessageHeader header = header();
        Trade trade = SampleTrades.trade();
        Party party = party();

        ExecutionNotification notification = new ExecutionNotification(version, header, null, false, null, null,
                null, null, null, trade, List.of(party), null);

        assertThat(notification.getVersionAttributes()).isSameAs(version);
        assertThat(notification.getHeader()).isSameAs(header);
        assertThat(notification.getIsCorrection()).isFalse();
        assertThat(notification.getTrade()).isSameAs(trade);
        assertThat(notification.getParties()).containsExactly(party);
    }

    @Test
    void shouldRequireTheVersionAttributes() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExecutionNotification(null, header(), null, false, null, null, null,
                null, null, SampleTrades.trade(), List.of(party()), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("fpmlVersion is required");
    }

    @Test
    void shouldRequireTheHeader() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExecutionNotification(version(), null, null, false, null, null, null,
                null, null, SampleTrades.trade(), List.of(party()), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("header is required");
    }

    @Test
    void shouldRequireIsCorrection() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExecutionNotification(version(), header(), null, null, null, null, null,
                null, null, SampleTrades.trade(), List.of(party()), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("isCorrection is required");
    }

    @Test
    void shouldRequireTheTrade() {
        assertThatThrownBy(() -> new ExecutionNotification(version(), header(), null, false, null, null, null,
                null, null, null, List.of(party()), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("trade is required");
    }

    @Test
    void shouldRequireAtLeastOneParty() {
        assertThatThrownBy(() -> new ExecutionNotification(version(), header(), null, false, null, null, null,
                null, null, SampleTrades.trade(), null, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one party is required");
        assertThatThrownBy(() -> new ExecutionNotification(version(), header(), null, false, null, null, null,
                null, null, SampleTrades.trade(), List.of(), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one party is required");
    }

    @Test
    void shouldRejectNullForTheRequiredContentInTheSettersAndKeepThePreviousValue() {
        ExecutionNotification notification = minimal();
        VersionAttributes version = notification.getVersionAttributes();
        RequestMessageHeader header = notification.getHeader();
        Trade trade = notification.getTrade();
        List<Party> parties = notification.getParties();

        //noinspection DataFlowIssue
        assertThatThrownBy(() -> notification.setVersionAttributes(null)).hasMessage("fpmlVersion is required");
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> notification.setHeader(null)).hasMessage("header is required");
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> notification.setIsCorrection(null)).hasMessage("isCorrection is required");
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> notification.setTrade(null)).hasMessage("trade is required");
        //noinspection DataFlowIssue

        assertThatThrownBy(() -> notification.setParties(null)).hasMessage("at least one party is required");
        assertThatThrownBy(() -> notification.setParties(List.of())).hasMessage("at least one party is required");

        assertThat(notification.getVersionAttributes()).isSameAs(version);
        assertThat(notification.getHeader()).isSameAs(header);
        assertThat(notification.getIsCorrection()).isFalse();
        assertThat(notification.getTrade()).isSameAs(trade);
        assertThat(notification.getParties()).isSameAs(parties);
    }

    @Test
    void shouldSetIsCorrection() {
        ExecutionNotification notification = minimal();

        notification.setIsCorrection(true);

        assertThat(notification.getIsCorrection()).isTrue();
    }

    @Test
    void shouldHaveNoOptionalContentByDefault() {
        ExecutionNotification notification = minimal();

        assertThat(notification.getParentCorrelationId()).isNull();
        assertThat(notification.getCorrelationId()).isNull();
        assertThat(notification.getSequenceNumber()).isNull();
        assertThat(notification.getOnBehalfOf()).isNull();
        assertThat(notification.getOriginatingEvent()).isNull();
        assertThat(notification.getAccounts()).isEmpty();
    }

    @Test
    void shouldKeepTheCorrelation() {
        CorrelationId parent = new CorrelationId(new NonEmptyScheme("MX000001"), uri("http://www.example.com/coding-scheme/correlation-id"));
        CorrelationId correlationId = correlationId();
        PositiveInteger sequenceNumber = new PositiveInteger(2);

        ExecutionNotification notification = new ExecutionNotification(version(), header(), null, true, parent,
                correlationId, sequenceNumber, null, null, SampleTrades.trade(), List.of(party()), null);

        assertThat(notification.getParentCorrelationId()).isSameAs(parent);
        assertThat(notification.getCorrelationId()).isSameAs(correlationId);
        assertThat(notification.getSequenceNumber()).isSameAs(sequenceNumber);
    }

    @Test
    void shouldRejectACorrelationIdWithoutSequenceNumber() {
        assertThatThrownBy(() -> new ExecutionNotification(version(), header(), null, false, null, correlationId(),
                null, null, null, SampleTrades.trade(), List.of(party()), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("correlationId and sequenceNumber are required together");
    }

    @Test
    void shouldRejectASequenceNumberWithoutCorrelationId() {
        assertThatThrownBy(() -> new ExecutionNotification(version(), header(), null, false, null, null,
                new PositiveInteger(1), null, null, SampleTrades.trade(), List.of(party()), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("correlationId and sequenceNumber are required together");
    }

    @Test
    void shouldRejectAParentCorrelationIdAlone() {
        CorrelationId parent = new CorrelationId(new NonEmptyScheme("MX000001"), uri("http://www.example.com/coding-scheme/correlation-id"));

        assertThatThrownBy(() -> new ExecutionNotification(version(), header(), null, false, parent, null, null,
                null, null, SampleTrades.trade(), List.of(party()), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("correlationId and sequenceNumber are required together");
    }

    @Test
    void shouldRejectAPartialCorrelationInTheSetters() {
        ExecutionNotification notification = minimal();

        assertThatThrownBy(() -> notification.setCorrelationId(correlationId()))
                .hasMessage("correlationId and sequenceNumber are required together");
        assertThatThrownBy(() -> notification.setSequenceNumber(new PositiveInteger(1)))
                .hasMessage("correlationId and sequenceNumber are required together");
        assertThat(notification.getCorrelationId()).isNull();
        assertThat(notification.getSequenceNumber()).isNull();
    }

    @Test
    void shouldRejectRemovingPartOfTheCorrelationInTheSetters() {
        ExecutionNotification notification = correlated();
        CorrelationId correlationId = notification.getCorrelationId();
        PositiveInteger sequenceNumber = notification.getSequenceNumber();

        assertThatThrownBy(() -> notification.setCorrelationId(null))
                .hasMessage("correlationId and sequenceNumber are required together");
        assertThatThrownBy(() -> notification.setSequenceNumber(null))
                .hasMessage("correlationId and sequenceNumber are required together");
        assertThat(notification.getCorrelationId()).isSameAs(correlationId);
        assertThat(notification.getSequenceNumber()).isSameAs(sequenceNumber);
    }

    @Test
    void shouldReplaceTheCorrelationValues() {
        ExecutionNotification notification = correlated();
        CorrelationId parent = new CorrelationId(new NonEmptyScheme("MX000001"), uri("http://www.example.com/coding-scheme/correlation-id"));
        CorrelationId other = new CorrelationId(new NonEmptyScheme("MX999999"), uri("http://www.example.com/coding-scheme/correlation-id"));
        PositiveInteger two = new PositiveInteger(2);

        notification.setParentCorrelationId(parent);
        notification.setCorrelationId(other);
        notification.setSequenceNumber(two);

        assertThat(notification.getParentCorrelationId()).isSameAs(parent);
        assertThat(notification.getCorrelationId()).isSameAs(other);
        assertThat(notification.getSequenceNumber()).isSameAs(two);
    }

    @Test
    void shouldRejectAParentCorrelationIdWithoutCorrelation() {
        ExecutionNotification notification = minimal();
        CorrelationId parent = new CorrelationId(new NonEmptyScheme("MX000001"), uri("http://www.example.com/coding-scheme/correlation-id"));

        assertThatThrownBy(() -> notification.setParentCorrelationId(parent))
                .hasMessage("correlationId and sequenceNumber are required together");
        assertThat(notification.getParentCorrelationId()).isNull();
    }

    @Test
    void shouldSetTheOptionalElements() {
        ExecutionNotification notification = minimal();
        OnBehalfOf onBehalfOf = new OnBehalfOf(new PartyReference(new Href("party1")), null);
        OriginatingEvent originatingEvent = new OriginatingEvent(new Scheme("Trade"), null);
        Account account = account();

        notification.setOnBehalfOf(onBehalfOf);
        notification.setOriginatingEvent(originatingEvent);
        notification.setAccounts(List.of(account));

        assertThat(notification.getOnBehalfOf()).isSameAs(onBehalfOf);
        assertThat(notification.getOriginatingEvent()).isSameAs(originatingEvent);
        assertThat(notification.getAccounts()).containsExactly(account);
    }

    @Test
    void shouldClearTheAccounts() {
        ExecutionNotification notification = minimal();
        notification.setAccounts(List.of(account()));

        notification.setAccounts(null);

        assertThat(notification.getAccounts()).isEmpty();
    }

    @Test
    @SuppressWarnings("deprecation")
    void shouldHaveNoValidationByDefaultAndKeepTheOnesSet() {
        ExecutionNotification notification = minimal();
        assertThat(notification.getValidations()).isEmpty();

        Validation validation = new Validation(new Scheme("rules"), uri("http://www.example.com/validation"));
        notification.setValidations(List.of(validation));

        assertThat(notification.getValidations()).containsExactly(validation);
    }
}