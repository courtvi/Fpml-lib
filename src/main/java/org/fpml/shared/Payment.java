package org.fpml.shared;

import org.fpml.xsd.Href;
import org.fpml.xsd.Id;

import java.math.BigDecimal;

/**
 * FpML complexType {@code Payment} (fpml-shared), used by {@code exchangedCurrency1} / {@code exchangedCurrency2}:
 * <pre>
 * payerPartyReference, payerAccountReference?, receiverPartyReference, receiverAccountReference?,
 * paymentAmount, paymentDate?, paymentType?, settlementInformation?,
 * discountFactor?, presentValueAmount?, pricingStructureReference?
 * </pre>
 * Attributes {@code id} and {@code href} (optional, xsd:IDREF).
 *
 * <pre>{@code
 * <exchangedCurrency1>
 *   <payerPartyReference href="party2"/>
 *   <receiverPartyReference href="party1"/>
 *   <paymentAmount>...</paymentAmount>
 * </exchangedCurrency1>
 * }</pre>
 */
public final class Payment {

    private PartyReference payerPartyReference;
    private AccountReference payerAccountReference;
    private PartyReference receiverPartyReference;
    private AccountReference receiverAccountReference;
    private NonNegativeMoney paymentAmount;
    private AdjustableOrAdjustedDate paymentDate;
    private PaymentType paymentType;
    private SettlementInformation settlementInformation;
    private BigDecimal discountFactor;
    private Money presentValueAmount;
    private PricingStructureReference pricingStructureReference;
    private Id id;
    private Href href;

    public Payment(
            PartyReference payerPartyReference,
            AccountReference payerAccountReference,
            PartyReference receiverPartyReference,
            AccountReference receiverAccountReference,
            NonNegativeMoney paymentAmount,
            AdjustableOrAdjustedDate paymentDate,
            PaymentType paymentType,
            SettlementInformation settlementInformation,
            BigDecimal discountFactor,
            Money presentValueAmount,
            PricingStructureReference pricingStructureReference,
            Id id,
            Href href) {
        if (payerPartyReference == null) {
            throw new IllegalArgumentException("payerPartyReference is required");
        }
        if (receiverPartyReference == null) {
            throw new IllegalArgumentException("receiverPartyReference is required");
        }
        if (paymentAmount == null) {
            throw new IllegalArgumentException("paymentAmount is required");
        }
        this.payerPartyReference = payerPartyReference;
        this.payerAccountReference = payerAccountReference;
        this.receiverPartyReference = receiverPartyReference;
        this.receiverAccountReference = receiverAccountReference;
        this.paymentAmount = paymentAmount;
        this.paymentDate = paymentDate;
        this.paymentType = paymentType;
        this.settlementInformation = settlementInformation;
        this.discountFactor = discountFactor;
        this.presentValueAmount = presentValueAmount;
        this.pricingStructureReference = pricingStructureReference;
        this.id = id;
        this.href = href;
    }

    public PartyReference getPayerPartyReference() { return payerPartyReference; }

    public AccountReference getPayerAccountReference() { return payerAccountReference; }

    public PartyReference getReceiverPartyReference() { return receiverPartyReference; }

    public AccountReference getReceiverAccountReference() { return receiverAccountReference; }

    public NonNegativeMoney getPaymentAmount() { return paymentAmount; }

    public AdjustableOrAdjustedDate getPaymentDate() { return paymentDate; }

    public PaymentType getPaymentType() { return paymentType; }

    public SettlementInformation getSettlementInformation() { return settlementInformation; }

    public BigDecimal getDiscountFactor() { return discountFactor; }

    public Money getPresentValueAmount() { return presentValueAmount; }

    public PricingStructureReference getPricingStructureReference() { return pricingStructureReference; }

    public Id getId() { return id; }

    public Href getHref() { return href; }

    public void setPayerPartyReference(PartyReference v) {
        if (v == null) {
            throw new IllegalArgumentException("payerPartyReference is required");
        }
        this.payerPartyReference = v;
    }

    public void setPayerAccountReference(AccountReference v) {
        this.payerAccountReference = v;
    }

    public void setReceiverPartyReference(PartyReference v) {
        if (v == null) {
            throw new IllegalArgumentException("receiverPartyReference is required");
        }
        this.receiverPartyReference = v;
    }

    public void setReceiverAccountReference(AccountReference v) {
        this.receiverAccountReference = v;
    }

    public void setPaymentAmount(NonNegativeMoney v) {
        if (v == null) {
            throw new IllegalArgumentException("paymentAmount is required");
        }
        this.paymentAmount = v;
    }

    public void setPaymentDate(AdjustableOrAdjustedDate v) {
        this.paymentDate = v;
    }

    public void setPaymentType(PaymentType v) {
        this.paymentType = v;
    }

    public void setSettlementInformation(SettlementInformation v) {
        this.settlementInformation = v;
    }

    public void setDiscountFactor(BigDecimal v) {
        this.discountFactor = v;
    }

    public void setPresentValueAmount(Money v) {
        this.presentValueAmount = v;
    }

    public void setPricingStructureReference(PricingStructureReference v) {
        this.pricingStructureReference = v;
    }

    public void setId(Id v) {
        this.id = v;
    }

    public void setHref(Href v) {
        this.href = v;
    }

}
