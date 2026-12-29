package org.fpml.xsd;

import java.math.BigInteger;

/**
 * W3C XML Schema built-in datatype {@code xsd:nonNegativeInteger}
 * (XML Schema Part 2: Datatypes, §3.3.20).
 * <p>
 * nonNegativeInteger is derived from integer by setting the value of minInclusive to be 0.
 * This results in the standard mathematical concept of the non-negative integers.
 * The value space of nonNegativeInteger is the infinite set {0,1,2,...}.
 * The base type of nonNegativeInteger is integer.
 */
public final class NonNegativeInteger {

    private BigInteger value;

    public NonNegativeInteger(BigInteger value) {
        if (value == null) {
            throw new IllegalArgumentException("NonNegativeInteger value must not be null");
        }
        if (value.signum() < 0) {
            throw new IllegalArgumentException("NonNegativeInteger must be >= 0: " + value);
        }
        this.value = value;
    }

    public BigInteger getValue() {
        return value;
    }

    public void setValue(BigInteger value) {
        this.value = new NonNegativeInteger(value).value;
    }
}