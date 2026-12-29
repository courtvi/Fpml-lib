package org.fpml.shared;

import java.net.URI;

/**
 * <pre>{@code
 * <xsd:complexType name="ProductType">
 *   <xsd:simpleContent>
 *     <xsd:extension base="NonEmptyLongScheme">
 *       <xsd:attribute name="productTypeScheme" type="NonEmptyURI"
 *                      default="http://www.fpml.org/coding-scheme/product-taxonomy"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 */
public final class ProductType {

    private NonEmptyLongScheme value;
    private NonEmptyURI productTypeScheme;

    public ProductType(NonEmptyLongScheme value) {
        if (value == null) {
            throw new IllegalArgumentException("productType value must not be null");
        }
        this.productTypeScheme = new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/product-taxonomy"));
        this.value = value;
    }

    public ProductType(NonEmptyLongScheme value, NonEmptyURI productTypeScheme) {
        this(value);
        this.productTypeScheme = productTypeScheme;
    }

    public NonEmptyLongScheme getProductType() {
        return value;
    }

    public void setProductType(NonEmptyLongScheme v) {
        if (v == null) {
            throw new IllegalArgumentException("productType value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getProductTypeScheme() {
        return productTypeScheme;
    }

    public void setProductTypeScheme(NonEmptyURI v) {
        this.productTypeScheme = v;
    }
}