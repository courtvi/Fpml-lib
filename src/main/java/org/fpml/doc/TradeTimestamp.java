package org.fpml.doc;

import org.fpml.xsd.XsdDateTime;

/**
 * <pre>{@code
 * <xsd:complexType name="TradeTimestamp">
 *   <xsd:sequence>
 *     <xsd:element name="type" type="TimestampTypeScheme"/>
 *     <xsd:element name="value" type="xsd:dateTime"/>
 *   </xsd:sequence>
 * </xsd:complexType>
 * }</pre>
 * A generic trade timestamp
 */
public final class TradeTimestamp {

    private TimestampTypeScheme type;
    private XsdDateTime value;

    public TradeTimestamp(TimestampTypeScheme type, XsdDateTime value) {
        if (type == null) {
            throw new IllegalArgumentException("type is required");
        }
        if (value == null) {
            throw new IllegalArgumentException("value is required");
        }
        this.type = type;
        this.value = value;
    }

    public TimestampTypeScheme getType() {
        return type;
    }

    public void setType(TimestampTypeScheme v) {
        if (v == null) {
            throw new IllegalArgumentException("type is required");
        }
        this.type = v;
    }

    public XsdDateTime getValue() {
        return value;
    }

    public void setValue(XsdDateTime v) {
        if (v == null) {
            throw new IllegalArgumentException("value is required");
        }
        this.value = v;
    }
}