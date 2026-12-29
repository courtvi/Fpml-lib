package org.fpml.businessevents;

import org.fpml.doc.OrderIdentifier;
import org.fpml.doc.PackageInformation;
import org.fpml.doc.PackageType;
import org.fpml.shared.IssuerTradeId;
import org.fpml.shared.OriginatingEvent;
import org.fpml.shared.PositiveDecimal;

import java.util.List;

/**
 * <pre>{@code
 * <xsd:complexType name="PackageHeader">
 *   <xsd:sequence>
 *     <xsd:element name="packageIdentifier" type="IssuerTradeId" minOccurs="0"/>
 *     <xsd:element name="orderIdentifier" type="OrderIdentifier" minOccurs="0"/>
 *     <xsd:element name="packageType" type="PackageType" minOccurs="0" maxOccurs="unbounded"/>
 *     <xsd:element name="size" type="PositiveDecimal" minOccurs="0"/>
 *     <xsd:element name="originatingEvent" type="OriginatingEvent" minOccurs="0"/>
 *     <xsd:element name="packageInformation" type="PackageInformation" minOccurs="0"/>
 *   </xsd:sequence>
 * </xsd:complexType>
 * }</pre>
 * Identifying information for a tradePackage (a bundle of trades).
 */
public final class PackageHeader {

    private IssuerTradeId packageIdentifier;
    private OrderIdentifier orderIdentifier;
    private List<PackageType> packageTypes;
    private PositiveDecimal size;
    private OriginatingEvent originatingEvent;
    private PackageInformation packageInformation;

    public PackageHeader(
            IssuerTradeId packageIdentifier,
            OrderIdentifier orderIdentifier,
            List<PackageType> packageTypes,
            PositiveDecimal size,
            OriginatingEvent originatingEvent,
            PackageInformation packageInformation) {
        this.packageIdentifier = packageIdentifier;
        this.orderIdentifier = orderIdentifier;
        this.packageTypes = packageTypes == null ? List.of() : List.copyOf(packageTypes);
        this.size = size;
        this.originatingEvent = originatingEvent;
        this.packageInformation = packageInformation;
    }

    public IssuerTradeId getPackageIdentifier() {
        return packageIdentifier;
    }

    public void setPackageIdentifier(IssuerTradeId v) {
        this.packageIdentifier = v;
    }

    public OrderIdentifier getOrderIdentifier() {
        return orderIdentifier;
    }

    public void setOrderIdentifier(OrderIdentifier v) {
        this.orderIdentifier = v;
    }

    public List<PackageType> getPackageTypes() {
        return packageTypes;
    }

    public void setPackageTypes(List<PackageType> v) {
        this.packageTypes = v == null ? List.of() : List.copyOf(v);
    }

    public PositiveDecimal getSize() {
        return size;
    }

    public void setSize(PositiveDecimal v) {
        this.size = v;
    }

    public OriginatingEvent getOriginatingEvent() {
        return originatingEvent;
    }

    public void setOriginatingEvent(OriginatingEvent v) {
        this.originatingEvent = v;
    }

    public PackageInformation getPackageInformation() {
        return packageInformation;
    }

    public void setPackageInformation(PackageInformation v) {
        this.packageInformation = v;
    }
}