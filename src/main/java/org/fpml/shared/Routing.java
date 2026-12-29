package org.fpml.shared;
/**
 * FpML complexType {@code Routing} (fpml-shared): the {@code RoutingIdentification.model} choice
 * <pre>
 * routingIds | routingExplicitDetails | routingIdsAndExplicitDetails
 * </pre>
 * Also used by {@code Beneficiary}, {@code CorrespondentInformation} and {@code IntermediaryInformation},
 * whose XML contains the same choice inline.
 */
public final class Routing {

    private RoutingIds routingIds;
    private RoutingExplicitDetails routingExplicitDetails;
    private RoutingIdsAndExplicitDetails routingIdsAndExplicitDetails;

    public Routing(RoutingIds routingIds, RoutingExplicitDetails routingExplicitDetails, RoutingIdsAndExplicitDetails routingIdsAndExplicitDetails) {
        if ((routingIds != null ? 1 : 0) + (routingExplicitDetails != null ? 1 : 0) + (routingIdsAndExplicitDetails != null ? 1 : 0) != 1) {
            throw new IllegalArgumentException("exactly one of routingIds, routingExplicitDetails, routingIdsAndExplicitDetails is required");
        }
        this.routingIds = routingIds;
        this.routingExplicitDetails = routingExplicitDetails;
        this.routingIdsAndExplicitDetails = routingIdsAndExplicitDetails;
    }

    public RoutingIds getRoutingIds() { return routingIds; }

    public RoutingExplicitDetails getRoutingExplicitDetails() { return routingExplicitDetails; }

    public RoutingIdsAndExplicitDetails getRoutingIdsAndExplicitDetails() { return routingIdsAndExplicitDetails; }

    public void setRoutingIds(RoutingIds v) {
        this.routingIds = v;
    }

    public void setRoutingExplicitDetails(RoutingExplicitDetails v) {
        this.routingExplicitDetails = v;
    }

    public void setRoutingIdsAndExplicitDetails(RoutingIdsAndExplicitDetails v) {
        this.routingIdsAndExplicitDetails = v;
    }

}
