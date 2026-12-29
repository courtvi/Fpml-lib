package org.fpml.json;

/**
 * Raised when an FpML JSON document cannot be read or written: malformed JSON, unknown key (strict mode),
 * value rejected by the model.
 */
public class FpmlJsonException extends RuntimeException {

    public FpmlJsonException(String message) {
        super(message);
    }

    public FpmlJsonException(String message, Throwable cause) {
        super(message, cause);
    }
}
