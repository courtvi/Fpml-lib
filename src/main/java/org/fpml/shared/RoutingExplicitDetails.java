package org.fpml.shared;

import java.util.List;

/**
 * FpML complexType {@code RoutingExplicitDetails} (fpml-shared):
 * {@code routingName, routingAddress?, routingAccountNumber?, routingReferenceText*}.
 */
public final class RoutingExplicitDetails {

    private FpmlString routingName;
    private Address routingAddress;
    private NonEmptyToken routingAccountNumber;
    private List<NonEmptyToken> routingReferenceTexts;

    public RoutingExplicitDetails(
            String routingName,
            Address routingAddress,
            NonEmptyToken routingAccountNumber,
            List<NonEmptyToken> routingReferenceTexts) {

        if (routingName == null) {
            throw new IllegalArgumentException("routingName is required");
        }
        this.routingName = new FpmlString(routingName);
        this.routingAddress = routingAddress;
        this.routingAccountNumber = routingAccountNumber;
        this.routingReferenceTexts = routingReferenceTexts == null ? List.of() : List.copyOf(routingReferenceTexts);
    }

    public FpmlString getRoutingName() { return routingName; }

    public Address getRoutingAddress() { return routingAddress; }

    public NonEmptyToken getRoutingAccountNumber() { return routingAccountNumber; }

    public List<NonEmptyToken> getRoutingReferenceTexts() { return routingReferenceTexts; }

    public void setRoutingName(FpmlString v) {
        if (v == null) {
            throw new IllegalArgumentException("routingName is required");
        }
        this.routingName = v;
    }

    public void setRoutingAddress(Address v) {
        this.routingAddress = v;
    }

    public void setRoutingAccountNumber(NonEmptyToken v) {
        this.routingAccountNumber = v;
    }

    public void setRoutingReferenceTexts(List<NonEmptyToken> v) {
        this.routingReferenceTexts = v == null ? List.of() : List.copyOf(v);
    }
}
