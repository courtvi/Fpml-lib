package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ProductIdTest {

    @Test
    void shouldKeepEveryElement() {
        NonEmptyLongScheme value = SampleValues.nonEmptyLongScheme();
        NonEmptyURI productIdScheme = SampleValues.uri();

        ProductId productId = new ProductId(value, productIdScheme);

        assertThat(productId.getProductId()).isSameAs(value);
        assertThat(productId.getProductIdScheme()).isSameAs(productIdScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        ProductId productId = new ProductId(SampleValues.nonEmptyLongScheme(), null);

        assertThat(productId.getProductIdScheme()).isNull();
    }

    @Test
    void shouldRejectANullProductId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ProductId(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("productId value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        ProductId productId = new ProductId(SampleValues.nonEmptyLongScheme(), SampleValues.uri());
        NonEmptyLongScheme newValue = SampleValues.nonEmptyLongScheme();
        NonEmptyURI newProductIdScheme = SampleValues.uri();

        productId.setProductId(newValue);
        assertThat(productId.getProductId()).isSameAs(newValue);
        productId.setProductIdScheme(newProductIdScheme);
        assertThat(productId.getProductIdScheme()).isSameAs(newProductIdScheme);
    }

    @Test
    void shouldRejectANullProductIdInTheSetterAndKeepThePreviousOne() {
        ProductId productId = new ProductId(SampleValues.nonEmptyLongScheme(), SampleValues.uri());
        NonEmptyLongScheme before = productId.getProductId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> productId.setProductId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("productId value must not be null");
        assertThat(productId.getProductId()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheProductIdScheme() {
        ProductId productId = new ProductId(SampleValues.nonEmptyLongScheme(), SampleValues.uri());

        productId.setProductIdScheme(null);

        assertThat(productId.getProductIdScheme()).isNull();
    }
}
