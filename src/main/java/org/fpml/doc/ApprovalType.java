package org.fpml.doc;

import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;

import java.net.URI;

/**
 * <pre>{@code
 * <xsd:complexType name="ApprovalType">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="approvalTypeScheme" type="NonEmptyURI"
 *                      default="http://www.fpml.org/coding-scheme/approval-type"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * A type that qualifies the type of approval.
 */
public final class ApprovalType {

    private Scheme value;
    private NonEmptyURI approvalTypeScheme;

    public ApprovalType(Scheme value) {
        if (value == null) {
            throw new IllegalArgumentException("approvalType value must not be null");
        }
        this.approvalTypeScheme = new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/approval-type"));
        this.value = value;
    }

    public ApprovalType(Scheme value, NonEmptyURI approvalTypeScheme) {
        this(value);
        this.approvalTypeScheme = approvalTypeScheme;
    }

    public Scheme getApprovalType() {
        return value;
    }

    public void setApprovalType(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("approvalType value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getApprovalTypeScheme() {
        return approvalTypeScheme;
    }

    public void setApprovalTypeScheme(NonEmptyURI v) {
        this.approvalTypeScheme = v;
    }
}