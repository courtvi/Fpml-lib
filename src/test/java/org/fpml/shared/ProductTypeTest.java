package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ProductTypeTest {

    @Test
    void shouldKeepEveryElement() {
        NonEmptyLongScheme value = SampleValues.nonEmptyLongScheme();
        NonEmptyURI productTypeScheme = SampleValues.uri();

        ProductType productType = new ProductType(value, productTypeScheme);

        assertThat(productType.getProductType()).isSameAs(value);
        assertThat(productType.getProductTypeScheme()).isSameAs(productTypeScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        ProductType productType = new ProductType(SampleValues.nonEmptyLongScheme(), null);

        assertThat(productType.getProductTypeScheme()).isNull();
    }

    @Test
    void shouldRejectANullProductType() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ProductType(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("productType value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        ProductType productType = new ProductType(SampleValues.nonEmptyLongScheme(), SampleValues.uri());
        NonEmptyLongScheme newValue = SampleValues.nonEmptyLongScheme();
        NonEmptyURI newProductTypeScheme = SampleValues.uri();

        productType.setProductType(newValue);
        assertThat(productType.getProductType()).isSameAs(newValue);
        productType.setProductTypeScheme(newProductTypeScheme);
        assertThat(productType.getProductTypeScheme()).isSameAs(newProductTypeScheme);
    }

    @Test
    void shouldRejectANullProductTypeInTheSetterAndKeepThePreviousOne() {
        ProductType productType = new ProductType(SampleValues.nonEmptyLongScheme(), SampleValues.uri());
        NonEmptyLongScheme before = productType.getProductType();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> productType.setProductType(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("productType value must not be null");
        assertThat(productType.getProductType()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheProductTypeScheme() {
        ProductType productType = new ProductType(SampleValues.nonEmptyLongScheme(), SampleValues.uri());

        productType.setProductTypeScheme(null);

        assertThat(productType.getProductTypeScheme()).isNull();
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        ProductType productType = new ProductType(SampleValues.nonEmptyLongScheme());

        assertThat(productType.getProductTypeScheme().getNonEmptyURI()).isEqualTo(URI.create("http://www.fpml.org/coding-scheme/product-taxonomy"));
    }

    @Test
    void shouldRejectANullProductTypeWithTheShortConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ProductType(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("productType value must not be null");
    }
}
