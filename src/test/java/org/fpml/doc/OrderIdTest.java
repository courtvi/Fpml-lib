package org.fpml.doc;

import org.fpml.shared.NonEmptyScheme;
import org.fpml.shared.NonEmptyURI;

import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OrderIdTest {

    private static final String MESSAGE = "orderId value must not be null";

    private static NonEmptyURI scheme() {
        return new NonEmptyURI(URI.create("http://www.example.com/coding-scheme/order-id"));
    }

    @Test
    void shouldKeepTheValueAndTheScheme() {
        NonEmptyScheme value = new NonEmptyScheme("ORD-123");
        NonEmptyURI scheme = scheme();

        OrderId orderId = new OrderId(value, scheme);

        assertThat(orderId.getOrderId()).isSameAs(value);
        assertThat(orderId.getOrderId().getValue()).isEqualTo("ORD-123");
        assertThat(orderId.getOrderIdScheme()).isSameAs(scheme);
    }

    @Test
    void shouldAcceptNoScheme() {
        OrderId orderId = new OrderId(new NonEmptyScheme("ORD-123"), null);

        assertThat(orderId.getOrderIdScheme()).isNull();
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new OrderId(null, scheme()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
    }

    @Test
    void shouldReplaceTheValue() {
        OrderId orderId = new OrderId(new NonEmptyScheme("ORD-123"), null);
        NonEmptyScheme other = new NonEmptyScheme("ORD-456");

        orderId.setOrderId(other);

        assertThat(orderId.getOrderId()).isSameAs(other);
    }

    @Test
    void shouldRejectANullValueInTheSetterAndKeepThePreviousOne() {
        NonEmptyScheme value = new NonEmptyScheme("ORD-123");
        OrderId orderId = new OrderId(value, null);

        //noinspection DataFlowIssue
        assertThatThrownBy(() -> orderId.setOrderId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
        assertThat(orderId.getOrderId()).isSameAs(value);
    }

    @Test
    void shouldReplaceAndRemoveTheScheme() {
        OrderId orderId = new OrderId(new NonEmptyScheme("ORD-123"), null);
        NonEmptyURI scheme = scheme();

        orderId.setOrderIdScheme(scheme);
        assertThat(orderId.getOrderIdScheme()).isSameAs(scheme);

        orderId.setOrderIdScheme(null);
        assertThat(orderId.getOrderIdScheme()).isNull();
    }
}