package org.fpml.shared;

/**
 * FpML complexType {@code Beneficiary} (fpml-shared):
 * {@code RoutingIdentification.model} choice, then {@code beneficiaryPartyReference?}.
 */
public final class Beneficiary {

    private Routing routing;
    private PartyReference beneficiaryPartyReference;

    public Beneficiary(Routing routing, PartyReference beneficiaryPartyReference) {
        if (routing == null) {
            throw new IllegalArgumentException("routing is required");
        }
        this.routing = routing;
        this.beneficiaryPartyReference = beneficiaryPartyReference;
    }

    public Routing getRouting() { return routing; }

    public PartyReference getBeneficiaryPartyReference() { return beneficiaryPartyReference; }

    public void setRouting(Routing v) {
        if (v == null) {
            throw new IllegalArgumentException("routing is required");
        }
        this.routing = v;
    }

    public void setBeneficiaryPartyReference(PartyReference v) {
        this.beneficiaryPartyReference = v;
    }
}
