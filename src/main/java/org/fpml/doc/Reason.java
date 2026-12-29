package org.fpml.doc;

import org.fpml.shared.NonEmptyNormalizedString;

import java.util.List;

/**
 * FpML complexType {@code Reason} (fpml-doc): why a message is rejected.
 * <pre>
 * reasonCode, location?, description?, validationRuleId?, additionalData*
 * </pre>
 *
 * <pre>{@code
 * <reason>
 *   <reasonCode>305</reasonCode>
 *   <description>you are trying to exercise more options than you have</description>
 * </reason>
 * }</pre>
 */
public final class Reason {

    private ReasonCode reasonCode;
    private ProblemLocation location;
    private NonEmptyNormalizedString description;
    private Validation validationRuleId;
    private List<AdditionalData> additionalData;

    public Reason(
            ReasonCode reasonCode,
            ProblemLocation location,
            NonEmptyNormalizedString description,
            Validation validationRuleId,
            List<AdditionalData> additionalData) {
        additionalData = additionalData == null ? List.of() : additionalData;
        if (reasonCode == null) {
            throw new IllegalArgumentException("reasonCode is required");
        }
        this.reasonCode = reasonCode;
        this.location = location;
        this.description = description;
        this.validationRuleId = validationRuleId;
        this.additionalData = List.copyOf(additionalData);
    }

    public ProblemLocation getLocation() { return location; }

    public NonEmptyNormalizedString getDescription() { return description; }

    public Validation getValidationRuleId() { return validationRuleId; }

    public List<AdditionalData> getAdditionalData() { return additionalData; }

    public void setReasonCode(ReasonCode v) {
        if (v == null) {
            throw new IllegalArgumentException("reasonCode is required");
        }
        this.reasonCode = v;
    }

    public void setLocation(ProblemLocation v) {
        this.location = v;
    }

    public void setDescription(NonEmptyNormalizedString v) {
        this.description = v;
    }

    public void setValidationRuleId(Validation v) {
        this.validationRuleId = v;
    }

    public void setAdditionalData(List<AdditionalData> v) {
        this.additionalData = v == null ? List.of() : List.copyOf(v);
    }
}
