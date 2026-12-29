package org.fpml.shared;

import org.fpml.enums.PeriodEnum;
import org.fpml.xsd.Id;
import org.fpml.xsd.XsdInteger;

/**
 * FpML complexType {@code Period}: sequence {@code periodMultiplier} ({@link XsdInteger}), {@code period} (PeriodEnum),
 * attribute {@code id}. Used by {@code tenorPeriod}, e.g. 3M.
 *
 * <pre>{@code
 * <tenorPeriod>
 *   <periodMultiplier>3</periodMultiplier>
 *   <period>M</period>
 * </tenorPeriod>
 * }</pre>
 */
public final class Period {

    private XsdInteger periodMultiplier;
    private PeriodEnum period;
    private Id id;

    public Period(XsdInteger periodMultiplier, PeriodEnum period, Id id) {
        if (periodMultiplier == null) {
            throw new IllegalArgumentException("periodMultiplier is required");
        }
        if (period == null) {
            throw new IllegalArgumentException("period is required");
        }
        this.periodMultiplier = periodMultiplier;
        this.period = period;
        this.id = id;
    }

    public XsdInteger getPeriodMultiplier() {
        return periodMultiplier;
    }

    public PeriodEnum getPeriod() {
        return period;
    }

    public Id getId() {
        return id;
    }

    public void setPeriodMultiplier(XsdInteger v) {
        if (v == null) {
            throw new IllegalArgumentException("periodMultiplier is required");
        }
        this.periodMultiplier = v;
    }

    public void setPeriod(PeriodEnum v) {
        if (v == null) {
            throw new IllegalArgumentException("period is required");
        }
        this.period = v;
    }

    public void setId(Id v) {
        this.id = v;
    }

}
