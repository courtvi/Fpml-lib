package org.fpml.doc;

import org.fpml.fx.FxSingleLeg;
import org.fpml.shared.PartyReference;
import org.fpml.shared.Payment;
import org.fpml.xsd.Id;

import java.util.List;

/**
 * FpML complexType {@code Trade} (fpml-doc), attribute {@code id}:
 * <pre>
 * tradeHeader, product, otherPartyPayment*, brokerPartyReference*,
 * determiningParty{0,2}, barrierDeterminationAgent?, hedgingParty{0,2}
 * </pre>
 * The abstract element {@code product} is limited to {@code fxSingleLeg}.
 * Not supported: CalculationAgent.model, collateral, documentation, governingLaw, allocations, approvals.
 */
public final class Trade {

    private TradeHeader tradeHeader;
    private FxSingleLeg fxSingleLeg;
    private List<Payment> otherPartyPayments;
    private List<PartyReference> brokerPartyReferences;
    private List<PartyReference> determiningParties;
    private PartyReference barrierDeterminationAgent;
    private List<PartyReference> hedgingParties;
    private Id id;

    public Trade(
            TradeHeader tradeHeader,
            FxSingleLeg fxSingleLeg,
            List<Payment> otherPartyPayments,
            List<PartyReference> brokerPartyReferences,
            List<PartyReference> determiningParties,
            PartyReference barrierDeterminationAgent,
            List<PartyReference> hedgingParties,
            Id id) {
        otherPartyPayments = otherPartyPayments == null ? List.of() : otherPartyPayments;
        brokerPartyReferences = brokerPartyReferences == null ? List.of() : brokerPartyReferences;
        determiningParties = determiningParties == null ? List.of() : determiningParties;
        hedgingParties = hedgingParties == null ? List.of() : hedgingParties;
        if (tradeHeader == null) throw new IllegalArgumentException("tradeHeader is required");
        if (fxSingleLeg == null) throw new IllegalArgumentException("product (fxSingleLeg) is required");
        if (determiningParties.size() > 2) throw new IllegalArgumentException("at most 2 determiningParty");
        if (hedgingParties.size() > 2) throw new IllegalArgumentException("at most 2 hedgingParty");
        this.tradeHeader = tradeHeader;
        this.fxSingleLeg = fxSingleLeg;
        this.otherPartyPayments = List.copyOf(otherPartyPayments);
        this.brokerPartyReferences = List.copyOf(brokerPartyReferences);
        this.determiningParties = List.copyOf(determiningParties);
        this.barrierDeterminationAgent = barrierDeterminationAgent;
        this.hedgingParties = List.copyOf(hedgingParties);
        this.id = id;
    }

    public TradeHeader getTradeHeader() { return tradeHeader; }
    public FxSingleLeg getFxSingleLeg() { return fxSingleLeg; }
    public List<Payment> getOtherPartyPayments() { return otherPartyPayments; }
    public List<PartyReference> getBrokerPartyReferences() { return brokerPartyReferences; }
    public List<PartyReference> getDeterminingParties() { return determiningParties; }
    public PartyReference getBarrierDeterminationAgent() { return barrierDeterminationAgent; }
    public List<PartyReference> getHedgingParties() { return hedgingParties; }
    public Id getId() { return id; }

    public void setTradeHeader(TradeHeader v) {
        if (v == null) {
            throw new IllegalArgumentException("tradeHeader is required");
        }
        this.tradeHeader = v;
    }

    public void setFxSingleLeg(FxSingleLeg v) {
        if (v == null) {
            throw new IllegalArgumentException("product (fxSingleLeg) is required");
        }
        this.fxSingleLeg = v;
    }

    public void setOtherPartyPayments(List<Payment> v) {
        this.otherPartyPayments = v == null ? List.of() : List.copyOf(v);
    }

    public void setBrokerPartyReferences(List<PartyReference> v) {
        this.brokerPartyReferences = v == null ? List.of() : List.copyOf(v);
    }

    public void setDeterminingParties(List<PartyReference> v) {
        this.determiningParties = v == null ? List.of() : List.copyOf(v);
    }

    public void setBarrierDeterminationAgent(PartyReference v) {
        this.barrierDeterminationAgent = v;
    }

    public void setHedgingParties(List<PartyReference> v) {
        this.hedgingParties = v == null ? List.of() : List.copyOf(v);
    }

    public void setId(Id v) {
        this.id = v;
    }

    public static final class Builder {
        private TradeHeader tradeHeader;
        private FxSingleLeg fxSingleLeg;
        private List<Payment> otherPartyPayments = List.of();
        private List<PartyReference> brokerPartyReferences = List.of();
        private List<PartyReference> determiningParties = List.of();
        private PartyReference barrierDeterminationAgent;
        private List<PartyReference> hedgingParties = List.of();
        private Id id;

        public Builder tradeHeader(TradeHeader v) { this.tradeHeader = v; return this; }
        public Builder fxSingleLeg(FxSingleLeg v) { this.fxSingleLeg = v; return this; }
        public Builder otherPartyPayments(List<Payment> v) { this.otherPartyPayments = v == null ? List.of() : v; return this; }
        public Builder brokerPartyReferences(List<PartyReference> v) { this.brokerPartyReferences = v == null ? List.of() : v; return this; }
        public Builder determiningParties(List<PartyReference> v) { this.determiningParties = v == null ? List.of() : v; return this; }
        public Builder barrierDeterminationAgent(PartyReference v) { this.barrierDeterminationAgent = v; return this; }
        public Builder hedgingParties(List<PartyReference> v) { this.hedgingParties = v == null ? List.of() : v; return this; }
        public Builder id(Id v) { this.id = v; return this; }

        public Trade build() {
            return new Trade(
                    tradeHeader,
                    fxSingleLeg,
                    otherPartyPayments,
                    brokerPartyReferences,
                    determiningParties,
                    barrierDeterminationAgent,
                    hedgingParties,
                    id);
        }
    }
}
