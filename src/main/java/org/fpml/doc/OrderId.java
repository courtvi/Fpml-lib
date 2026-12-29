package org.fpml.doc;

import org.fpml.shared.NonEmptyScheme;
import org.fpml.shared.NonEmptyURI;

/**
 * <pre>{@code
 *   <xsd:complexType name="OrderId">
 *       <xsd:simpleContent>
 *           <xsd:extension base="NonEmptyScheme">
 *               <xsd:attribute name="orderIdScheme" type="NonEmptyURI"/>
 *           </xsd:extension>
 *       </xsd:simpleContent>
 *   </xsd:complexType>
 * }</pre>
 * A type that an identifier for an order.
 */
public final class OrderId {
    private NonEmptyScheme value;
    private NonEmptyURI orderIdScheme;

    public OrderId(NonEmptyScheme value, NonEmptyURI orderIdScheme) {
        if (value == null) {
            throw new IllegalArgumentException("orderId value must not be null");
        }
        this.value = value;
        this.orderIdScheme = orderIdScheme;
    }

    public NonEmptyScheme getOrderId() {
        return value;
    }

    public void setOrderId(NonEmptyScheme v) {
        if (v == null) {
            throw new IllegalArgumentException("orderId value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getOrderIdScheme() {
        return orderIdScheme;
    }

    public void setOrderIdScheme(NonEmptyURI v) {
        this.orderIdScheme = v;
    }
}
