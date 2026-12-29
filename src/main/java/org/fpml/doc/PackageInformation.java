package org.fpml.doc;

import org.fpml.shared.RelatedParty;

import java.util.List;

/**
 * <pre>{@code
 * <xsd:complexType name="PackageInformation">
 *   <xsd:sequence>
 *     <xsd:element name="relatedParty" type="RelatedParty" minOccurs="0" maxOccurs="unbounded"/>
 *     <xsd:element name="category" type="TradeCategory" minOccurs="0" maxOccurs="unbounded"/>
 *     <xsd:element name="executionDateTime" type="ExecutionDateTime" minOccurs="0"/>
 *     <xsd:element name="timestamps" type="TradeProcessingTimestamps" minOccurs="0"/>
 *     <xsd:element name="intentToAllocate" type="xsd:boolean" minOccurs="0"/>
 *     <xsd:element name="allocationStatus" type="AllocationReportingStatus" minOccurs="0"/>
 *     <xsd:element name="intentToClear" type="xsd:boolean" minOccurs="0"/>
 *     <xsd:element name="clearingStatus" type="ClearingStatusValue" minOccurs="0"/>
 *     <xsd:element name="executionVenueType" type="ExecutionVenueType" minOccurs="0"/>
 *   </xsd:sequence>
 * </xsd:complexType>
 * }</pre>
 * A type defining additional information that may be recorded against a package of trades.
 */
public final class PackageInformation {

    private List<RelatedParty> relatedParties;
    private List<TradeCategory> categories;
    private ExecutionDateTime executionDateTime;
    private TradeProcessingTimestamps timestamps;
    private Boolean intentToAllocate;
    private AllocationReportingStatus allocationStatus;
    private Boolean intentToClear;
    private ClearingStatusValue clearingStatus;
    private ExecutionVenueType executionVenueType;

    public PackageInformation() {
        this.relatedParties = List.of();
        this.categories = List.of();
    }

    public PackageInformation(
            List<RelatedParty> relatedParties,
            List<TradeCategory> categories,
            ExecutionDateTime executionDateTime,
            TradeProcessingTimestamps timestamps,
            Boolean intentToAllocate,
            AllocationReportingStatus allocationStatus,
            Boolean intentToClear,
            ClearingStatusValue clearingStatus,
            ExecutionVenueType executionVenueType) {
        this.relatedParties = relatedParties == null ? List.of() : List.copyOf(relatedParties);
        this.categories = categories == null ? List.of() : List.copyOf(categories);
        this.executionDateTime = executionDateTime;
        this.timestamps = timestamps;
        this.intentToAllocate = intentToAllocate;
        this.allocationStatus = allocationStatus;
        this.intentToClear = intentToClear;
        this.clearingStatus = clearingStatus;
        this.executionVenueType = executionVenueType;
    }

    public List<RelatedParty> getRelatedParties() {
        return relatedParties;
    }

    public void setRelatedParties(List<RelatedParty> v) {
        this.relatedParties = v == null ? List.of() : List.copyOf(v);
    }

    public List<TradeCategory> getCategories() {
        return categories;
    }

    public void setCategories(List<TradeCategory> v) {
        this.categories = v == null ? List.of() : List.copyOf(v);
    }

    public ExecutionDateTime getExecutionDateTime() {
        return executionDateTime;
    }

    public void setExecutionDateTime(ExecutionDateTime v) {
        this.executionDateTime = v;
    }

    public TradeProcessingTimestamps getTimestamps() {
        return timestamps;
    }

    public void setTimestamps(TradeProcessingTimestamps v) {
        this.timestamps = v;
    }

    public Boolean getIntentToAllocate() {
        return intentToAllocate;
    }

    public void setIntentToAllocate(Boolean v) {
        this.intentToAllocate = v;
    }

    public AllocationReportingStatus getAllocationStatus() {
        return allocationStatus;
    }

    public void setAllocationStatus(AllocationReportingStatus v) {
        this.allocationStatus = v;
    }

    public Boolean getIntentToClear() {
        return intentToClear;
    }

    public void setIntentToClear(Boolean v) {
        this.intentToClear = v;
    }

    public ClearingStatusValue getClearingStatus() {
        return clearingStatus;
    }

    public void setClearingStatus(ClearingStatusValue v) {
        this.clearingStatus = v;
    }

    public ExecutionVenueType getExecutionVenueType() {
        return executionVenueType;
    }

    public void setExecutionVenueType(ExecutionVenueType v) {
        this.executionVenueType = v;
    }
}