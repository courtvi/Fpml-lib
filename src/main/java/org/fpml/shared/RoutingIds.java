package org.fpml.shared;

import java.util.List;
/**
 * FpML complexType {@code RoutingIds} (fpml-shared): {@code routingId} 1..n (e.g. a BIC).
 */
public final class RoutingIds {

    private List<RoutingId> routingIds;

    public RoutingIds(List<RoutingId> routingIds) {
        if (routingIds == null || routingIds.isEmpty()) {
            throw new IllegalArgumentException("at least one routingId is required");
        }
        this.routingIds = List.copyOf(routingIds);
    }

    public List<RoutingId> getRoutingIds() {
        return routingIds;
    }

    public void setRoutingIds(List<RoutingId> v) {
        this.routingIds = new RoutingIds(v).routingIds;
    }
}
