package org.fpml.doc;

import org.fpml.shared.NonEmptyScheme;
import org.fpml.shared.NonEmptyURI;
import org.fpml.xsd.Id;

/**
 * <pre>{@code
 * <xsd:complexType name="ApprovalId">
 *   <xsd:simpleContent>
 *     <xsd:extension base="NonEmptyScheme">
 *       <xsd:attribute name="approvalIdScheme" type="NonEmptyURI"/>
 *       <xsd:attribute name="id" type="xsd:ID"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * An approval identifier allocated by a party. FpML does not define the domain values associated with this element.
 */
public final class ApprovalId {

    private NonEmptyScheme value;
    private NonEmptyURI approvalIdScheme;
    private Id id;

    public ApprovalId(NonEmptyScheme value, NonEmptyURI approvalIdScheme, Id id) {
        if (value == null) {
            throw new IllegalArgumentException("approvalId value must not be null");
        }
        this.value = value;
        this.approvalIdScheme = approvalIdScheme;
        this.id = id;
    }

    public NonEmptyScheme getApprovalId() {
        return value;
    }

    public void setApprovalId(NonEmptyScheme v) {
        if (v == null) {
            throw new IllegalArgumentException("approvalId value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getApprovalIdScheme() {
        return approvalIdScheme;
    }

    public void setApprovalIdScheme(NonEmptyURI v) {
        this.approvalIdScheme = v;
    }

    public Id getId() {
        return id;
    }

    public void setId(Id v) {
        this.id = v;
    }
}