package org.fpml.doc;

import org.fpml.shared.AccountReference;
import org.fpml.shared.IssuerId;
import org.fpml.shared.PartyReference;
import org.fpml.shared.TradeId;
import org.fpml.xsd.Id;

import java.util.List;

/**
 * FpML complexType {@code PartyTradeIdentifier} (fpml-doc): extension of {@code TradeIdentifier}
 * <pre>
 * ((issuer, tradeId) | (partyReference, accountReference?, tradeId+)),   -- TradeIdentifier
 * linkId*
 * </pre>
 * Attribute {@code id}. Not supported: versionedTradeId, allocationTradeId, resultingTradeId, blockTradeId,
 * originatingTradeId, productComponentIdentifier, linkedTrade.
 *
 * <pre>{@code
 * <partyTradeIdentifier>
 *   <partyReference href="party1"/>
 *   <tradeId tradeIdScheme="http://www.abn-amro.com/fx/trade-id">ABN1234</tradeId>
 * </partyTradeIdentifier>
 * }</pre>
 */
public final class PartyTradeIdentifier {

    private IssuerId issuer;
    private PartyReference partyReference;
    private AccountReference accountReference;
    private List<TradeId> tradeIds;
    private List<LinkId> linkIds;
    private Id id;

    public PartyTradeIdentifier(
            IssuerId issuer,
            PartyReference partyReference,
            AccountReference accountReference,
            List<TradeId> tradeIds,
            List<LinkId> linkIds,
            Id id) {
        tradeIds = tradeIds == null ? List.of() : tradeIds;
        linkIds = linkIds == null ? List.of() : linkIds;
        if (tradeIds.isEmpty()) {
            throw new IllegalArgumentException("at least one tradeId is required");
        }
        if (issuer != null) {
            if (partyReference != null || accountReference != null) {
                throw new IllegalArgumentException("issuer and partyReference/accountReference are mutually exclusive");
            }
            if (tradeIds.size() > 1) {
                throw new IllegalArgumentException("issuer allows a single tradeId");
            }
        } else if (partyReference == null) {
            throw new IllegalArgumentException("issuer or partyReference is required");
        }
        this.issuer = issuer;
        this.partyReference = partyReference;
        this.accountReference = accountReference;
        this.tradeIds = List.copyOf(tradeIds);
        this.linkIds = List.copyOf(linkIds);
        this.id = id;
    }

    public IssuerId getIssuer() { return issuer; }

    public PartyReference getPartyReference() { return partyReference; }

    public AccountReference getAccountReference() { return accountReference; }

    public List<TradeId> getTradeIds() { return tradeIds; }

    public List<LinkId> getLinkIds() { return linkIds; }

    public Id getId() { return id; }

    public void setIssuer(IssuerId v) {
        this.issuer = v;
    }

    public void setPartyReference(PartyReference v) {
        if (v == null) {
            throw new IllegalArgumentException("issuer or partyReference is required");
        }
        this.partyReference = v;
    }

    public void setAccountReference(AccountReference v) {
        this.accountReference = v;
    }

    public void setTradeIds(List<TradeId> v) {
        this.tradeIds = v == null ? List.of() : List.copyOf(v);
    }

    public void setLinkIds(List<LinkId> v) {
        this.linkIds = v == null ? List.of() : List.copyOf(v);
    }

    public void setId(Id v) {
        this.id = v;
    }
}
