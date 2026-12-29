package org.fpml.shared;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NonEmptyURITest {

    private static final String MESSAGE = "NonEmptyURI must have at least 1 character (minLength 1)";

    @ParameterizedTest
    @ValueSource(strings = {
            "http://www.fpml.org/coding-scheme/terminating-event",
            "urn:fpml:scheme",
            "a",
            "relative/path"
    })
    void shouldAcceptANonEmptyUri(String value) {
        URI uri = URI.create(value);

        assertThat(new NonEmptyURI(uri).getNonEmptyURI()).isEqualTo(uri);
    }

    @Test
    void shouldRejectNull() {
        assertThatThrownBy(() -> new NonEmptyURI(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
    }

    @Test
    void shouldRejectAnEmptyUri() {
        URI empty = URI.create("");

        assertThatThrownBy(() -> new NonEmptyURI(empty))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
    }

    @Test
    void shouldReplaceTheValue() {
        NonEmptyURI scheme = new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/a"));
        URI other = URI.create("http://www.fpml.org/coding-scheme/b");

        scheme.setNonEmptyURI(other);

        assertThat(scheme.getNonEmptyURI()).isEqualTo(other);
    }

    @Test
    void shouldRejectAnEmptyUriInTheSetterAndKeepThePreviousOne() {
        URI original = URI.create("http://www.fpml.org/coding-scheme/a");
        NonEmptyURI scheme = new NonEmptyURI(original);

        assertThatThrownBy(() -> scheme.setNonEmptyURI(URI.create("")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
        assertThat(scheme.getNonEmptyURI()).isEqualTo(original);
    }

    @Test
    void shouldRejectNullInTheSetterAndKeepThePreviousOne() {
        URI original = URI.create("http://www.fpml.org/coding-scheme/a");
        NonEmptyURI scheme = new NonEmptyURI(original);

        assertThatThrownBy(() -> scheme.setNonEmptyURI(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
        assertThat(scheme.getNonEmptyURI()).isEqualTo(original);
    }
}