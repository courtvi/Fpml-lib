package org.fpml.doc;

import org.fpml.shared.NonEmptyURI;
import org.fpml.xsd.XsdDateTime;

/**
 * FpML complexType {@code ExecutionDateTime} (fpml-doc): simple content of type {@code xsd:dateTime}
 * with the optional attribute {@code executionDateTimeScheme}.
 */
public final class ExecutionDateTime {

    private XsdDateTime value;
    private NonEmptyURI executionDateTimeScheme;

    public ExecutionDateTime(XsdDateTime value, NonEmptyURI executionDateTimeScheme) {
        if (value == null) {
            throw new IllegalArgumentException("ExecutionDateTime value is required");
        }
        this.value = value;
        this.executionDateTimeScheme = executionDateTimeScheme;
    }

    public XsdDateTime getValue() { return value; }
    public NonEmptyURI getExecutionDateTimeScheme() { return executionDateTimeScheme; }

    public void setValue(XsdDateTime v) {
        if (v == null) {
            throw new IllegalArgumentException("ExecutionDateTime value is required");
        }
        this.value = v;
    }

    public void setExecutionDateTimeScheme(NonEmptyURI v) {
        this.executionDateTimeScheme = v;
    }

}
