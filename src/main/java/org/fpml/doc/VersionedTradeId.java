package org.fpml.doc;

import org.fpml.shared.IdentifiedDate;
import org.fpml.shared.TradeId;
import org.fpml.xsd.NonNegativeInteger;

/**
 * <pre>{@code
 * <xsd:complexType name="VersionedTradeId">
 *   <xsd:sequence>
 *     <xsd:element name="tradeId" type="TradeId"/>
 *     <xsd:group ref="VersionHistory.model"/>
 *   </xsd:sequence>
 * </xsd:complexType>
 * }</pre>
 * Trade Id with Version Support
 */
public final class VersionedTradeId {

    private TradeId tradeId;
    private NonNegativeInteger version;
    private IdentifiedDate effectiveDate;

    public VersionedTradeId(TradeId tradeId, NonNegativeInteger version, IdentifiedDate effectiveDate) {
        if (tradeId == null) {
            throw new IllegalArgumentException("tradeId is required");
        }
        if (version == null) {
            throw new IllegalArgumentException("version is required");
        }
        this.tradeId = tradeId;
        this.version = version;
        this.effectiveDate = effectiveDate;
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

    public NonNegativeInteger getVersion() {
        return version;
    }

    public void setVersion(NonNegativeInteger v) {
        if (v == null) {
            throw new IllegalArgumentException("version is required");
        }
        this.version = v;
    }

    /** Optionally it is possible to specify a version effective date when a versionId is supplied. */
    public IdentifiedDate getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(IdentifiedDate v) {
        this.effectiveDate = v;
    }
}