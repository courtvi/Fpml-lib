package org.fpml.shared;

import org.fpml.xsd.Id;

import java.time.LocalDate;

/**
 * FpML complexType {@code IdentifiedDate} (fpml-shared): simple content of type {@code xsd:date}
 * with the attribute {@code id}.
 */
public final class IdentifiedDate {

    private LocalDate value;
    private Id id;

    public IdentifiedDate(LocalDate value, Id id) {
        if (value == null) {
            throw new IllegalArgumentException("IdentifiedDate value must not be null");
        }
        this.value = value;
        this.id = id;
    }

    public LocalDate getValue() {
        return value;
    }

    public Id getId() {
        return id;
    }

    public void setValue(LocalDate v) {
        if (v == null) {
            throw new IllegalArgumentException("IdentifiedDate value must not be null");
        }
        this.value = v;
    }

    public void setId(Id v) {
        this.id = v;
    }

}
