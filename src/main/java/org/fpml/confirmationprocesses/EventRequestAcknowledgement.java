package org.fpml.confirmationprocesses;

import org.fpml.businessevents.TradeReferenceInformation;
import org.fpml.doc.UnprocessedElementWrapper;
import org.fpml.doc.Validation;
import org.fpml.doc.VersionAttributes;
import org.fpml.msg.CorrelationId;
import org.fpml.msg.ResponseMessageHeader;
import org.fpml.shared.Account;
import org.fpml.shared.OnBehalfOf;
import org.fpml.shared.Party;
import org.fpml.xsd.PositiveInteger;

import java.util.List;

/**
 * <pre>{@code
 * <xsd:complexType name="EventRequestAcknowledgement">
 *   <xsd:complexContent>
 *     <xsd:extension base="ResponseMessage">
 *       <xsd:sequence>
 *         <xsd:element name="originalMessage" type="UnprocessedElementWrapper" minOccurs="0"/>
 *         <xsd:group ref="TradeReferenceInformation.model" minOccurs="0"/>
 *         <xsd:group ref="PartiesAndAccounts.model" minOccurs="0"/>
 *       </xsd:sequence>
 *     </xsd:extension>
 *   </xsd:complexContent>
 * </xsd:complexType>
 * }</pre>
 * Defines the structure for a message acknowledging an event request.
 */
public final class EventRequestAcknowledgement {

    private VersionAttributes versionAttributes;
    private ResponseMessageHeader header;
    private List<Validation> validations;
    private CorrelationId parentCorrelationId;
    private CorrelationId correlationId;
    private PositiveInteger sequenceNumber;
    private OnBehalfOf onBehalfOf;
    private UnprocessedElementWrapper originalMessage;
    private TradeReferenceInformation tradeReferenceInformation;
    private List<Party> parties;
    private List<Account> accounts;

    public EventRequestAcknowledgement(
            VersionAttributes versionAttributes,
            ResponseMessageHeader header,
            List<Validation> validations,
            CorrelationId parentCorrelationId,
            CorrelationId correlationId,
            PositiveInteger sequenceNumber,
            OnBehalfOf onBehalfOf,
            UnprocessedElementWrapper originalMessage,
            TradeReferenceInformation tradeReferenceInformation,
            List<Party> parties,
            List<Account> accounts) {
        if (versionAttributes == null) throw new IllegalArgumentException("fpmlVersion is required");
        validations = validations == null ? List.of() : validations;
        parties = parties == null ? List.of() : parties;
        accounts = accounts == null ? List.of() : accounts;
        if (header == null) throw new IllegalArgumentException("header is required");
        if (correlationId == null) throw new IllegalArgumentException("correlationId is required");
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
        this.originalMessage = originalMessage;
        this.tradeReferenceInformation = tradeReferenceInformation;
        this.parties = List.copyOf(parties);
        this.accounts = List.copyOf(accounts);
    }

    public VersionAttributes getVersionAttributes() { return versionAttributes; }

    public void setVersionAttributes(VersionAttributes v) {
        if (v == null) {
            throw new IllegalArgumentException("fpmlVersion is required");
        }
        this.versionAttributes = v;
    }

    public ResponseMessageHeader getHeader() { return header; }

    public void setHeader(ResponseMessageHeader v) {
        if (v == null) {
            throw new IllegalArgumentException("header is required");
        }
        this.header = v;
    }

    /**
     * Element {@code validation}: A list of validation sets the sender asserts the document is valid with respect to.
     *
     * @deprecated group {@code Validation.model}: Replaced by Implementation Specification in msg header
     */
    @Deprecated
    public List<Validation> getValidations() { return validations; }

    /**
     * @deprecated group {@code Validation.model}: Replaced by Implementation Specification in msg header
     */
    @Deprecated
    public void setValidations(List<Validation> v) {
        this.validations = v == null ? List.of() : List.copyOf(v);
    }

    public CorrelationId getParentCorrelationId() { return parentCorrelationId; }

    public void setParentCorrelationId(CorrelationId v) {
        this.parentCorrelationId = v;
    }

    public CorrelationId getCorrelationId() { return correlationId; }

    public void setCorrelationId(CorrelationId v) {
        if (v == null) {
            throw new IllegalArgumentException("correlationId is required");
        }
        this.correlationId = v;
    }

    public PositiveInteger getSequenceNumber() { return sequenceNumber; }

    public void setSequenceNumber(PositiveInteger v) {
        this.sequenceNumber = v;
    }

    public OnBehalfOf getOnBehalfOf() { return onBehalfOf; }

    public void setOnBehalfOf(OnBehalfOf v) {
        this.onBehalfOf = v;
    }

    public UnprocessedElementWrapper getOriginalMessage() { return originalMessage; }

    public void setOriginalMessage(UnprocessedElementWrapper v) {
        this.originalMessage = v;
    }

    public TradeReferenceInformation getTradeReferenceInformation() { return tradeReferenceInformation; }

    public void setTradeReferenceInformation(TradeReferenceInformation v) {
        this.tradeReferenceInformation = v;
    }

    public List<Party> getParties() { return parties; }

    public void setParties(List<Party> v) {
        List<Party> parties = v == null ? List.of() : List.copyOf(v);
        if (parties.isEmpty() && !accounts.isEmpty()) {
            throw new IllegalArgumentException("accounts require at least one party");
        }
        this.parties = parties;
    }

    public List<Account> getAccounts() { return accounts; }

    public void setAccounts(List<Account> v) {
        List<Account> accounts = v == null ? List.of() : List.copyOf(v);
        if (!accounts.isEmpty() && parties.isEmpty()) {
            throw new IllegalArgumentException("accounts require at least one party");
        }
        this.accounts = accounts;
    }
}
