package org.fpml.doc;

import org.fpml.shared.AccountReference;
import org.fpml.shared.IssuerId;
import org.fpml.shared.PartyReference;
import org.fpml.shared.TradeId;
import org.fpml.xsd.Id;

import java.util.List;

/**
 * <pre>{@code
 * <xsd:complexType name="TradeIdentifier">
 *   <xsd:sequence>
 *     <xsd:choice>
 *       <xsd:group ref="IssuerTradeId.model"/>
 *       <xsd:sequence>
 *         <xsd:group ref="PartyAndAccountReferences.model"/>
 *         <xsd:choice maxOccurs="unbounded">
 *           <xsd:element name="tradeId" type="TradeId"/>
 *           <xsd:element name="versionedTradeId" type="VersionedTradeId"/>
 *         </xsd:choice>
 *       </xsd:sequence>
 *     </xsd:choice>
 *   </xsd:sequence>
 *   <xsd:attribute name="id" type="xsd:ID"/>
 * </xsd:complexType>
 * }</pre>
 * A type defining a trade identifier issued by the indicated party.
 */
public final class TradeIdentifier {

    private IssuerId issuer;
    private TradeId tradeId;
    private PartyReference partyReference;
    private AccountReference accountReference;
    private List<TradeId> tradeIds;
    private List<VersionedTradeId> versionedTradeIds;
    private Id id;

    public TradeIdentifier(IssuerId issuer, TradeId tradeId, Id id) {
        check(issuer, tradeId, null, null, List.of(), List.of());
        this.issuer = issuer;
        this.tradeId = tradeId;
        this.tradeIds = List.of();
        this.versionedTradeIds = List.of();
        this.id = id;
    }

    public TradeIdentifier(PartyReference partyReference, AccountReference accountReference,
                           List<TradeId> tradeIds, List<VersionedTradeId> versionedTradeIds, Id id) {
        List<TradeId> t = copy(tradeIds);
        List<VersionedTradeId> v = copy(versionedTradeIds);
        check(null, null, partyReference, accountReference, t, v);
        this.partyReference = partyReference;
        this.accountReference = accountReference;
        this.tradeIds = t;
        this.versionedTradeIds = v;
        this.id = id;
    }

    private static <T> List<T> copy(List<T> list) {
        return list == null ? List.of() : List.copyOf(list);
    }

    private static void check(IssuerId issuer, TradeId tradeId, PartyReference partyReference,
                              AccountReference accountReference, List<TradeId> tradeIds,
                              List<VersionedTradeId> versionedTradeIds) {
        boolean issuerBranch = issuer != null || tradeId != null;
        boolean partyBranch = partyReference != null || accountReference != null
                || !tradeIds.isEmpty() || !versionedTradeIds.isEmpty();
        if (issuerBranch == partyBranch) {
            throw new IllegalArgumentException("exactly one of issuer/tradeId or partyReference/tradeIds is required");
        }
        if (issuerBranch) {
            if (issuer == null) throw new IllegalArgumentException("issuer is required");
            if (tradeId == null) throw new IllegalArgumentException("tradeId is required");
        } else {
            if (partyReference == null) throw new IllegalArgumentException("partyReference is required");
            if (tradeIds.isEmpty() && versionedTradeIds.isEmpty()) {
                throw new IllegalArgumentException("at least one tradeId or versionedTradeId is required");
            }
        }
    }

    public IssuerId getIssuer() {
        return issuer;
    }

    public void setIssuer(IssuerId v) {
        check(v, tradeId, partyReference, accountReference, tradeIds, versionedTradeIds);
        this.issuer = v;
    }

    public TradeId getTradeId() {
        return tradeId;
    }

    public void setTradeId(TradeId v) {
        check(issuer, v, partyReference, accountReference, tradeIds, versionedTradeIds);
        this.tradeId = v;
    }

    public PartyReference getPartyReference() {
        return partyReference;
    }

    public void setPartyReference(PartyReference v) {
        check(issuer, tradeId, v, accountReference, tradeIds, versionedTradeIds);
        this.partyReference = v;
    }

    public AccountReference getAccountReference() {
        return accountReference;
    }

    public void setAccountReference(AccountReference v) {
        check(issuer, tradeId, partyReference, v, tradeIds, versionedTradeIds);
        this.accountReference = v;
    }

    public List<TradeId> getTradeIds() {
        return tradeIds;
    }

    public void setTradeIds(List<TradeId> v) {
        List<TradeId> t = copy(v);
        check(issuer, tradeId, partyReference, accountReference, t, versionedTradeIds);
        this.tradeIds = t;
    }

    public List<VersionedTradeId> getVersionedTradeIds() {
        return versionedTradeIds;
    }

    public void setVersionedTradeIds(List<VersionedTradeId> v) {
        List<VersionedTradeId> t = copy(v);
        check(issuer, tradeId, partyReference, accountReference, tradeIds, t);
        this.versionedTradeIds = t;
    }

    public Id getId() {
        return id;
    }

    public void setId(Id v) {
        this.id = v;
    }
}