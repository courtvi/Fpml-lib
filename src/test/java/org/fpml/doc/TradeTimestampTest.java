package org.fpml.doc;

import org.fpml.shared.Scheme;
import org.fpml.xsd.XsdDateTime;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TradeTimestampTest {

    private static TimestampTypeScheme type(String code) {
        return new TimestampTypeScheme(new Scheme(code), null);
    }

    private static XsdDateTime dateTime() {
        return new XsdDateTime(LocalDateTime.of(2026, 12, 29, 10, 15), ZoneOffset.UTC);
    }

    @Test
    void shouldKeepTypeAndValue() {
        TimestampTypeScheme type = type("Received");
        XsdDateTime value = dateTime();

        TradeTimestamp timestamp = new TradeTimestamp(type, value);

        assertThat(timestamp.getType()).isSameAs(type);
        assertThat(timestamp.getValue()).isSameAs(value);
    }

    @Test
    void shouldRejectANullType() {
        XsdDateTime value = dateTime();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new TradeTimestamp(null, value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("type is required");
    }

    @Test
    void shouldRejectANullValue() {
        TimestampTypeScheme type = type("Received");
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new TradeTimestamp(type, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("value is required");
    }

    @Test
    void shouldReplaceTypeAndValue() {
        TradeTimestamp timestamp = new TradeTimestamp(type("Received"), dateTime());
        TimestampTypeScheme otherType = type("Sent");
        XsdDateTime otherValue = new XsdDateTime(LocalDateTime.of(2026, 12, 30, 8, 0), ZoneOffset.UTC);

        timestamp.setType(otherType);
        timestamp.setValue(otherValue);

        assertThat(timestamp.getType()).isSameAs(otherType);
        assertThat(timestamp.getValue()).isSameAs(otherValue);
    }

    @Test
    void shouldRejectNullsInTheSettersAndKeepThePreviousValues() {
        TimestampTypeScheme type = type("Received");
        XsdDateTime value = dateTime();
        TradeTimestamp timestamp = new TradeTimestamp(type, value);
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> timestamp.setType(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("type is required");
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> timestamp.setValue(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("value is required");
        assertThat(timestamp.getType()).isSameAs(type);
        assertThat(timestamp.getValue()).isSameAs(value);
    }
}