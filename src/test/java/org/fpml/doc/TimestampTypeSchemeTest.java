package org.fpml.doc;

import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;

import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TimestampTypeSchemeTest {

    private static final String MESSAGE = "timestampTypeScheme value must not be null";
    private static final URI SCHEME = URI.create("http://www.example.com/coding-scheme/timestamp-type");

    @Test
    void shouldKeepTheValueAndTheScheme() {
        TimestampTypeScheme type = new TimestampTypeScheme(new Scheme("Received"), new NonEmptyURI(SCHEME));

        assertThat(type.getTimestampTypeScheme().getValue()).isEqualTo("Received");
        assertThat(type.getTimestampScheme().getNonEmptyURI()).isEqualTo(SCHEME);
    }

    @Test
    void shouldHaveNoSchemeWhenNoneIsGiven() {
        TimestampTypeScheme type = new TimestampTypeScheme(new Scheme("Received"), null);

        assertThat(type.getTimestampScheme()).isNull();
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new TimestampTypeScheme(null, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
    }

    @Test
    void shouldReplaceTheValue() {
        TimestampTypeScheme type = new TimestampTypeScheme(new Scheme("Received"), null);

        type.setTimestampTypeScheme(new Scheme("Sent"));

        assertThat(type.getTimestampTypeScheme().getValue()).isEqualTo("Sent");
    }

    @Test
    void shouldRejectANullValueInTheSetterAndKeepThePreviousOne() {
        TimestampTypeScheme type = new TimestampTypeScheme(new Scheme("Received"), null);
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> type.setTimestampTypeScheme(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
        assertThat(type.getTimestampTypeScheme().getValue()).isEqualTo("Received");
    }

    @Test
    void shouldReplaceAndRemoveTheScheme() {
        TimestampTypeScheme type = new TimestampTypeScheme(new Scheme("Received"), null);

        type.setTimestampScheme(new NonEmptyURI(SCHEME));
        assertThat(type.getTimestampScheme().getNonEmptyURI()).isEqualTo(SCHEME);

        type.setTimestampScheme(null);
        assertThat(type.getTimestampScheme()).isNull();
    }
}