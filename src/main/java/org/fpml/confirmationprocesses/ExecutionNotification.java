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
 * <pre>{@code
 * <xsd:complexType name="ExecutionNotification">
 *   <xsd:complexContent>
 *     <xsd:extension base="CorrectableRequestMessage">
 *       <xsd:sequence>
 *         <xsd:choice>
 *           <xsd:group ref="TradingEventsBase.model"/>
 *           <xsd:element name="amendment" type="TradeAmendmentContent"/>
 *           <xsd:group ref="OptionsEventsBase.model"/>
 *           <xsd:element ref="additionalEvent"/>
 *         </xsd:choice>
 *         <xsd:group ref="EventValuation.model" minOccurs="0"/>
 *         <xsd:element name="collateralization" type="RegulatoryReportingCollateralization" minOccurs="0" maxOccurs="2"/>
 *         <xsd:group ref="PartiesAndAccounts.model"/>
 *       </xsd:sequence>
 *     </xsd:extension>
 *   </xsd:complexContent>
 * </xsd:complexType>
 * }</pre>
 * A message notifying a party that a trade execution has occurred. (Typically this is sent by an execution
 * platform to a participant.)
 * <p>
 * Library scope: only the {@code originatingEvent?, trade} branch of {@code TradingEventsBase.model} is supported;
 * {@code tradePackage}, {@code amendment}, {@code OptionsEventsBase.model}, {@code additionalEvent},
 * {@code EventValuation.model} and {@code collateralization} are not.
 */
public final class ExecutionNotification {

    private VersionAttributes versionAttributes;
    private RequestMessageHeader header;
    private List<Validation> validations;
    private Boolean isCorrection;
    private CorrelationId parentCorrelationId;
    private CorrelationId correlationId;
    private PositiveInteger sequenceNumber;
    private OnBehalfOf onBehalfOf;
    private OriginatingEvent originatingEvent;
    private Trade trade;
    private List<Party> parties;
    private List<Account> accounts;

    public ExecutionNotification(
            VersionAttributes versionAttributes,
            RequestMessageHeader header,
            List<Validation> validations,
            Boolean isCorrection,
            CorrelationId parentCorrelationId,
            CorrelationId correlationId,
            PositiveInteger sequenceNumber,
            OnBehalfOf onBehalfOf,
            OriginatingEvent originatingEvent,
            Trade trade,
            List<Party> parties,
            List<Account> accounts) {
        if (versionAttributes == null) throw new IllegalArgumentException("fpmlVersion is required");
        if (header == null) throw new IllegalArgumentException("header is required");
        if (isCorrection == null) throw new IllegalArgumentException("isCorrection is required");
        requireCorrelation(parentCorrelationId, correlationId, sequenceNumber);
        if (trade == null) throw new IllegalArgumentException("trade is required");
        if (parties == null || parties.isEmpty()) throw new IllegalArgumentException("at least one party is required");

        this.versionAttributes = versionAttributes;
        this.header = header;
        this.validations = validations == null ? List.of() : List.copyOf(validations);
        this.isCorrection = isCorrection;
        this.parentCorrelationId = parentCorrelationId;
        this.correlationId = correlationId;
        this.sequenceNumber = sequenceNumber;
        this.onBehalfOf = onBehalfOf;
        this.originatingEvent = originatingEvent;
        this.trade = trade;
        this.parties = List.copyOf(parties);
        this.accounts = accounts == null ? List.of() : List.copyOf(accounts);
    }

    private static void requireCorrelation(CorrelationId parentCorrelationId, CorrelationId correlationId,
                                           PositiveInteger sequenceNumber) {
        boolean present = parentCorrelationId != null || correlationId != null || sequenceNumber != null;
        if (present && (correlationId == null || sequenceNumber == null)) {
            throw new IllegalArgumentException("correlationId and sequenceNumber are required together");
        }
    }

    public VersionAttributes getVersionAttributes() {
        return versionAttributes;
    }

    public void setVersionAttributes(VersionAttributes v) {
        if (v == null) {
            throw new IllegalArgumentException("fpmlVersion is required");
        }
        this.versionAttributes = v;
    }

    public RequestMessageHeader getHeader() {
        return header;
    }

    public void setHeader(RequestMessageHeader v) {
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
    public List<Validation> getValidations() {
        return validations;
    }

    /**
     * @deprecated group {@code Validation.model}: Replaced by Implementation Specification in msg header
     */
    @Deprecated
    public void setValidations(List<Validation> v) {
        this.validations = v == null ? List.of() : List.copyOf(v);
    }

    public Boolean getIsCorrection() {
        return isCorrection;
    }

    public void setIsCorrection(Boolean v) {
        if (v == null) {
            throw new IllegalArgumentException("isCorrection is required");
        }
        this.isCorrection = v;
    }

    public CorrelationId getParentCorrelationId() {
        return parentCorrelationId;
    }

    public void setParentCorrelationId(CorrelationId v) {
        requireCorrelation(v, correlationId, sequenceNumber);
        this.parentCorrelationId = v;
    }

    public CorrelationId getCorrelationId() {
        return correlationId;
    }

    public void setCorrelationId(CorrelationId v) {
        requireCorrelation(parentCorrelationId, v, sequenceNumber);
        this.correlationId = v;
    }

    public PositiveInteger getSequenceNumber() {
        return sequenceNumber;
    }

    public void setSequenceNumber(PositiveInteger v) {
        requireCorrelation(parentCorrelationId, correlationId, v);
        this.sequenceNumber = v;
    }

    public OnBehalfOf getOnBehalfOf() {
        return onBehalfOf;
    }

    public void setOnBehalfOf(OnBehalfOf v) {
        this.onBehalfOf = v;
    }

    public OriginatingEvent getOriginatingEvent() {
        return originatingEvent;
    }

    public void setOriginatingEvent(OriginatingEvent v) {
        this.originatingEvent = v;
    }

    public Trade getTrade() {
        return trade;
    }

    public void setTrade(Trade v) {
        if (v == null) {
            throw new IllegalArgumentException("trade is required");
        }
        this.trade = v;
    }

    public List<Party> getParties() {
        return parties;
    }

    public void setParties(List<Party> v) {
        if (v == null || v.isEmpty()) throw new IllegalArgumentException("at least one party is required");
        this.parties = List.copyOf(v);
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<Account> v) {
        this.accounts = v == null ? List.of() : List.copyOf(v);
    }
}
