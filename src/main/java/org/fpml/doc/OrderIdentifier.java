package org.fpml.doc;

/**
 * <pre>{@code
 * <xsd:complexType name="OrderIdentifier">
 *   <xsd:sequence>
 *     <xsd:element name="orderId" type="OrderId"/>
 *   </xsd:sequence>
 * </xsd:complexType>
 * }</pre>
 * A type that an order's identifier(s).
 */
public final class OrderIdentifier {

    private OrderId orderId;

    public OrderIdentifier(OrderId orderId) {
        if (orderId == null) {
            throw new IllegalArgumentException("orderId is required");
        }
        this.orderId = orderId;
    }

    public OrderId getOrderId() {
        return orderId;
    }

    public void setOrderId(OrderId v) {
        if (v == null) {
            throw new IllegalArgumentException("orderId is required");
        }
        this.orderId = v;
    }
}