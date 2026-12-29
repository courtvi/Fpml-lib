package org.fpml.shared;

import org.fpml.xsd.Id;

/**
 * <pre>{@code
 * <xsd:complexType name="TradeId">
 *   <xsd:simpleContent>
 *     <xsd:extension base="NonEmptyScheme">
 *       <xsd:attribute name="tradeIdScheme" type="NonEmptyURI" use="required"/>
 *       <xsd:attribute name="id" type="xsd:ID"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * A trade reference identifier allocated by a party. FpML does not define the domain values associated with this
 * element. Note that the domain values for this element are not strictly an enumerated list.
 */
public final class TradeId {

    private NonEmptyScheme value;
    private NonEmptyURI tradeIdScheme;
    private Id id;

    public TradeId(NonEmptyScheme value, NonEmptyURI tradeIdScheme, Id id) {
        if (value == null) {
            throw new IllegalArgumentException("tradeId value must not be null");
        }
        if (tradeIdScheme == null) {
            throw new IllegalArgumentException("tradeIdScheme is required");
        }
        this.value = value;
        this.tradeIdScheme = tradeIdScheme;
        this.id = id;
    }

    public NonEmptyScheme getTradeId() {
        return value;
    }

    public void setTradeId(NonEmptyScheme v) {
        if (v == null) {
            throw new IllegalArgumentException("tradeId value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getTradeIdScheme() {
        return tradeIdScheme;
    }

    public void setTradeIdScheme(NonEmptyURI v) {
        if (v == null) {
            throw new IllegalArgumentException("tradeIdScheme is required");
        }
        this.tradeIdScheme = v;
    }

    public Id getId() {
        return id;
    }

    public void setId(Id v) {
        this.id = v;
    }
}