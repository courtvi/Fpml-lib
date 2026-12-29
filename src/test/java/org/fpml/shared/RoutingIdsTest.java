package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RoutingIdsTest {

    @Test
    void shouldKeepEveryElement() {
        List<RoutingId> routingIds = List.of(SampleValues.routingId());

        RoutingIds theRoutingIds = new RoutingIds(routingIds);

        assertThat(theRoutingIds.getRoutingIds()).containsExactlyElementsOf(routingIds);
    }

    @Test
    void shouldRejectANullRoutingIds() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new RoutingIds(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one routingId is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        RoutingIds theRoutingIds = new RoutingIds(List.of(SampleValues.routingId()));
        List<RoutingId> newRoutingIds = List.of(SampleValues.routingId());

        theRoutingIds.setRoutingIds(newRoutingIds);
        assertThat(theRoutingIds.getRoutingIds()).containsExactlyElementsOf(newRoutingIds);
    }

    @Test
    void shouldRejectANullRoutingIdsInTheSetterAndKeepThePreviousOne() {
        RoutingIds theRoutingIds = new RoutingIds(List.of(SampleValues.routingId()));
        List<RoutingId> before = theRoutingIds.getRoutingIds();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> theRoutingIds.setRoutingIds(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one routingId is required");
        assertThat(theRoutingIds.getRoutingIds()).isSameAs(before);
    }

    @Test
    void shouldCopyTheRoutingIds() {
        List<RoutingId> source = new ArrayList<>(List.of(SampleValues.routingId()));
        RoutingIds theRoutingIds = new RoutingIds(source);
        source.add(SampleValues.routingId());

        assertThat(theRoutingIds.getRoutingIds()).hasSize(1);
        assertThatThrownBy(() -> theRoutingIds.getRoutingIds().add(SampleValues.routingId()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
