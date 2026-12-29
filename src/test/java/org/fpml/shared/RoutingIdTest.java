package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RoutingIdTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI routingIdCodeScheme = SampleValues.uri();

        RoutingId routingId = new RoutingId(value, routingIdCodeScheme);

        assertThat(routingId.getRoutingId()).isSameAs(value);
        assertThat(routingId.getRoutingIdCodeScheme()).isSameAs(routingIdCodeScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        RoutingId routingId = new RoutingId(SampleValues.scheme(), null);

        assertThat(routingId.getRoutingIdCodeScheme()).isNull();
    }

    @Test
    void shouldRejectANullRoutingId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new RoutingId(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("routingId value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        RoutingId routingId = new RoutingId(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newRoutingIdCodeScheme = SampleValues.uri();

        routingId.setRoutingId(newValue);
        assertThat(routingId.getRoutingId()).isSameAs(newValue);
        routingId.setRoutingIdCodeScheme(newRoutingIdCodeScheme);
        assertThat(routingId.getRoutingIdCodeScheme()).isSameAs(newRoutingIdCodeScheme);
    }

    @Test
    void shouldRejectANullRoutingIdInTheSetterAndKeepThePreviousOne() {
        RoutingId routingId = new RoutingId(SampleValues.scheme(), SampleValues.uri());
        Scheme before = routingId.getRoutingId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> routingId.setRoutingId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("routingId value must not be null");
        assertThat(routingId.getRoutingId()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheRoutingIdCodeScheme() {
        RoutingId routingId = new RoutingId(SampleValues.scheme(), SampleValues.uri());

        routingId.setRoutingIdCodeScheme(null);

        assertThat(routingId.getRoutingIdCodeScheme()).isNull();
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        RoutingId routingId = new RoutingId(SampleValues.scheme());

        assertThat(routingId.getRoutingIdCodeScheme().getNonEmptyURI()).isEqualTo(URI.create("http://www.fpml.org/coding-scheme/external/iso9362"));
    }

    @Test
    void shouldRejectANullRoutingIdWithTheShortConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new RoutingId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("routingId value must not be null");
    }
}
