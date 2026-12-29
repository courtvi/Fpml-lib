package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StreetAddressTest {

    @Test
    void shouldKeepEveryElement() {
        List<NonEmptyToken> streetLines = List.of(SampleValues.nonEmptyToken());

        StreetAddress streetAddress = new StreetAddress(streetLines);

        assertThat(streetAddress.getStreetLines()).containsExactlyElementsOf(streetLines);
    }

    @Test
    void shouldRejectANullStreetLines() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new StreetAddress(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one streetLine is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        StreetAddress streetAddress = new StreetAddress(List.of(SampleValues.nonEmptyToken()));
        List<NonEmptyToken> newStreetLines = List.of(SampleValues.nonEmptyToken());

        streetAddress.setStreetLines(newStreetLines);
        assertThat(streetAddress.getStreetLines()).containsExactlyElementsOf(newStreetLines);
    }

    @Test
    void shouldRejectANullStreetLinesInTheSetterAndKeepThePreviousOne() {
        StreetAddress streetAddress = new StreetAddress(List.of(SampleValues.nonEmptyToken()));
        List<NonEmptyToken> before = streetAddress.getStreetLines();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> streetAddress.setStreetLines(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one streetLine is required");
        assertThat(streetAddress.getStreetLines()).isSameAs(before);
    }

    @Test
    void shouldCopyTheStreetLines() {
        List<NonEmptyToken> source = new ArrayList<>(List.of(SampleValues.nonEmptyToken()));
        StreetAddress streetAddress = new StreetAddress(source);
        source.add(SampleValues.nonEmptyToken());

        assertThat(streetAddress.getStreetLines()).hasSize(1);
        assertThatThrownBy(() -> streetAddress.getStreetLines().add(SampleValues.nonEmptyToken()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
