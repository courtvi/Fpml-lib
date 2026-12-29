package org.fpml.shared;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class HourMinuteTimeTest {

    @Test
    void shouldKeepATimeWithoutSeconds() {
        LocalTime time = LocalTime.of(11, 0);

        HourMinuteTime type = new HourMinuteTime(time);

        assertThat(type.getValue()).isSameAs(time);
    }

    @Test
    void shouldRejectANullTime() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new HourMinuteTime(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("HourMinuteTime value must not be null");
    }

    @Test
    void shouldRejectATimeWithSeconds() {
        LocalTime time = LocalTime.of(11, 0, 30);

        assertThatThrownBy(() -> new HourMinuteTime(time))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("HourMinuteTime must have no seconds: 11:00:30");
    }

    @Test
    void shouldRejectATimeWithNanoseconds() {
        LocalTime time = LocalTime.of(11, 0, 0, 1);

        assertThatThrownBy(() -> new HourMinuteTime(time))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("HourMinuteTime must have no seconds");
    }

    @ParameterizedTest
    @ValueSource(strings = {"00:00:00", "11:00:00", "23:59:00", " 09:30:00 "})
    void shouldParseTheLexicalForm(String value) {
        HourMinuteTime type = HourMinuteTime.of(value);

        assertThat(type.getValue()).isEqualTo(LocalTime.parse(value.strip()));
    }

    @ParameterizedTest
    @ValueSource(strings = {"11:00", "11:00:30", "1:00:00", "11:60:00", "aa:bb:00"})
    void shouldRejectAnInvalidLexicalForm(String value) {
        assertThatThrownBy(() -> HourMinuteTime.of(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Invalid HourMinuteTime format (hh:mm:00 expected): " + value);
    }

    @Test
    void shouldRejectAnHourOutOfRange() {
        assertThatThrownBy(() -> HourMinuteTime.of("25:00:00"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Invalid HourMinuteTime: 25:00:00");
    }

    @Test
    void shouldRejectANullLexicalForm() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> HourMinuteTime.of(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("HourMinuteTime value must not be null");
    }

    @Test
    void shouldReplaceTheTime() {
        HourMinuteTime type = new HourMinuteTime(LocalTime.of(11, 0));
        LocalTime other = LocalTime.of(16, 30);

        type.setValue(other);

        assertThat(type.getValue()).isSameAs(other);
    }

    @Test
    void shouldRejectATimeWithSecondsInTheSetterAndKeepThePreviousOne() {
        LocalTime time = LocalTime.of(11, 0);
        HourMinuteTime type = new HourMinuteTime(time);
        LocalTime invalid = LocalTime.of(11, 0, 1);

        assertThatThrownBy(() -> type.setValue(invalid))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("HourMinuteTime must have no seconds: 11:00:01");
        assertThat(type.getValue()).isSameAs(time);
    }
}
