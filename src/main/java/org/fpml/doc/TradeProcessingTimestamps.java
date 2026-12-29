package org.fpml.doc;

import org.fpml.xsd.XsdDateTime;

import java.util.List;

/**
 * <pre>{@code
 * <xsd:complexType name="TradeProcessingTimestamps">
 *   <xsd:sequence>
 *     <xsd:element name="orderEntered" type="xsd:dateTime" minOccurs="0"/>
 *     <xsd:element name="orderSubmitted" type="xsd:dateTime" minOccurs="0"/>
 *     <xsd:element name="publiclyReported" type="xsd:dateTime" minOccurs="0"/>
 *     <xsd:element name="publicReportAccepted" type="xsd:dateTime" minOccurs="0"/>
 *     <xsd:element name="publicReportUpdated" type="xsd:dateTime" minOccurs="0"/>
 *     <xsd:element name="nonpubliclyReported" type="xsd:dateTime" minOccurs="0"/>
 *     <xsd:element name="nonpublicReportAccepted" type="xsd:dateTime" minOccurs="0"/>
 *     <xsd:element name="nonpublicReportUpdated" type="xsd:dateTime" minOccurs="0"/>
 *     <xsd:element name="submittedForConfirmation" type="xsd:dateTime" minOccurs="0"/>
 *     <xsd:element name="updatedForConfirmation" type="xsd:dateTime" minOccurs="0"/>
 *     <xsd:element name="confirmed" type="xsd:dateTime" minOccurs="0"/>
 *     <xsd:element name="submittedForClearing" type="xsd:dateTime" minOccurs="0"/>
 *     <xsd:element name="updatedForClearing" type="xsd:dateTime" minOccurs="0"/>
 *     <xsd:element name="cleared" type="xsd:dateTime" minOccurs="0"/>
 *     <xsd:element name="allocationsSubmitted" type="xsd:dateTime" minOccurs="0"/>
 *     <xsd:element name="allocationsUpdated" type="xsd:dateTime" minOccurs="0"/>
 *     <xsd:element name="allocationsCompleted" type="xsd:dateTime" minOccurs="0"/>
 *     <xsd:element name="timestamp" type="TradeTimestamp" minOccurs="0" maxOccurs="unbounded"/>
 *   </xsd:sequence>
 * </xsd:complexType>
 * }</pre>
 * Allows timing information about when a trade was processed and reported to be recorded.
 */
public final class TradeProcessingTimestamps {

    private XsdDateTime orderEntered;
    private XsdDateTime orderSubmitted;
    private XsdDateTime publiclyReported;
    private XsdDateTime publicReportAccepted;
    private XsdDateTime publicReportUpdated;
    private XsdDateTime nonpubliclyReported;
    private XsdDateTime nonpublicReportAccepted;
    private XsdDateTime nonpublicReportUpdated;
    private XsdDateTime submittedForConfirmation;
    private XsdDateTime updatedForConfirmation;
    private XsdDateTime confirmed;
    private XsdDateTime submittedForClearing;
    private XsdDateTime updatedForClearing;
    private XsdDateTime cleared;
    private XsdDateTime allocationsSubmitted;
    private XsdDateTime allocationsUpdated;
    private XsdDateTime allocationsCompleted;
    private List<TradeTimestamp> timestamps;

    public TradeProcessingTimestamps() {
        this.timestamps = List.of();
    }

    public XsdDateTime getOrderEntered() {
        return orderEntered;
    }

    public void setOrderEntered(XsdDateTime v) {
        this.orderEntered = v;
    }

    public XsdDateTime getOrderSubmitted() {
        return orderSubmitted;
    }

    public void setOrderSubmitted(XsdDateTime v) {
        this.orderSubmitted = v;
    }

    public XsdDateTime getPubliclyReported() {
        return publiclyReported;
    }

    public void setPubliclyReported(XsdDateTime v) {
        this.publiclyReported = v;
    }

    public XsdDateTime getPublicReportAccepted() {
        return publicReportAccepted;
    }

    public void setPublicReportAccepted(XsdDateTime v) {
        this.publicReportAccepted = v;
    }

    public XsdDateTime getPublicReportUpdated() {
        return publicReportUpdated;
    }

    public void setPublicReportUpdated(XsdDateTime v) {
        this.publicReportUpdated = v;
    }

    public XsdDateTime getNonpubliclyReported() {
        return nonpubliclyReported;
    }

    public void setNonpubliclyReported(XsdDateTime v) {
        this.nonpubliclyReported = v;
    }

    public XsdDateTime getNonpublicReportAccepted() {
        return nonpublicReportAccepted;
    }

    public void setNonpublicReportAccepted(XsdDateTime v) {
        this.nonpublicReportAccepted = v;
    }

    public XsdDateTime getNonpublicReportUpdated() {
        return nonpublicReportUpdated;
    }

    public void setNonpublicReportUpdated(XsdDateTime v) {
        this.nonpublicReportUpdated = v;
    }

    public XsdDateTime getSubmittedForConfirmation() {
        return submittedForConfirmation;
    }

    public void setSubmittedForConfirmation(XsdDateTime v) {
        this.submittedForConfirmation = v;
    }

    public XsdDateTime getUpdatedForConfirmation() {
        return updatedForConfirmation;
    }

    public void setUpdatedForConfirmation(XsdDateTime v) {
        this.updatedForConfirmation = v;
    }

    public XsdDateTime getConfirmed() {
        return confirmed;
    }

    public void setConfirmed(XsdDateTime v) {
        this.confirmed = v;
    }

    public XsdDateTime getSubmittedForClearing() {
        return submittedForClearing;
    }

    public void setSubmittedForClearing(XsdDateTime v) {
        this.submittedForClearing = v;
    }

    public XsdDateTime getUpdatedForClearing() {
        return updatedForClearing;
    }

    public void setUpdatedForClearing(XsdDateTime v) {
        this.updatedForClearing = v;
    }

    public XsdDateTime getCleared() {
        return cleared;
    }

    public void setCleared(XsdDateTime v) {
        this.cleared = v;
    }

    public XsdDateTime getAllocationsSubmitted() {
        return allocationsSubmitted;
    }

    public void setAllocationsSubmitted(XsdDateTime v) {
        this.allocationsSubmitted = v;
    }

    public XsdDateTime getAllocationsUpdated() {
        return allocationsUpdated;
    }

    public void setAllocationsUpdated(XsdDateTime v) {
        this.allocationsUpdated = v;
    }

    public XsdDateTime getAllocationsCompleted() {
        return allocationsCompleted;
    }

    public void setAllocationsCompleted(XsdDateTime v) {
        this.allocationsCompleted = v;
    }

    public List<TradeTimestamp> getTimestamps() {
        return timestamps;
    }

    public void setTimestamps(List<TradeTimestamp> v) {
        this.timestamps = v == null ? List.of() : List.copyOf(v);
    }
}