package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RoutingIdsAndExplicitDetailsTest {

    @Test
    void shouldKeepEveryElement() {
        List<RoutingIds> routingIds = List.of(SampleValues.routingIds());
        RoutingExplicitDetails explicitDetails = SampleValues.routingExplicitDetails();

        RoutingIdsAndExplicitDetails routingIdsAndExplicitDetails = new RoutingIdsAndExplicitDetails(routingIds, explicitDetails);

        assertThat(routingIdsAndExplicitDetails.getRoutingIds()).containsExactlyElementsOf(routingIds);
        assertThat(routingIdsAndExplicitDetails.getExplicitDetails()).isSameAs(explicitDetails);
    }

    @Test
    void shouldRejectANullRoutingIds() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new RoutingIdsAndExplicitDetails(null, SampleValues.routingExplicitDetails()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one routingIds is required");
    }

    @Test
    void shouldRejectANullExplicitDetails() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new RoutingIdsAndExplicitDetails(List.of(SampleValues.routingIds()), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("explicit details (routingName...) are required");
    }

    @Test
    void shouldReplaceEveryElement() {
        RoutingIdsAndExplicitDetails routingIdsAndExplicitDetails = new RoutingIdsAndExplicitDetails(List.of(SampleValues.routingIds()), SampleValues.routingExplicitDetails());
        List<RoutingIds> newRoutingIds = List.of(SampleValues.routingIds());
        RoutingExplicitDetails newExplicitDetails = SampleValues.routingExplicitDetails();

        routingIdsAndExplicitDetails.setRoutingIds(newRoutingIds);
        assertThat(routingIdsAndExplicitDetails.getRoutingIds()).containsExactlyElementsOf(newRoutingIds);
        routingIdsAndExplicitDetails.setExplicitDetails(newExplicitDetails);
        assertThat(routingIdsAndExplicitDetails.getExplicitDetails()).isSameAs(newExplicitDetails);
    }

    @Test
    void shouldRejectANullExplicitDetailsInTheSetterAndKeepThePreviousOne() {
        RoutingIdsAndExplicitDetails routingIdsAndExplicitDetails = new RoutingIdsAndExplicitDetails(List.of(SampleValues.routingIds()), SampleValues.routingExplicitDetails());
        RoutingExplicitDetails before = routingIdsAndExplicitDetails.getExplicitDetails();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> routingIdsAndExplicitDetails.setExplicitDetails(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("explicit details (routingName...) are required");
        assertThat(routingIdsAndExplicitDetails.getExplicitDetails()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheRoutingIds() {
        RoutingIdsAndExplicitDetails routingIdsAndExplicitDetails = new RoutingIdsAndExplicitDetails(List.of(SampleValues.routingIds()), SampleValues.routingExplicitDetails());

        routingIdsAndExplicitDetails.setRoutingIds(null);

        assertThat(routingIdsAndExplicitDetails.getRoutingIds()).isEmpty();
    }

    @Test
    void shouldCopyTheRoutingIds() {
        List<RoutingIds> source = new ArrayList<>(List.of(SampleValues.routingIds()));
        RoutingIdsAndExplicitDetails routingIdsAndExplicitDetails = new RoutingIdsAndExplicitDetails(source, SampleValues.routingExplicitDetails());
        source.add(SampleValues.routingIds());

        assertThat(routingIdsAndExplicitDetails.getRoutingIds()).hasSize(1);
        assertThatThrownBy(() -> routingIdsAndExplicitDetails.getRoutingIds().add(SampleValues.routingIds()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
