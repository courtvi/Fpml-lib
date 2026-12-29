package org.fpml.shared;

import java.net.URI;

/**
 * <pre>{@code
 * <xsd:complexType name="SettlementRateOption">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="settlementRateOptionScheme" type="NonEmptyURI"
 *                      default="http://www.fpml.org/coding-scheme/settlement-rate-option"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * A type defining the settlement rate options through a scheme reflecting the terms of the Annex A to the 1998 FX and
 * Currency Option Definitions.
 */
public final class SettlementRateOption {

    private Scheme value;
    private NonEmptyURI settlementRateOptionScheme;

    public SettlementRateOption(Scheme value) {
        if (value == null) {
            throw new IllegalArgumentException("settlementRateOption value must not be null");
        }
        this.settlementRateOptionScheme =
                new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/settlement-rate-option"));
        this.value = value;
    }

    public SettlementRateOption(Scheme value, NonEmptyURI settlementRateOptionScheme) {
        this(value);
        this.settlementRateOptionScheme = settlementRateOptionScheme;
    }

    public Scheme getSettlementRateOption() {
        return value;
    }

    public void setSettlementRateOption(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("settlementRateOption value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getSettlementRateOptionScheme() {
        return settlementRateOptionScheme;
    }

    public void setSettlementRateOptionScheme(NonEmptyURI v) {
        this.settlementRateOptionScheme = v;
    }
}