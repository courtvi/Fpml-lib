package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PaymentTypeTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI paymentTypeScheme = SampleValues.uri();

        PaymentType paymentType = new PaymentType(value, paymentTypeScheme);

        assertThat(paymentType.getPaymentType()).isSameAs(value);
        assertThat(paymentType.getPaymentTypeScheme()).isSameAs(paymentTypeScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        PaymentType paymentType = new PaymentType(SampleValues.scheme(), null);

        assertThat(paymentType.getPaymentTypeScheme()).isNull();
    }

    @Test
    void shouldRejectANullPaymentType() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PaymentType(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("paymentType value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        PaymentType paymentType = new PaymentType(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newPaymentTypeScheme = SampleValues.uri();

        paymentType.setPaymentType(newValue);
        assertThat(paymentType.getPaymentType()).isSameAs(newValue);
        paymentType.setPaymentTypeScheme(newPaymentTypeScheme);
        assertThat(paymentType.getPaymentTypeScheme()).isSameAs(newPaymentTypeScheme);
    }

    @Test
    void shouldRejectANullPaymentTypeInTheSetterAndKeepThePreviousOne() {
        PaymentType paymentType = new PaymentType(SampleValues.scheme(), SampleValues.uri());
        Scheme before = paymentType.getPaymentType();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> paymentType.setPaymentType(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("paymentType value must not be null");
        assertThat(paymentType.getPaymentType()).isSameAs(before);
    }

    @Test
    void shouldRemoveThePaymentTypeScheme() {
        PaymentType paymentType = new PaymentType(SampleValues.scheme(), SampleValues.uri());

        paymentType.setPaymentTypeScheme(null);

        assertThat(paymentType.getPaymentTypeScheme()).isNull();
    }
}
