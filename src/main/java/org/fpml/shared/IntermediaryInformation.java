package org.fpml.shared;

import org.fpml.xsd.PositiveInteger;

/**
 * FpML complexType {@code IntermediaryInformation} (fpml-shared):
 * {@code RoutingIdentification.model} choice, then {@code intermediarySequenceNumber} (xsd:positiveInteger)
 * and {@code intermediaryPartyReference?}.
 */
public final class IntermediaryInformation {

    private Routing routing;
    private PositiveInteger intermediarySequenceNumber;
    private PartyReference intermediaryPartyReference;

    public IntermediaryInformation(
            Routing routing,
            PositiveInteger intermediarySequenceNumber,
            PartyReference intermediaryPartyReference) {
        if (routing == null) {
            throw new IllegalArgumentException("routing is required");
        }
        if (intermediarySequenceNumber == null) {
            throw new IllegalArgumentException("intermediarySequenceNumber is required");
        }
        this.routing = routing;
        this.intermediarySequenceNumber = intermediarySequenceNumber;
        this.intermediaryPartyReference = intermediaryPartyReference;
    }

    public Routing getRouting() { return routing; }

    public PositiveInteger getIntermediarySequenceNumber() { return intermediarySequenceNumber; }

    public PartyReference getIntermediaryPartyReference() { return intermediaryPartyReference; }

    public void setRouting(Routing v) {
        if (v == null) {
            throw new IllegalArgumentException("routing is required");
        }
        this.routing = v;
    }

    public void setIntermediarySequenceNumber(PositiveInteger v) {
        if (v == null) {
            throw new IllegalArgumentException("intermediarySequenceNumber is required");
        }
        this.intermediarySequenceNumber = v;
    }

    public void setIntermediaryPartyReference(PartyReference v) {
        this.intermediaryPartyReference = v;
    }

}
