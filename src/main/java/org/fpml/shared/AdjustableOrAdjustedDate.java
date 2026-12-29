package org.fpml.shared;

import org.fpml.xsd.Id;

/**
 * FpML complexType {@code AdjustableOrAdjustedDate} (fpml-shared), attribute {@code id}:
 * <pre>
 * (unadjustedDate, dateAdjustments, adjustedDate?)   -- AdjustableDate.model
 * | adjustedDate
 * </pre>
 */
public final class AdjustableOrAdjustedDate {

    private IdentifiedDate unadjustedDate;
    private BusinessDayAdjustments dateAdjustments;
    private IdentifiedDate adjustedDate;
    private Id id;

    public AdjustableOrAdjustedDate(
            IdentifiedDate unadjustedDate,
            BusinessDayAdjustments dateAdjustments,
            IdentifiedDate adjustedDate,
            Id id) {
        boolean adjustable = unadjustedDate != null || dateAdjustments != null;
        if (adjustable && (unadjustedDate == null || dateAdjustments == null)) {
            throw new IllegalArgumentException("unadjustedDate and dateAdjustments are required together");
        }
        if (!adjustable && adjustedDate == null) {
            throw new IllegalArgumentException("unadjustedDate and dateAdjustments, or adjustedDate, are required");
        }
        this.unadjustedDate = unadjustedDate;
        this.dateAdjustments = dateAdjustments;
        this.adjustedDate = adjustedDate;
        this.id = id;
    }

    public IdentifiedDate getUnadjustedDate() { return unadjustedDate; }

    public BusinessDayAdjustments getDateAdjustments() { return dateAdjustments; }

    public IdentifiedDate getAdjustedDate() { return adjustedDate; }

    public Id getId() { return id; }

    public void setUnadjustedDate(IdentifiedDate v) {
        this.unadjustedDate = v;
    }

    public void setDateAdjustments(BusinessDayAdjustments v) {
        this.dateAdjustments = v;
    }

    public void setAdjustedDate(IdentifiedDate v) {
        this.adjustedDate = v;
    }

    public void setId(Id v) {
        this.id = v;
    }
}
