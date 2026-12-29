package org.fpml.shared;

/**
 * FpML complexType {@code CorrespondentInformation} (fpml-shared):
 * {@code RoutingIdentification.model} choice, then {@code correspondentPartyReference?}.
 */
public final class CorrespondentInformation {

    private Routing routing;
    private PartyReference correspondentPartyReference;

    public CorrespondentInformation(Routing routing, PartyReference correspondentPartyReference) {
        if (routing == null) {
            throw new IllegalArgumentException("routing is required");
        }
        this.routing = routing;
        this.correspondentPartyReference = correspondentPartyReference;
    }

    public Routing getRouting() { return routing; }

    public PartyReference getCorrespondentPartyReference() { return correspondentPartyReference; }

    public void setRouting(Routing v) {
        if (v == null) {
            throw new IllegalArgumentException("routing is required");
        }
        this.routing = v;
    }

    public void setCorrespondentPartyReference(PartyReference v) {
        this.correspondentPartyReference = v;
    }
}
