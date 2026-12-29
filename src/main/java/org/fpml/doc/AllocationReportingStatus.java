package org.fpml.doc;

import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;

import java.net.URI;

/**
 * <pre>{@code
 * <xsd:complexType name="AllocationReportingStatus">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="allocationReportingStatusScheme" type="NonEmptyURI"
 *                      default="http://www.fpml.org/coding-scheme/allocation-reporting-status"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * Code that describes what type of allocation applies to the trade. Options include Unallocated, PreAllocation,
 * PostAllocation.
 */
public final class AllocationReportingStatus {

    private Scheme value;
    private NonEmptyURI allocationReportingStatusScheme;

    public AllocationReportingStatus(Scheme value) {
        if (value == null) {
            throw new IllegalArgumentException("allocationReportingStatus value must not be null");
        }
        this.allocationReportingStatusScheme =
                new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/allocation-reporting-status"));
        this.value = value;
    }

    public AllocationReportingStatus(Scheme value, NonEmptyURI allocationReportingStatusScheme) {
        this(value);
        this.allocationReportingStatusScheme = allocationReportingStatusScheme;
    }

    public Scheme getAllocationReportingStatus() {
        return value;
    }

    public void setAllocationReportingStatus(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("allocationReportingStatus value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getAllocationReportingStatusScheme() {
        return allocationReportingStatusScheme;
    }

    public void setAllocationReportingStatusScheme(NonEmptyURI v) {
        this.allocationReportingStatusScheme = v;
    }
}