package org.fpml.shared;

/**
 * <pre>{@code
 * <xsd:complexType name="ProductId">
 *   <xsd:simpleContent>
 *     <xsd:extension base="NonEmptyLongScheme">
 *       <xsd:attribute name="productIdScheme" type="NonEmptyURI"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 */
public final class ProductId {

    private NonEmptyLongScheme value;
    private NonEmptyURI productIdScheme;

    public ProductId(NonEmptyLongScheme value, NonEmptyURI productIdScheme) {
        if (value == null) {
            throw new IllegalArgumentException("productId value must not be null");
        }
        this.value = value;
        this.productIdScheme = productIdScheme;
    }

    public NonEmptyLongScheme getProductId() {
        return value;
    }

    public void setProductId(NonEmptyLongScheme v) {
        if (v == null) {
            throw new IllegalArgumentException("productId value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getProductIdScheme() {
        return productIdScheme;
    }

    public void setProductIdScheme(NonEmptyURI v) {
        this.productIdScheme = v;
    }
}