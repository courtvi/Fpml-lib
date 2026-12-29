package org.fpml.shared;

import java.net.URI;

/**
 * FpML simpleType {@code NonEmptyURI}: restriction of {@code xsd:anyURI}, minLength 1.
 * Used for coding scheme URIs such as {@code http://www.fpml.org/coding-scheme/external/iso4217}.
 */
public final class NonEmptyURI {

    private URI uri;

    public NonEmptyURI(URI uri) {
        if (uri == null|| uri.toString().isBlank()) {
            throw new IllegalArgumentException("NonEmptyURI must have at least 1 character (minLength 1)");
        }
        this.uri = uri;
    }

    public URI getNonEmptyURI() {
        return uri;
    }

    public void setNonEmptyURI(URI uri) {

        this.uri = new NonEmptyURI(uri).uri;
    }

}
