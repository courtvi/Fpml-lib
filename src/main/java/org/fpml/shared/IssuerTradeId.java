package org.fpml.shared;

/**
 * <pre>{@code
 * <xsd:complexType name="IssuerTradeId">
 *   <xsd:sequence>
 *     <xsd:group ref="IssuerTradeId.model"/>
 *   </xsd:sequence>
 * </xsd:complexType>
 * }</pre>
 * A complex type for a two part identifier such as a USI.
 */
public final class IssuerTradeId {

    private IssuerId issuer;
    private TradeId tradeId;

    public IssuerTradeId(IssuerId issuer, TradeId tradeId) {
        if (issuer == null) {
            throw new IllegalArgumentException("issuer is required");
        }
        if (tradeId == null) {
            throw new IllegalArgumentException("tradeId is required");
        }
        this.issuer = issuer;
        this.tradeId = tradeId;
    }

    public IssuerId getIssuer() {
        return issuer;
    }

    public void setIssuer(IssuerId v) {
        if (v == null) {
            throw new IllegalArgumentException("issuer is required");
        }
        this.issuer = v;
    }

    public TradeId getTradeId() {
        return tradeId;
    }

    public void setTradeId(TradeId v) {
        if (v == null) {
            throw new IllegalArgumentException("tradeId is required");
        }
        this.tradeId = v;
    }
}