package org.fpml.shared;

import org.fpml.xsd.Id;

/**
 * FpML complexType {@code AdjustableDate} (fpml-shared):
 * {@code unadjustedDate, dateAdjustments, adjustedDate?}, attribute {@code id}.
 */
public final class AdjustableDate {

    private IdentifiedDate unadjustedDate;
    private BusinessDayAdjustments dateAdjustments;
    private IdentifiedDate adjustedDate;
    private Id id;

    public AdjustableDate(
            IdentifiedDate unadjustedDate,
            BusinessDayAdjustments dateAdjustments,
            IdentifiedDate adjustedDate,
            Id id) {
        if (unadjustedDate == null) {
            throw new IllegalArgumentException("unadjustedDate is required");
        }
        if (dateAdjustments == null) {
            throw new IllegalArgumentException("dateAdjustments is required");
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
        if (v == null) {
            throw new IllegalArgumentException("unadjustedDate is required");
        }
        this.unadjustedDate = v;
    }

    public void setDateAdjustments(BusinessDayAdjustments v) {
        if (v == null) {
            throw new IllegalArgumentException("dateAdjustments is required");
        }
        this.dateAdjustments = v;
    }

    public void setAdjustedDate(IdentifiedDate v) {
        this.adjustedDate = v;
    }

    public void setId(Id v) {
        this.id = v;
    }

}
