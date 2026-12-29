package org.fpml.businessevents;

import org.fpml.doc.PartyTradeIdentifier;
import org.fpml.doc.PartyTradeInformation;
import org.fpml.shared.OriginatingEvent;
import org.fpml.shared.ProductId;
import org.fpml.shared.ProductType;

import java.util.List;

/**
 * <pre>{@code
 * <xsd:complexType name="TradeReferenceInformation">
 * }</pre>
 * Defines a type that allows trade identifiers and/or trade information to be represented for a trade.
 * <p>
 * Content: (originatingEvent | terminatingEvent)?, partyTradeIdentifier+, partyTradeInformation*, productType?, productId?
 */

public final class TradeReferenceInformation {

    private OriginatingEvent originatingEvent;
    private TerminatingEvent terminatingEvent;
    private List<PartyTradeIdentifier> partyTradeIdentifiers;
    private List<PartyTradeInformation> partyTradeInformations;
    private ProductType productType;
    private ProductId productId;

    public TradeReferenceInformation(
        OriginatingEvent originatingEvent,
        TerminatingEvent terminatingEvent,
        List<PartyTradeIdentifier> partyTradeIdentifiers,
        List<PartyTradeInformation> partyTradeInformations,
        ProductType productType,
        ProductId productId) {

        if (originatingEvent != null && terminatingEvent != null) {
            throw new IllegalArgumentException("originatingEvent and terminatingEvent are mutually exclusive");
        }
        if (partyTradeIdentifiers == null || partyTradeIdentifiers.isEmpty()) {
            throw new IllegalArgumentException("at least one partyTradeIdentifier is required");
        }
        this.originatingEvent = originatingEvent;
        this.terminatingEvent = terminatingEvent;
        this.partyTradeIdentifiers = List.copyOf(partyTradeIdentifiers);
        this.partyTradeInformations = partyTradeInformations == null ? List.of() : List.copyOf(partyTradeInformations);
        this.productType = productType;
        this.productId = productId;
    }

    public void setOriginatingEvent(OriginatingEvent v) {
        if (v != null && terminatingEvent != null) {
            throw new IllegalArgumentException("originatingEvent and terminatingEvent are mutually exclusive");
        }
        this.originatingEvent = v;
    }

    public OriginatingEvent getOriginatingEvent() {
        return originatingEvent;
    }

    public void setTerminatingEvent(TerminatingEvent v) {
        if (v != null && originatingEvent != null) {
            throw new IllegalArgumentException("originatingEvent and terminatingEvent are mutually exclusive");
        }
        this.terminatingEvent = v;
    }

    public TerminatingEvent getTerminatingEvent() {
        return terminatingEvent;
    }

    public void setPartyTradeIdentifiers(List<PartyTradeIdentifier> v) {
        if (v == null || v.isEmpty()) {
            throw new IllegalArgumentException("at least one partyTradeIdentifier is required");
        }
        this.partyTradeIdentifiers = List.copyOf(v);
    }

    public List<PartyTradeIdentifier> getPartyTradeIdentifiers() {
        return partyTradeIdentifiers;
    }

    public void setPartyTradeInformations(List<PartyTradeInformation> v) {
        this.partyTradeInformations = v == null ? List.of() : List.copyOf(v);
    }

    public List<PartyTradeInformation> getPartyTradeInformations() {
        return partyTradeInformations;
    }

    public void setProductType(ProductType v) {
        this.productType = v;
    }

    public ProductType getProductType() {
        return productType;
    }

    public void setProductId(ProductId v) {
        this.productId = v;
    }

    public ProductId getProductId() {
        return productId;
    }

}
