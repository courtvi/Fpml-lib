package org.fpml.shared;

import org.fpml.xsd.Id;

import java.util.List;

/**
 * FpML complexType {@code BusinessCenters} (fpml-shared): {@code businessCenter} 1..n, attribute {@code id}.
 */
public final class BusinessCenters {

    private List<BusinessCenter> businessCenters;
    private Id id;

    public BusinessCenters(List<BusinessCenter> businessCenters, Id id) {
        businessCenters = businessCenters == null ? List.of() : businessCenters;
        if (businessCenters.isEmpty()) {
            throw new IllegalArgumentException("at least one businessCenter is required");
        }
        this.businessCenters = List.copyOf(businessCenters);
        this.id = id;
    }

    public List<BusinessCenter> getBusinessCenters() { return businessCenters; }

    public Id getId() { return id; }

    public void setBusinessCenters(List<BusinessCenter> v) {
        this.businessCenters = v == null ? List.of() : List.copyOf(v);
    }

    public void setId(Id v) {
        this.id = v;
    }

}
