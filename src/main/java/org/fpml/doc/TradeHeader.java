package org.fpml.doc;

import org.fpml.shared.IdentifiedDate;

import java.util.List;

/**
 * FpML complexType {@code TradeHeader} (fpml-doc):
 * {@code partyTradeIdentifier+, partyTradeInformation*, tradeDate, clearedDate?}.
 * Not supported: the GlobalTradeIdentifiers.model branch (UTI/USI), tradeSummary, productSummary, originatingPackage.
 */
public final class TradeHeader {

    private List<PartyTradeIdentifier> partyTradeIdentifiers;
    private List<PartyTradeInformation> partyTradeInformation;
    private IdentifiedDate tradeDate;
    private IdentifiedDate clearedDate;

    public TradeHeader(
            List<PartyTradeIdentifier> partyTradeIdentifiers,
            List<PartyTradeInformation> partyTradeInformation,
            IdentifiedDate tradeDate,
            IdentifiedDate clearedDate) {
        partyTradeIdentifiers = partyTradeIdentifiers == null ? List.of() : partyTradeIdentifiers;
        partyTradeInformation = partyTradeInformation == null ? List.of() : partyTradeInformation;
        if (partyTradeIdentifiers.isEmpty()) {
            throw new IllegalArgumentException("at least one partyTradeIdentifier is required");
        }
        if (tradeDate == null) {
            throw new IllegalArgumentException("tradeDate is required");
        }
        this.partyTradeIdentifiers = List.copyOf(partyTradeIdentifiers);
        this.partyTradeInformation = List.copyOf(partyTradeInformation);
        this.tradeDate = tradeDate;
        this.clearedDate = clearedDate;
    }

    public List<PartyTradeIdentifier> getPartyTradeIdentifiers() { return partyTradeIdentifiers; }

    public List<PartyTradeInformation> getPartyTradeInformation() { return partyTradeInformation; }

    public IdentifiedDate getTradeDate() { return tradeDate; }

    public IdentifiedDate getClearedDate() { return clearedDate; }

    public void setPartyTradeIdentifiers(List<PartyTradeIdentifier> v) {
        this.partyTradeIdentifiers = v == null ? List.of() : List.copyOf(v);
    }

    public void setPartyTradeInformation(List<PartyTradeInformation> v) {
        this.partyTradeInformation = v == null ? List.of() : List.copyOf(v);
    }

    public void setTradeDate(IdentifiedDate v) {
        if (v == null) {
            throw new IllegalArgumentException("tradeDate is required");
        }
        this.tradeDate = v;
    }

    public void setClearedDate(IdentifiedDate v) {
        this.clearedDate = v;
    }

}
