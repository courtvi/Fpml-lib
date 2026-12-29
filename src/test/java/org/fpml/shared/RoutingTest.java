package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RoutingTest {

    @Test
    void shouldKeepEveryElement() {
        RoutingIdsAndExplicitDetails routingIdsAndExplicitDetails = SampleValues.routingIdsAndExplicitDetails();

        Routing routing = new Routing(null, null, routingIdsAndExplicitDetails);

        assertThat(routing.getRoutingIdsAndExplicitDetails()).isSameAs(routingIdsAndExplicitDetails);
    }

    @Test
    void shouldRejectANullRoutingIdsAndExplicitDetails() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Routing(null, null, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("exactly one of routingIds, routingExplicitDetails, routingIdsAndExplicitDetails is required");
    }

    @Test
    void shouldRejectRoutingIdsWithTheOtherChoice() {
        assertThatThrownBy(() -> new Routing(SampleValues.routingIds(), null, SampleValues.routingIdsAndExplicitDetails()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("exactly one of routingIds, routingExplicitDetails, routingIdsAndExplicitDetails is required");
    }

    @Test
    void shouldRejectRoutingExplicitDetailsWithTheOtherChoice() {
        assertThatThrownBy(() -> new Routing(null, SampleValues.routingExplicitDetails(), SampleValues.routingIdsAndExplicitDetails()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("exactly one of routingIds, routingExplicitDetails, routingIdsAndExplicitDetails is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        Routing routing = new Routing(null, null, SampleValues.routingIdsAndExplicitDetails());
        RoutingIdsAndExplicitDetails newRoutingIdsAndExplicitDetails = SampleValues.routingIdsAndExplicitDetails();

        routing.setRoutingIdsAndExplicitDetails(newRoutingIdsAndExplicitDetails);
        assertThat(routing.getRoutingIdsAndExplicitDetails()).isSameAs(newRoutingIdsAndExplicitDetails);
    }

    @Test
    void shouldRemoveTheRoutingIdsAndExplicitDetails() {
        Routing routing = new Routing(null, null, SampleValues.routingIdsAndExplicitDetails());

        routing.setRoutingIdsAndExplicitDetails(null);

        assertThat(routing.getRoutingIdsAndExplicitDetails()).isNull();
    }
}
