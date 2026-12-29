package org.fpml.shared;

import java.util.List;
/**
 * FpML complexType {@code StreetAddress} (fpml-shared): {@code streetLine} 1..n of type {@code NonEmptyToken}.
 */
public final class StreetAddress {

    private List<NonEmptyToken> streetLines;

    public StreetAddress(List<NonEmptyToken> streetLines) {
        if (streetLines == null || streetLines.isEmpty()) {
            throw new IllegalArgumentException("at least one streetLine is required");
        }
        this.streetLines = List.copyOf(streetLines);
    }

    public List<NonEmptyToken> getStreetLines() {
        return streetLines;
    }

    public void setStreetLines(List<NonEmptyToken> v) {
        this.streetLines = new StreetAddress(v).streetLines;
    }

}
