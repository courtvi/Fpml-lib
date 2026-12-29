package org.fpml.msg;

import org.fpml.doc.AdditionalData;
import org.fpml.doc.Reason;
import org.fpml.doc.Validation;
import org.fpml.doc.VersionAttributes;
import org.fpml.xsd.PositiveInteger;

import java.util.List;

/**
 * FpML complexType {@code Exception} (fpml-msg), type of the root element {@code executionException}: the receiver
 * (e.g. the back office) rejects a message (e.g. an {@code executionNotification} from Murex) and says why.
 * Named {@code ExceptionMessage} so as not to hide {@link java.lang.Exception}: it is a message, not a Java exception.
 * <pre>
 * &#64;fpmlVersion, &#64;expectedBuild?, &#64;actualBuild?    -- Document, attribute group VersionAttributes.atts
 * header, validation*, (parentCorrelationId?, correlationId, sequenceNumber?)?,
 * reason+, additionalData?                                       -- Exception.model
 * </pre>
 * The same XSD type is used by the other exception messages (confirmation, clearing...).
 */
public final class ExceptionMessage {

    private VersionAttributes versionAttributes;
    private ExceptionMessageHeader header;
    private List<Validation> validations;
    private CorrelationId parentCorrelationId;
    private CorrelationId correlationId;
    private PositiveInteger sequenceNumber;
    private List<Reason> reasons;
    private AdditionalData additionalData;

    public ExceptionMessage(
            VersionAttributes versionAttributes,
            ExceptionMessageHeader header,
            List<Validation> validations,
            CorrelationId parentCorrelationId,
            CorrelationId correlationId,
            PositiveInteger sequenceNumber,
            List<Reason> reasons,
            AdditionalData additionalData) {
        if (versionAttributes == null) throw new IllegalArgumentException("fpmlVersion is required");
        validations = validations == null ? List.of() : validations;
        reasons = reasons == null ? List.of() : reasons;
        if (header == null) throw new IllegalArgumentException("header is required");
        if ((parentCorrelationId != null || sequenceNumber != null) && correlationId == null) {
            throw new IllegalArgumentException("parentCorrelationId and sequenceNumber require a correlationId");
        }
        if (reasons.isEmpty()) throw new IllegalArgumentException("at least one reason is required");
        this.versionAttributes = versionAttributes;
        this.header = header;
        this.validations = List.copyOf(validations);
        this.parentCorrelationId = parentCorrelationId;
        this.correlationId = correlationId;
        this.sequenceNumber = sequenceNumber;
        this.reasons = List.copyOf(reasons);
        this.additionalData = additionalData;
    }

    public VersionAttributes getVersionAttributes() { return versionAttributes; }
    public ExceptionMessageHeader getHeader() { return header; }
    public List<Validation> getValidations() { return validations; }
    public CorrelationId getParentCorrelationId() { return parentCorrelationId; }
    public CorrelationId getCorrelationId() { return correlationId; }
    public PositiveInteger getSequenceNumber() { return sequenceNumber; }
    public List<Reason> getReasons() { return reasons; }
    public AdditionalData getAdditionalData() { return additionalData; }

    public void setVersionAttributes(VersionAttributes v) {
        if (v == null) {
            throw new IllegalArgumentException("fpmlVersion is required");
        }
        this.versionAttributes = v;
    }

    public void setHeader(ExceptionMessageHeader v) {
        if (v == null) {
            throw new IllegalArgumentException("header is required");
        }
        this.header = v;
    }

    public void setValidations(List<Validation> v) {
        this.validations = v == null ? List.of() : List.copyOf(v);
    }

    public void setParentCorrelationId(CorrelationId v) {
        this.parentCorrelationId = v;
    }

    public void setCorrelationId(CorrelationId v) {
        this.correlationId = v;
    }

    public void setSequenceNumber(PositiveInteger v) {
        this.sequenceNumber = v;
    }

    public void setReasons(List<Reason> v) {
        this.reasons = v == null ? List.of() : List.copyOf(v);
    }

    public void setAdditionalData(AdditionalData v) {
        this.additionalData = v;
    }

}
