package org.fpml.shared;

import java.util.List;
/**
 * FpML complexType {@code RoutingIdsAndExplicitDetails} (fpml-shared):
 * {@code routingIds 1..n} followed by the {@code RoutingExplicitDetails.model} group
 * ({@code routingName, routingAddress?, routingAccountNumber?, routingReferenceText*}).
 */
public final class RoutingIdsAndExplicitDetails {

    private List<RoutingIds> routingIds;
    private RoutingExplicitDetails explicitDetails;

    public RoutingIdsAndExplicitDetails(List<RoutingIds> routingIds, RoutingExplicitDetails explicitDetails) {
        if (routingIds == null || routingIds.isEmpty()) {
            throw new IllegalArgumentException("at least one routingIds is required");
        }
        if (explicitDetails == null) {
            throw new IllegalArgumentException("explicit details (routingName...) are required");
        }
        this.routingIds = List.copyOf(routingIds);
        this.explicitDetails = explicitDetails;
    }

    public List<RoutingIds> getRoutingIds() { return routingIds; }

    public RoutingExplicitDetails getExplicitDetails() { return explicitDetails; }

    public void setRoutingIds(List<RoutingIds> v) {
        this.routingIds = v == null ? List.of() : List.copyOf(v);
    }

    public void setExplicitDetails(RoutingExplicitDetails v) {
        if (v == null) {
            throw new IllegalArgumentException("explicit details (routingName...) are required");
        }
        this.explicitDetails = v;
    }
}
