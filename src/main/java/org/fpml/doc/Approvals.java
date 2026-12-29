package org.fpml.doc;

import java.util.List;

/**
 * <pre>{@code
 * <xsd:complexType name="Approvals">
 *   <xsd:sequence>
 *     <xsd:element name="approval" type="Approval" maxOccurs="unbounded"/>
 *   </xsd:sequence>
 * </xsd:complexType>
 * }</pre>
 */
public final class Approvals {

    private List<Approval> approvals;

    public Approvals(List<Approval> approvals) {
        if (approvals == null || approvals.isEmpty()) {
            throw new IllegalArgumentException("at least one approval is required");
        }
        this.approvals = List.copyOf(approvals);
    }

    public List<Approval> getApprovals() {
        return approvals;
    }

    public void setApprovals(List<Approval> v) {
        if (v == null || v.isEmpty()) {
            throw new IllegalArgumentException("at least one approval is required");
        }
        this.approvals = List.copyOf(v);
    }
}
