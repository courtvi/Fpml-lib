package org.fpml.shared;

import org.fpml.xsd.Id;

import java.util.List;

/**
 * FpML complexType {@code Party} (fpml-shared), first branch of its choice ({@code Party.model}):
 * {@code partyId+, partyName?}, with the required attribute {@code id}.
 * Not supported: PartyInformation.model (classification, creditRating, country...), contactInfo,
 * businessUnit, person, and the party group branch (groupType, partyReference 2..n).
 *
 * <pre>{@code
 * <party id="party1">
 *   <partyId partyIdScheme="http://www.fpml.org/coding-scheme/external/iso17442">BFXS5XCH7N0Y05NIXW11</partyId>
 * </party>
 * }</pre>
 */
public final class Party {

    private Id id;
    private List<PartyId> partyIds;
    private PartyName partyName;

    public Party(Id id, List<PartyId> partyIds, PartyName partyName) {
        partyIds = partyIds == null ? List.of() : partyIds;
        if (id == null) throw new IllegalArgumentException("id is required");
        if (partyIds.isEmpty()) throw new IllegalArgumentException("at least one partyId is required");
        this.id = id;
        this.partyIds = List.copyOf(partyIds);
        this.partyName = partyName;
    }

    public Id getId() { return id; }

    public List<PartyId> getPartyIds() { return partyIds; }

    public PartyName getPartyName() { return partyName; }

    public void setId(Id v) {
        if (v == null) {
            throw new IllegalArgumentException("id is required");
        }
        this.id = v;
    }

    public void setPartyIds(List<PartyId> v) {
        this.partyIds = v == null ? List.of() : List.copyOf(v);
    }

    public void setPartyName(PartyName v) {
        this.partyName = v;
    }

}
