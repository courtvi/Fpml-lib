package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.xsd.Href;
import org.fpml.xsd.Id;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PaymentTest {

    @Test
    void shouldKeepEveryElement() {
        PartyReference payerPartyReference = SampleValues.partyReference();
        AccountReference payerAccountReference = SampleValues.accountReference();
        PartyReference receiverPartyReference = SampleValues.partyReference();
        AccountReference receiverAccountReference = SampleValues.accountReference();
        NonNegativeMoney paymentAmount = SampleValues.nonNegativeMoney();
        AdjustableOrAdjustedDate paymentDate = SampleValues.adjustableOrAdjustedDate();
        PaymentType paymentType = SampleValues.paymentType();
        SettlementInformation settlementInformation = SampleValues.settlementInformation();
        BigDecimal discountFactor = new BigDecimal("1.5");
        Money presentValueAmount = SampleValues.money();
        PricingStructureReference pricingStructureReference = SampleValues.pricingStructureReference();
        Id id = SampleValues.id();
        Href href = SampleValues.href();

        Payment payment = new Payment(payerPartyReference, payerAccountReference, receiverPartyReference, receiverAccountReference, paymentAmount, paymentDate, paymentType, settlementInformation, discountFactor, presentValueAmount, pricingStructureReference, id, href);

        assertThat(payment.getPayerPartyReference()).isSameAs(payerPartyReference);
        assertThat(payment.getPayerAccountReference()).isSameAs(payerAccountReference);
        assertThat(payment.getReceiverPartyReference()).isSameAs(receiverPartyReference);
        assertThat(payment.getReceiverAccountReference()).isSameAs(receiverAccountReference);
        assertThat(payment.getPaymentAmount()).isSameAs(paymentAmount);
        assertThat(payment.getPaymentDate()).isSameAs(paymentDate);
        assertThat(payment.getPaymentType()).isSameAs(paymentType);
        assertThat(payment.getSettlementInformation()).isSameAs(settlementInformation);
        assertThat(payment.getDiscountFactor()).isSameAs(discountFactor);
        assertThat(payment.getPresentValueAmount()).isSameAs(presentValueAmount);
        assertThat(payment.getPricingStructureReference()).isSameAs(pricingStructureReference);
        assertThat(payment.getId()).isSameAs(id);
        assertThat(payment.getHref()).isSameAs(href);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        Payment payment = new Payment(SampleValues.partyReference(), null, SampleValues.partyReference(), null, SampleValues.nonNegativeMoney(), null, null, null, null, null, null, null, null);

        assertThat(payment.getPayerAccountReference()).isNull();
        assertThat(payment.getReceiverAccountReference()).isNull();
        assertThat(payment.getPaymentDate()).isNull();
        assertThat(payment.getPaymentType()).isNull();
        assertThat(payment.getSettlementInformation()).isNull();
        assertThat(payment.getDiscountFactor()).isNull();
        assertThat(payment.getPresentValueAmount()).isNull();
        assertThat(payment.getPricingStructureReference()).isNull();
        assertThat(payment.getId()).isNull();
        assertThat(payment.getHref()).isNull();
    }

    @Test
    void shouldRejectANullPayerPartyReference() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Payment(null, SampleValues.accountReference(), SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.nonNegativeMoney(), SampleValues.adjustableOrAdjustedDate(), SampleValues.paymentType(), SampleValues.settlementInformation(), new BigDecimal("1.5"), SampleValues.money(), SampleValues.pricingStructureReference(), SampleValues.id(), SampleValues.href()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("payerPartyReference is required");
    }

    @Test
    void shouldRejectANullReceiverPartyReference() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Payment(SampleValues.partyReference(), SampleValues.accountReference(), null, SampleValues.accountReference(), SampleValues.nonNegativeMoney(), SampleValues.adjustableOrAdjustedDate(), SampleValues.paymentType(), SampleValues.settlementInformation(), new BigDecimal("1.5"), SampleValues.money(), SampleValues.pricingStructureReference(), SampleValues.id(), SampleValues.href()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("receiverPartyReference is required");
    }

    @Test
    void shouldRejectANullPaymentAmount() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Payment(SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.partyReference(), SampleValues.accountReference(), null, SampleValues.adjustableOrAdjustedDate(), SampleValues.paymentType(), SampleValues.settlementInformation(), new BigDecimal("1.5"), SampleValues.money(), SampleValues.pricingStructureReference(), SampleValues.id(), SampleValues.href()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("paymentAmount is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        Payment payment = new Payment(SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.nonNegativeMoney(), SampleValues.adjustableOrAdjustedDate(), SampleValues.paymentType(), SampleValues.settlementInformation(), new BigDecimal("1.5"), SampleValues.money(), SampleValues.pricingStructureReference(), SampleValues.id(), SampleValues.href());
        PartyReference newPayerPartyReference = SampleValues.partyReference();
        AccountReference newPayerAccountReference = SampleValues.accountReference();
        PartyReference newReceiverPartyReference = SampleValues.partyReference();
        AccountReference newReceiverAccountReference = SampleValues.accountReference();
        NonNegativeMoney newPaymentAmount = SampleValues.nonNegativeMoney();
        AdjustableOrAdjustedDate newPaymentDate = SampleValues.adjustableOrAdjustedDate();
        PaymentType newPaymentType = SampleValues.paymentType();
        SettlementInformation newSettlementInformation = SampleValues.settlementInformation();
        BigDecimal newDiscountFactor = new BigDecimal("2.5");
        Money newPresentValueAmount = SampleValues.money();
        PricingStructureReference newPricingStructureReference = SampleValues.pricingStructureReference();
        Id newId = SampleValues.id();
        Href newHref = SampleValues.href();

        payment.setPayerPartyReference(newPayerPartyReference);
        assertThat(payment.getPayerPartyReference()).isSameAs(newPayerPartyReference);
        payment.setPayerAccountReference(newPayerAccountReference);
        assertThat(payment.getPayerAccountReference()).isSameAs(newPayerAccountReference);
        payment.setReceiverPartyReference(newReceiverPartyReference);
        assertThat(payment.getReceiverPartyReference()).isSameAs(newReceiverPartyReference);
        payment.setReceiverAccountReference(newReceiverAccountReference);
        assertThat(payment.getReceiverAccountReference()).isSameAs(newReceiverAccountReference);
        payment.setPaymentAmount(newPaymentAmount);
        assertThat(payment.getPaymentAmount()).isSameAs(newPaymentAmount);
        payment.setPaymentDate(newPaymentDate);
        assertThat(payment.getPaymentDate()).isSameAs(newPaymentDate);
        payment.setPaymentType(newPaymentType);
        assertThat(payment.getPaymentType()).isSameAs(newPaymentType);
        payment.setSettlementInformation(newSettlementInformation);
        assertThat(payment.getSettlementInformation()).isSameAs(newSettlementInformation);
        payment.setDiscountFactor(newDiscountFactor);
        assertThat(payment.getDiscountFactor()).isSameAs(newDiscountFactor);
        payment.setPresentValueAmount(newPresentValueAmount);
        assertThat(payment.getPresentValueAmount()).isSameAs(newPresentValueAmount);
        payment.setPricingStructureReference(newPricingStructureReference);
        assertThat(payment.getPricingStructureReference()).isSameAs(newPricingStructureReference);
        payment.setId(newId);
        assertThat(payment.getId()).isSameAs(newId);
        payment.setHref(newHref);
        assertThat(payment.getHref()).isSameAs(newHref);
    }

    @Test
    void shouldRejectANullPayerPartyReferenceInTheSetterAndKeepThePreviousOne() {
        Payment payment = new Payment(SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.nonNegativeMoney(), SampleValues.adjustableOrAdjustedDate(), SampleValues.paymentType(), SampleValues.settlementInformation(), new BigDecimal("1.5"), SampleValues.money(), SampleValues.pricingStructureReference(), SampleValues.id(), SampleValues.href());
        PartyReference before = payment.getPayerPartyReference();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> payment.setPayerPartyReference(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("payerPartyReference is required");
        assertThat(payment.getPayerPartyReference()).isSameAs(before);
    }

    @Test
    void shouldRejectANullReceiverPartyReferenceInTheSetterAndKeepThePreviousOne() {
        Payment payment = new Payment(SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.nonNegativeMoney(), SampleValues.adjustableOrAdjustedDate(), SampleValues.paymentType(), SampleValues.settlementInformation(), new BigDecimal("1.5"), SampleValues.money(), SampleValues.pricingStructureReference(), SampleValues.id(), SampleValues.href());
        PartyReference before = payment.getReceiverPartyReference();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> payment.setReceiverPartyReference(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("receiverPartyReference is required");
        assertThat(payment.getReceiverPartyReference()).isSameAs(before);
    }

    @Test
    void shouldRejectANullPaymentAmountInTheSetterAndKeepThePreviousOne() {
        Payment payment = new Payment(SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.nonNegativeMoney(), SampleValues.adjustableOrAdjustedDate(), SampleValues.paymentType(), SampleValues.settlementInformation(), new BigDecimal("1.5"), SampleValues.money(), SampleValues.pricingStructureReference(), SampleValues.id(), SampleValues.href());
        NonNegativeMoney before = payment.getPaymentAmount();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> payment.setPaymentAmount(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("paymentAmount is required");
        assertThat(payment.getPaymentAmount()).isSameAs(before);
    }

    @Test
    void shouldRemoveThePayerAccountReference() {
        Payment payment = new Payment(SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.nonNegativeMoney(), SampleValues.adjustableOrAdjustedDate(), SampleValues.paymentType(), SampleValues.settlementInformation(), new BigDecimal("1.5"), SampleValues.money(), SampleValues.pricingStructureReference(), SampleValues.id(), SampleValues.href());

        payment.setPayerAccountReference(null);

        assertThat(payment.getPayerAccountReference()).isNull();
    }

    @Test
    void shouldRemoveTheReceiverAccountReference() {
        Payment payment = new Payment(SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.nonNegativeMoney(), SampleValues.adjustableOrAdjustedDate(), SampleValues.paymentType(), SampleValues.settlementInformation(), new BigDecimal("1.5"), SampleValues.money(), SampleValues.pricingStructureReference(), SampleValues.id(), SampleValues.href());

        payment.setReceiverAccountReference(null);

        assertThat(payment.getReceiverAccountReference()).isNull();
    }

    @Test
    void shouldRemoveThePaymentDate() {
        Payment payment = new Payment(SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.nonNegativeMoney(), SampleValues.adjustableOrAdjustedDate(), SampleValues.paymentType(), SampleValues.settlementInformation(), new BigDecimal("1.5"), SampleValues.money(), SampleValues.pricingStructureReference(), SampleValues.id(), SampleValues.href());

        payment.setPaymentDate(null);

        assertThat(payment.getPaymentDate()).isNull();
    }

    @Test
    void shouldRemoveThePaymentType() {
        Payment payment = new Payment(SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.nonNegativeMoney(), SampleValues.adjustableOrAdjustedDate(), SampleValues.paymentType(), SampleValues.settlementInformation(), new BigDecimal("1.5"), SampleValues.money(), SampleValues.pricingStructureReference(), SampleValues.id(), SampleValues.href());

        payment.setPaymentType(null);

        assertThat(payment.getPaymentType()).isNull();
    }

    @Test
    void shouldRemoveTheSettlementInformation() {
        Payment payment = new Payment(SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.nonNegativeMoney(), SampleValues.adjustableOrAdjustedDate(), SampleValues.paymentType(), SampleValues.settlementInformation(), new BigDecimal("1.5"), SampleValues.money(), SampleValues.pricingStructureReference(), SampleValues.id(), SampleValues.href());

        payment.setSettlementInformation(null);

        assertThat(payment.getSettlementInformation()).isNull();
    }

    @Test
    void shouldRemoveTheDiscountFactor() {
        Payment payment = new Payment(SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.nonNegativeMoney(), SampleValues.adjustableOrAdjustedDate(), SampleValues.paymentType(), SampleValues.settlementInformation(), new BigDecimal("1.5"), SampleValues.money(), SampleValues.pricingStructureReference(), SampleValues.id(), SampleValues.href());

        payment.setDiscountFactor(null);

        assertThat(payment.getDiscountFactor()).isNull();
    }

    @Test
    void shouldRemoveThePresentValueAmount() {
        Payment payment = new Payment(SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.nonNegativeMoney(), SampleValues.adjustableOrAdjustedDate(), SampleValues.paymentType(), SampleValues.settlementInformation(), new BigDecimal("1.5"), SampleValues.money(), SampleValues.pricingStructureReference(), SampleValues.id(), SampleValues.href());

        payment.setPresentValueAmount(null);

        assertThat(payment.getPresentValueAmount()).isNull();
    }

    @Test
    void shouldRemoveThePricingStructureReference() {
        Payment payment = new Payment(SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.nonNegativeMoney(), SampleValues.adjustableOrAdjustedDate(), SampleValues.paymentType(), SampleValues.settlementInformation(), new BigDecimal("1.5"), SampleValues.money(), SampleValues.pricingStructureReference(), SampleValues.id(), SampleValues.href());

        payment.setPricingStructureReference(null);

        assertThat(payment.getPricingStructureReference()).isNull();
    }

    @Test
    void shouldRemoveTheId() {
        Payment payment = new Payment(SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.nonNegativeMoney(), SampleValues.adjustableOrAdjustedDate(), SampleValues.paymentType(), SampleValues.settlementInformation(), new BigDecimal("1.5"), SampleValues.money(), SampleValues.pricingStructureReference(), SampleValues.id(), SampleValues.href());

        payment.setId(null);

        assertThat(payment.getId()).isNull();
    }

    @Test
    void shouldRemoveTheHref() {
        Payment payment = new Payment(SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.partyReference(), SampleValues.accountReference(), SampleValues.nonNegativeMoney(), SampleValues.adjustableOrAdjustedDate(), SampleValues.paymentType(), SampleValues.settlementInformation(), new BigDecimal("1.5"), SampleValues.money(), SampleValues.pricingStructureReference(), SampleValues.id(), SampleValues.href());

        payment.setHref(null);

        assertThat(payment.getHref()).isNull();
    }
}
