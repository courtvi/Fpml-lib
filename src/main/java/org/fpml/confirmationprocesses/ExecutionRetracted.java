package org.fpml.confirmationprocesses;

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

import java.util.List;

/**
 * FpML complexType {@code ExecutionRetracted} (fpml-confirmation-processes), root element
 * {@code executionRetracted}: withdraws an execution notified by mistake (e.g. by Murex).
 * <pre>
 * &#64;fpmlVersion, &#64;expectedBuild?, &#64;actualBuild?    -- Document, attribute group VersionAttributes.atts
 * header, validation*                                            -- RequestMessage
 * (parentCorrelationId?, correlationId, sequenceNumber)?, onBehalfOf?     -- NonCorrectableRequestMessage
 * (originatingEvent?, trade)?                                    -- TradingEvents.model, trade branch
 * (party+, account*)?                                            -- PartiesAndAccounts.model
 * </pre>
 * No {@code isCorrection}: a retraction cannot be corrected. Not supported: the other branches of the choice
 * (tradePackage, additionalEvent, optionExercise).
 */
public final class ExecutionRetracted {

    private VersionAttributes versionAttributes;
    private RequestMessageHeader header;
    private List<Validation> validations;
    private CorrelationId parentCorrelationId;
    private CorrelationId correlationId;
    private PositiveInteger sequenceNumber;
    private OnBehalfOf onBehalfOf;
    private OriginatingEvent originatingEvent;
    private Trade trade;
    private List<Party> parties;
    private List<Account> accounts;

    public ExecutionRetracted(
            VersionAttributes versionAttributes,
            RequestMessageHeader header,
            List<Validation> validations,
            CorrelationId parentCorrelationId,
            CorrelationId correlationId,
            PositiveInteger sequenceNumber,
            OnBehalfOf onBehalfOf,
            OriginatingEvent originatingEvent,
            Trade trade,
            List<Party> parties,
            List<Account> accounts) {
        if (versionAttributes == null) throw new IllegalArgumentException("fpmlVersion is required");
        validations = validations == null ? List.of() : validations;
        parties = parties == null ? List.of() : parties;
        accounts = accounts == null ? List.of() : accounts;
        if (header == null) throw new IllegalArgumentException("header is required");
        boolean correlation = parentCorrelationId != null || correlationId != null || sequenceNumber != null;
        if (correlation && (correlationId == null || sequenceNumber == null)) {
            throw new IllegalArgumentException("correlationId and sequenceNumber are required together");
        }
        if (originatingEvent != null && trade == null) {
            throw new IllegalArgumentException("originatingEvent requires a trade");
        }
        if (!accounts.isEmpty() && parties.isEmpty()) {
            throw new IllegalArgumentException("accounts require at least one party");
        }

        this.versionAttributes = versionAttributes;
        this.header = header;
        this.validations = List.copyOf(validations);
        this.parentCorrelationId = parentCorrelationId;
        this.correlationId = correlationId;
        this.sequenceNumber = sequenceNumber;
        this.onBehalfOf = onBehalfOf;
        this.originatingEvent = originatingEvent;
        this.trade = trade;
        this.parties = List.copyOf(parties);
        this.accounts = List.copyOf(accounts);
    }

    public VersionAttributes getVersionAttributes() { return versionAttributes; }
    public RequestMessageHeader getHeader() { return header; }
    public List<Validation> getValidations() { return validations; }
    public CorrelationId getParentCorrelationId() { return parentCorrelationId; }
    public CorrelationId getCorrelationId() { return correlationId; }
    public PositiveInteger getSequenceNumber() { return sequenceNumber; }
    public OnBehalfOf getOnBehalfOf() { return onBehalfOf; }
    public OriginatingEvent getOriginatingEvent() { return originatingEvent; }
    public Trade getTrade() { return trade; }
    public List<Party> getParties() { return parties; }
    public List<Account> getAccounts() { return accounts; }

    public void setVersionAttributes(VersionAttributes v) {
        if (v == null) {
            throw new IllegalArgumentException("fpmlVersion is required");
        }
        this.versionAttributes = v;
    }

    public void setHeader(RequestMessageHeader v) {
        if (v == null) {
            throw new IllegalArgumentException("header is required");
        }
        this.header = v;
    }

    public void setValidations(List<Validation> v) {
        this.validations = v == null ? List.of() : List.copyOf(v);
    }

    public void setParentCorrelationId(CorrelationId v) {
        this.parentCorrelationId = v;
    }

    public void setCorrelationId(CorrelationId v) {
        this.correlationId = v;
    }

    public void setSequenceNumber(PositiveInteger v) {
        this.sequenceNumber = v;
    }

    public void setOnBehalfOf(OnBehalfOf v) {
        this.onBehalfOf = v;
    }

    public void setOriginatingEvent(OriginatingEvent v) {
        this.originatingEvent = v;
    }

    public void setTrade(Trade v) {
        this.trade = v;
    }

    public void setParties(List<Party> v) {
        this.parties = v == null ? List.of() : List.copyOf(v);
    }

    public void setAccounts(List<Account> v) {
        this.accounts = v == null ? List.of() : List.copyOf(v);
    }

}
