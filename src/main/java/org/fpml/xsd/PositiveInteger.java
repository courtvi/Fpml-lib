package org.fpml.xsd;

import java.math.BigInteger;
import java.util.regex.Pattern;

/**
 * XML Schema type {@code xsd:positiveInteger}: an integer > 0, without upper bound.
 * Held as a {@link BigInteger}, like the schema type.
 */
public final class PositiveInteger {

    private static final Pattern LEXICAL = Pattern.compile("[+-]?[0-9]+");

    private BigInteger value;

    public PositiveInteger(BigInteger value) {
        if (value == null) {
            throw new IllegalArgumentException("PositiveInteger value must not be null");
        }
        if (value.signum() <= 0) {
            throw new IllegalArgumentException("PositiveInteger must be > 0: " + value);
        }
        this.value = value;
    }

    public PositiveInteger(long value) {
        this(BigInteger.valueOf(value));
    }

       public BigInteger getValue() {
        return value;
    }

    public void setValue(BigInteger value) {
        this.value = new PositiveInteger(value).value;
    }

    public void setValue(long value) {
        setValue(BigInteger.valueOf(value));
    }

}
