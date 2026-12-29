package org.fpml.doc;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OrderIdentifierTest {

    @Test
    void shouldKeepEveryElement() {
        OrderId orderId = SampleValues.orderId();

        OrderIdentifier orderIdentifier = new OrderIdentifier(orderId);

        assertThat(orderIdentifier.getOrderId()).isSameAs(orderId);
    }

    @Test
    void shouldRejectANullOrderId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new OrderIdentifier(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("orderId is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        OrderIdentifier orderIdentifier = new OrderIdentifier(SampleValues.orderId());
        OrderId newOrderId = SampleValues.orderId();

        orderIdentifier.setOrderId(newOrderId);
        assertThat(orderIdentifier.getOrderId()).isSameAs(newOrderId);
    }

    @Test
    void shouldRejectANullOrderIdInTheSetterAndKeepThePreviousOne() {
        OrderIdentifier orderIdentifier = new OrderIdentifier(SampleValues.orderId());
        OrderId before = orderIdentifier.getOrderId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> orderIdentifier.setOrderId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("orderId is required");
        assertThat(orderIdentifier.getOrderId()).isSameAs(before);
    }
}
