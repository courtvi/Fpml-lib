package org.fpml.xml;

/**
 * Raised when an FpML document cannot be read or written: malformed XML, XSD validation error,
 * unsupported element (strict mode) or a value rejected by the model.
 */
public class FpmlXmlException extends RuntimeException {

    public FpmlXmlException(String message) {
        super(message);
    }

    public FpmlXmlException(String message, Throwable cause) {
        super(message, cause);
    }
}
