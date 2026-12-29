package org.fpml.confirmationprocesses;

import org.fpml.SampleValues;
import org.fpml.doc.Trade;
import org.fpml.doc.Validation;
import org.fpml.doc.VersionAttributes;
import org.fpml.msg.CorrelationId;
import org.fpml.msg.RequestMessageHeader;
import org.fpml.shared.Account;
import org.fpml.shared.OnBehalfOf;
import org.fpml.shared.OriginatingEvent;
import org.fpml.shared.Party;
import org.fpml.xsd.PositiveInteger;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ExecutionRetractedTest {

    @Test
    void shouldKeepEveryElement() {
        VersionAttributes versionAttributes = SampleValues.versionAttributes();
        RequestMessageHeader header = SampleValues.requestMessageHeader();
        List<Validation> validations = List.of(SampleValues.validation());
        CorrelationId parentCorrelationId = SampleValues.correlationId();
        CorrelationId correlationId = SampleValues.correlationId();
        PositiveInteger sequenceNumber = SampleValues.positiveInteger();
        OnBehalfOf onBehalfOf = SampleValues.onBehalfOf();
        OriginatingEvent originatingEvent = SampleValues.originatingEvent();
        Trade trade = SampleValues.trade();
        List<Party> parties = List.of(SampleValues.party());
        List<Account> accounts = List.of(SampleValues.account());

        ExecutionRetracted executionRetracted = new ExecutionRetracted(versionAttributes, header, validations, parentCorrelationId, correlationId, sequenceNumber, onBehalfOf, originatingEvent, trade, parties, accounts);

        assertThat(executionRetracted.getVersionAttributes()).isSameAs(versionAttributes);
        assertThat(executionRetracted.getHeader()).isSameAs(header);
        assertThat(executionRetracted.getValidations()).containsExactlyElementsOf(validations);
        assertThat(executionRetracted.getParentCorrelationId()).isSameAs(parentCorrelationId);
        assertThat(executionRetracted.getCorrelationId()).isSameAs(correlationId);
        assertThat(executionRetracted.getSequenceNumber()).isSameAs(sequenceNumber);
        assertThat(executionRetracted.getOnBehalfOf()).isSameAs(onBehalfOf);
        assertThat(executionRetracted.getOriginatingEvent()).isSameAs(originatingEvent);
        assertThat(executionRetracted.getTrade()).isSameAs(trade);
        assertThat(executionRetracted.getParties()).containsExactlyElementsOf(parties);
        assertThat(executionRetracted.getAccounts()).containsExactlyElementsOf(accounts);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        ExecutionRetracted executionRetracted = new ExecutionRetracted(SampleValues.versionAttributes(), SampleValues.requestMessageHeader(), null, null, SampleValues.correlationId(), SampleValues.positiveInteger(), null, null, SampleValues.trade(), List.of(SampleValues.party()), null);

        assertThat(executionRetracted.getValidations()).isEmpty();
        assertThat(executionRetracted.getParentCorrelationId()).isNull();
        assertThat(executionRetracted.getOnBehalfOf()).isNull();
        assertThat(executionRetracted.getOriginatingEvent()).isNull();
        assertThat(executionRetracted.getAccounts()).isEmpty();
    }

    @Test
    void shouldRejectANullVersionAttributes() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExecutionRetracted(null, SampleValues.requestMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), SampleValues.onBehalfOf(), SampleValues.originatingEvent(), SampleValues.trade(), List.of(SampleValues.party()), List.of(SampleValues.account())))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("fpmlVersion is required");
    }

    @Test
    void shouldRejectANullHeader() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExecutionRetracted(SampleValues.versionAttributes(), null, List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), SampleValues.onBehalfOf(), SampleValues.originatingEvent(), SampleValues.trade(), List.of(SampleValues.party()), List.of(SampleValues.account())))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("header is required");
    }

    @Test
    void shouldRejectANullCorrelationId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExecutionRetracted(SampleValues.versionAttributes(), SampleValues.requestMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), null, SampleValues.positiveInteger(), SampleValues.onBehalfOf(), SampleValues.originatingEvent(), SampleValues.trade(), List.of(SampleValues.party()), List.of(SampleValues.account())))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("correlationId and sequenceNumber are required together");
    }

    @Test
    void shouldRejectANullSequenceNumber() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExecutionRetracted(SampleValues.versionAttributes(), SampleValues.requestMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), null, SampleValues.onBehalfOf(), SampleValues.originatingEvent(), SampleValues.trade(), List.of(SampleValues.party()), List.of(SampleValues.account())))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("correlationId and sequenceNumber are required together");
    }

    @Test
    void shouldRejectANullTrade() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExecutionRetracted(SampleValues.versionAttributes(), SampleValues.requestMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), SampleValues.onBehalfOf(), SampleValues.originatingEvent(), null, List.of(SampleValues.party()), List.of(SampleValues.account())))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("originatingEvent requires a trade");
    }

    @Test
    void shouldRejectANullParties() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExecutionRetracted(SampleValues.versionAttributes(), SampleValues.requestMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), SampleValues.onBehalfOf(), SampleValues.originatingEvent(), SampleValues.trade(), null, List.of(SampleValues.account())))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("accounts require at least one party");
    }

    @Test
    void shouldReplaceEveryElement() {
        ExecutionRetracted executionRetracted = new ExecutionRetracted(SampleValues.versionAttributes(), SampleValues.requestMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), SampleValues.onBehalfOf(), SampleValues.originatingEvent(), SampleValues.trade(), List.of(SampleValues.party()), List.of(SampleValues.account()));
        VersionAttributes newVersionAttributes = SampleValues.versionAttributes();
        RequestMessageHeader newHeader = SampleValues.requestMessageHeader();
        List<Validation> newValidations = List.of(SampleValues.validation());
        CorrelationId newParentCorrelationId = SampleValues.correlationId();
        CorrelationId newCorrelationId = SampleValues.correlationId();
        PositiveInteger newSequenceNumber = SampleValues.positiveInteger();
        OnBehalfOf newOnBehalfOf = SampleValues.onBehalfOf();
        OriginatingEvent newOriginatingEvent = SampleValues.originatingEvent();
        Trade newTrade = SampleValues.trade();
        List<Party> newParties = List.of(SampleValues.party());
        List<Account> newAccounts = List.of(SampleValues.account());

        executionRetracted.setVersionAttributes(newVersionAttributes);
        assertThat(executionRetracted.getVersionAttributes()).isSameAs(newVersionAttributes);
        executionRetracted.setHeader(newHeader);
        assertThat(executionRetracted.getHeader()).isSameAs(newHeader);
        executionRetracted.setValidations(newValidations);
        assertThat(executionRetracted.getValidations()).containsExactlyElementsOf(newValidations);
        executionRetracted.setParentCorrelationId(newParentCorrelationId);
        assertThat(executionRetracted.getParentCorrelationId()).isSameAs(newParentCorrelationId);
        executionRetracted.setCorrelationId(newCorrelationId);
        assertThat(executionRetracted.getCorrelationId()).isSameAs(newCorrelationId);
        executionRetracted.setSequenceNumber(newSequenceNumber);
        assertThat(executionRetracted.getSequenceNumber()).isSameAs(newSequenceNumber);
        executionRetracted.setOnBehalfOf(newOnBehalfOf);
        assertThat(executionRetracted.getOnBehalfOf()).isSameAs(newOnBehalfOf);
        executionRetracted.setOriginatingEvent(newOriginatingEvent);
        assertThat(executionRetracted.getOriginatingEvent()).isSameAs(newOriginatingEvent);
        executionRetracted.setTrade(newTrade);
        assertThat(executionRetracted.getTrade()).isSameAs(newTrade);
        executionRetracted.setParties(newParties);
        assertThat(executionRetracted.getParties()).containsExactlyElementsOf(newParties);
        executionRetracted.setAccounts(newAccounts);
        assertThat(executionRetracted.getAccounts()).containsExactlyElementsOf(newAccounts);
    }

    @Test
    void shouldRejectANullVersionAttributesInTheSetterAndKeepThePreviousOne() {
        ExecutionRetracted executionRetracted = new ExecutionRetracted(SampleValues.versionAttributes(), SampleValues.requestMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), SampleValues.onBehalfOf(), SampleValues.originatingEvent(), SampleValues.trade(), List.of(SampleValues.party()), List.of(SampleValues.account()));
        VersionAttributes before = executionRetracted.getVersionAttributes();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> executionRetracted.setVersionAttributes(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("fpmlVersion is required");
        assertThat(executionRetracted.getVersionAttributes()).isSameAs(before);
    }

    @Test
    void shouldRejectANullHeaderInTheSetterAndKeepThePreviousOne() {
        ExecutionRetracted executionRetracted = new ExecutionRetracted(SampleValues.versionAttributes(), SampleValues.requestMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), SampleValues.onBehalfOf(), SampleValues.originatingEvent(), SampleValues.trade(), List.of(SampleValues.party()), List.of(SampleValues.account()));
        RequestMessageHeader before = executionRetracted.getHeader();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> executionRetracted.setHeader(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("header is required");
        assertThat(executionRetracted.getHeader()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheValidations() {
        ExecutionRetracted executionRetracted = new ExecutionRetracted(SampleValues.versionAttributes(), SampleValues.requestMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), SampleValues.onBehalfOf(), SampleValues.originatingEvent(), SampleValues.trade(), List.of(SampleValues.party()), List.of(SampleValues.account()));

        executionRetracted.setValidations(null);

        assertThat(executionRetracted.getValidations()).isEmpty();
    }

    @Test
    void shouldRemoveTheParentCorrelationId() {
        ExecutionRetracted executionRetracted = new ExecutionRetracted(SampleValues.versionAttributes(), SampleValues.requestMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), SampleValues.onBehalfOf(), SampleValues.originatingEvent(), SampleValues.trade(), List.of(SampleValues.party()), List.of(SampleValues.account()));

        executionRetracted.setParentCorrelationId(null);

        assertThat(executionRetracted.getParentCorrelationId()).isNull();
    }

    @Test
    void shouldRemoveTheCorrelationId() {
        ExecutionRetracted executionRetracted = new ExecutionRetracted(SampleValues.versionAttributes(), SampleValues.requestMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), SampleValues.onBehalfOf(), SampleValues.originatingEvent(), SampleValues.trade(), List.of(SampleValues.party()), List.of(SampleValues.account()));

        executionRetracted.setCorrelationId(null);

        assertThat(executionRetracted.getCorrelationId()).isNull();
    }

    @Test
    void shouldRemoveTheSequenceNumber() {
        ExecutionRetracted executionRetracted = new ExecutionRetracted(SampleValues.versionAttributes(), SampleValues.requestMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), SampleValues.onBehalfOf(), SampleValues.originatingEvent(), SampleValues.trade(), List.of(SampleValues.party()), List.of(SampleValues.account()));

        executionRetracted.setSequenceNumber(null);

        assertThat(executionRetracted.getSequenceNumber()).isNull();
    }

    @Test
    void shouldRemoveTheOnBehalfOf() {
        ExecutionRetracted executionRetracted = new ExecutionRetracted(SampleValues.versionAttributes(), SampleValues.requestMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), SampleValues.onBehalfOf(), SampleValues.originatingEvent(), SampleValues.trade(), List.of(SampleValues.party()), List.of(SampleValues.account()));

        executionRetracted.setOnBehalfOf(null);

        assertThat(executionRetracted.getOnBehalfOf()).isNull();
    }

    @Test
    void shouldRemoveTheOriginatingEvent() {
        ExecutionRetracted executionRetracted = new ExecutionRetracted(SampleValues.versionAttributes(), SampleValues.requestMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), SampleValues.onBehalfOf(), SampleValues.originatingEvent(), SampleValues.trade(), List.of(SampleValues.party()), List.of(SampleValues.account()));

        executionRetracted.setOriginatingEvent(null);

        assertThat(executionRetracted.getOriginatingEvent()).isNull();
    }

    @Test
    void shouldRemoveTheTrade() {
        ExecutionRetracted executionRetracted = new ExecutionRetracted(SampleValues.versionAttributes(), SampleValues.requestMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), SampleValues.onBehalfOf(), SampleValues.originatingEvent(), SampleValues.trade(), List.of(SampleValues.party()), List.of(SampleValues.account()));

        executionRetracted.setTrade(null);

        assertThat(executionRetracted.getTrade()).isNull();
    }

    @Test
    void shouldRemoveTheParties() {
        ExecutionRetracted executionRetracted = new ExecutionRetracted(SampleValues.versionAttributes(), SampleValues.requestMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), SampleValues.onBehalfOf(), SampleValues.originatingEvent(), SampleValues.trade(), List.of(SampleValues.party()), List.of(SampleValues.account()));

        executionRetracted.setParties(null);

        assertThat(executionRetracted.getParties()).isEmpty();
    }

    @Test
    void shouldRemoveTheAccounts() {
        ExecutionRetracted executionRetracted = new ExecutionRetracted(SampleValues.versionAttributes(), SampleValues.requestMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), SampleValues.onBehalfOf(), SampleValues.originatingEvent(), SampleValues.trade(), List.of(SampleValues.party()), List.of(SampleValues.account()));

        executionRetracted.setAccounts(null);

        assertThat(executionRetracted.getAccounts()).isEmpty();
    }

    @Test
    void shouldCopyTheValidations() {
        List<Validation> source = new ArrayList<>(List.of(SampleValues.validation()));
        ExecutionRetracted executionRetracted = new ExecutionRetracted(SampleValues.versionAttributes(), SampleValues.requestMessageHeader(), source, SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), SampleValues.onBehalfOf(), SampleValues.originatingEvent(), SampleValues.trade(), List.of(SampleValues.party()), List.of(SampleValues.account()));
        source.add(SampleValues.validation());

        assertThat(executionRetracted.getValidations()).hasSize(1);
        assertThatThrownBy(() -> executionRetracted.getValidations().add(SampleValues.validation()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldCopyTheParties() {
        List<Party> source = new ArrayList<>(List.of(SampleValues.party()));
        ExecutionRetracted executionRetracted = new ExecutionRetracted(SampleValues.versionAttributes(), SampleValues.requestMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), SampleValues.onBehalfOf(), SampleValues.originatingEvent(), SampleValues.trade(), source, List.of(SampleValues.account()));
        source.add(SampleValues.party());

        assertThat(executionRetracted.getParties()).hasSize(1);
        assertThatThrownBy(() -> executionRetracted.getParties().add(SampleValues.party()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldCopyTheAccounts() {
        List<Account> source = new ArrayList<>(List.of(SampleValues.account()));
        ExecutionRetracted executionRetracted = new ExecutionRetracted(SampleValues.versionAttributes(), SampleValues.requestMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), SampleValues.onBehalfOf(), SampleValues.originatingEvent(), SampleValues.trade(), List.of(SampleValues.party()), source);
        source.add(SampleValues.account());

        assertThat(executionRetracted.getAccounts()).hasSize(1);
        assertThatThrownBy(() -> executionRetracted.getAccounts().add(SampleValues.account()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
