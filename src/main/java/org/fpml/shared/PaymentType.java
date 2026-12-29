package org.fpml.shared;

/**
 * <pre>{@code
 * <xsd:complexType name="PaymentType">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="paymentTypeScheme" type="NonEmptyURI"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 */
public final class PaymentType {

    private Scheme value;
    private NonEmptyURI paymentTypeScheme;

    public PaymentType(Scheme value, NonEmptyURI paymentTypeScheme) {
        if (value == null) {
            throw new IllegalArgumentException("paymentType value must not be null");
        }
        this.value = value;
        this.paymentTypeScheme = paymentTypeScheme;
    }

    public Scheme getPaymentType() {
        return value;
    }

    public void setPaymentType(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("paymentType value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getPaymentTypeScheme() {
        return paymentTypeScheme;
    }

    public void setPaymentTypeScheme(NonEmptyURI v) {
        this.paymentTypeScheme = v;
    }
}