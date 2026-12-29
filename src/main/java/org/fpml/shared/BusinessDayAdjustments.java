package org.fpml.shared;

import org.fpml.enums.BusinessDayConventionEnum;
import org.fpml.xsd.Id;

/**
 * FpML complexType {@code BusinessDayAdjustments} (fpml-shared):
 * {@code businessDayConvention, (businessCentersReference | businessCenters)?}, attribute {@code id}.
 */
public final class BusinessDayAdjustments {

    private BusinessDayConventionEnum businessDayConvention;
    private BusinessCentersReference businessCentersReference;
    private BusinessCenters businessCenters;
    private Id id;

    public BusinessDayAdjustments(
            BusinessDayConventionEnum businessDayConvention,
            BusinessCentersReference businessCentersReference,
            BusinessCenters businessCenters,
            Id id) {
        if (businessDayConvention == null) {
            throw new IllegalArgumentException("businessDayConvention is required");
        }
        if (businessCentersReference != null && businessCenters != null) {
            throw new IllegalArgumentException("businessCentersReference and businessCenters are mutually exclusive");
        }
        this.businessDayConvention = businessDayConvention;
        this.businessCentersReference = businessCentersReference;
        this.businessCenters = businessCenters;
        this.id = id;
    }

    public BusinessDayConventionEnum getBusinessDayConvention() { return businessDayConvention; }

    public BusinessCentersReference getBusinessCentersReference() { return businessCentersReference; }

    public BusinessCenters getBusinessCenters() { return businessCenters; }

    public Id getId() { return id; }

    public void setBusinessDayConvention(BusinessDayConventionEnum v) {
        if (v == null) {
            throw new IllegalArgumentException("businessDayConvention is required");
        }
        this.businessDayConvention = v;
    }

    public void setBusinessCentersReference(BusinessCentersReference v) {
        this.businessCentersReference = v;
    }

    public void setBusinessCenters(BusinessCenters v) {
        this.businessCenters = v;
    }

    public void setId(Id v) {
        this.id = v;
    }

}
