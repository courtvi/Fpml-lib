package org.fpml.shared;

import org.fpml.xsd.Id;

import java.net.URI;

/**
 * FpML complexType {@code BusinessCenter} (fpml-shared): simple content of type {@code Scheme}
 * with the attribute {@code businessCenterScheme} (default http://www.fpml.org/coding-scheme/business-center) and the attribute {@code id}.
 */
public final class BusinessCenter {

    private Scheme value;
    private NonEmptyURI businessCenterScheme;
    private Id id;

    public BusinessCenter(Scheme value) {
        if (value == null) {
            throw new IllegalArgumentException("businessCenter value must not be null");
        }
        this.businessCenterScheme = new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/business-center"));
        this.value = value;
    }

    public BusinessCenter(Scheme value, NonEmptyURI businessCenterScheme, Id id) {
        this(value);
        this.businessCenterScheme = businessCenterScheme;
        this.id = id;
    }

    public Scheme getBusinessCenter() {
        return value;
    }

    public void setBusinessCenter(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("businessCenter value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getBusinessCenterScheme() {
        return businessCenterScheme;
    }

    public void setBusinessCenterScheme(NonEmptyURI v) {
        this.businessCenterScheme = v;
    }

    public Id getId() {
        return id;
    }

    public void setId(Id v) {
        this.id = v;
    }
}