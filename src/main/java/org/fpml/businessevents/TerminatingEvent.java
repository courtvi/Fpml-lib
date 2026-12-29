package org.fpml.businessevents;

import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;

import java.net.URI;

/**
 * FpML complexType {@code TerminatingEvent} (fpml-business-events): simple content of type {@code Scheme}
 * with the attribute {@code terminatingEventScheme} (default http://www.fpml.org/coding-scheme/terminating-event).
 */
public final class TerminatingEvent {

    private Scheme value;
    private NonEmptyURI terminatingEventScheme;

    public TerminatingEvent(Scheme value) {
        if (value == null) {
            throw new IllegalArgumentException("terminatingEvent value must not be null");
        }
        terminatingEventScheme =  new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/terminating-event"));
        this.value = value;
    }

    public TerminatingEvent(Scheme value, NonEmptyURI terminatingEventScheme) {
        this(value);
        this.terminatingEventScheme = terminatingEventScheme;
    }

    public Scheme getTerminatingEvent() {
        return value;
    }

    public void setTerminatingEvent(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("terminatingEvent value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getTerminatingEventScheme() {
        return terminatingEventScheme;
    }

    public void setTerminatingEventScheme(NonEmptyURI terminatingEventScheme) {
        this.terminatingEventScheme = terminatingEventScheme;
    }
}

