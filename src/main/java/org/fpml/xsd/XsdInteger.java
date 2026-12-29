package org.fpml.xsd;

import java.math.BigInteger;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * XML Schema type {@code xsd:integer}: an integer (negative, zero or positive), without bounds.
 * Held as a {@link BigInteger}, like the schema type.
 */
public final class XsdInteger {

    private static final Pattern LEXICAL = Pattern.compile("[+-]?[0-9]+");

    private BigInteger value;

    public XsdInteger(BigInteger value) {
        if (value == null) {
            throw new IllegalArgumentException("XsdInteger value must not be null");
        }
        this.value = value;
    }

    public XsdInteger(long value) {
        this(BigInteger.valueOf(value));
    }

    public BigInteger getValue() {
        return value;
    }

    public void setValue(BigInteger value) {
        this.value = new XsdInteger(value).value;
    }

    public void setValue(long value) {
        setValue(BigInteger.valueOf(value));
    }

}
