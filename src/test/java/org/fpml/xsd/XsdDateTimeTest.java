package org.fpml.xsd;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class XsdDateTimeTest {

    private static final LocalDateTime DATE_TIME = LocalDateTime.of(2026, 12, 29, 10, 15, 30);

    @Test
    void shouldKeepTheDateTimeAndTheOffset() {
        XsdDateTime value = new XsdDateTime(DATE_TIME, ZoneOffset.UTC);

        assertThat(value.getDateTime()).isSameAs(DATE_TIME);
        assertThat(value.getOffset()).isSameAs(ZoneOffset.UTC);
    }

    @Test
    void shouldAcceptADateTimeWithoutOffset() {
        XsdDateTime value = new XsdDateTime(DATE_TIME, null);

        assertThat(value.getOffset()).isNull();
    }

    @Test
    void shouldRejectANullDateTime() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new XsdDateTime(null, ZoneOffset.UTC))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("xsd:dateTime value must not be null");
    }

    @Test
    void shouldParseALexicalFormWithAnOffset() {
        XsdDateTime value = XsdDateTime.of("2026-12-29T10:15:30+01:00");

        assertThat(value.getDateTime()).isEqualTo(DATE_TIME);
        assertThat(value.getOffset()).isEqualTo(ZoneOffset.ofHours(1));
    }

    @Test
    void shouldParseALexicalFormInUtc() {
        XsdDateTime value = XsdDateTime.of(" 2026-12-29T10:15:30Z ");

        assertThat(value.getDateTime()).isEqualTo(DATE_TIME);
        assertThat(value.getOffset()).isEqualTo(ZoneOffset.UTC);
    }

    @Test
    void shouldParseALexicalFormWithoutOffset() {
        XsdDateTime value = XsdDateTime.of("2026-12-29T10:15:30");

        assertThat(value.getDateTime()).isEqualTo(DATE_TIME);
        assertThat(value.getOffset()).isNull();
    }

    @ParameterizedTest
    @ValueSource(strings = {"2026-12-29", "29/12/2026 10:15", "2026-13-01T00:00:00", "not a date"})
    void shouldRejectAnInvalidLexicalForm(String value) {
        assertThatThrownBy(() -> XsdDateTime.of(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Invalid xsd:dateTime: " + value);
    }

    @Test
    void shouldRejectANullLexicalForm() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> XsdDateTime.of(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("xsd:dateTime value must not be null");
    }

    @Test
    void shouldWriteTheLexicalForm() {
        assertThat(new XsdDateTime(DATE_TIME, ZoneOffset.UTC).getLexical()).isEqualTo("2026-12-29T10:15:30Z");
        assertThat(new XsdDateTime(DATE_TIME, ZoneOffset.ofHours(1)).getLexical()).isEqualTo("2026-12-29T10:15:30+01:00");
        assertThat(new XsdDateTime(DATE_TIME, null).getLexical()).isEqualTo("2026-12-29T10:15:30");
    }

    @Test
    void shouldWriteTheFractionalSecondsWithoutTrailingZeros() {
        XsdDateTime value = new XsdDateTime(DATE_TIME.withNano(120_000_000), ZoneOffset.UTC);

        assertThat(value.getLexical()).isEqualTo("2026-12-29T10:15:30.12Z");
    }

    @Test
    void shouldReplaceTheDateTimeAndTheOffset() {
        XsdDateTime value = new XsdDateTime(DATE_TIME, ZoneOffset.UTC);
        LocalDateTime other = DATE_TIME.plusDays(1);

        value.setDateTime(other);
        value.setOffset(null);

        assertThat(value.getDateTime()).isSameAs(other);
        assertThat(value.getOffset()).isNull();
    }

    @Test
    void shouldRejectANullDateTimeInTheSetterAndKeepThePreviousOne() {
        XsdDateTime value = new XsdDateTime(DATE_TIME, ZoneOffset.UTC);
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> value.setDateTime(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("xsd:dateTime value must not be null");
        assertThat(value.getDateTime()).isSameAs(DATE_TIME);
    }

    @Test
    void shouldReplaceTheValueFromTheLexicalForm() {
        XsdDateTime value = new XsdDateTime(DATE_TIME, null);

        value.setValue("2027-01-02T08:00:00+02:00");

        assertThat(value.getDateTime()).isEqualTo(LocalDateTime.of(2027, 1, 2, 8, 0));
        assertThat(value.getOffset()).isEqualTo(ZoneOffset.ofHours(2));
    }

    @Test
    void shouldRejectAnInvalidLexicalFormInTheSetterAndKeepThePreviousValue() {
        XsdDateTime value = new XsdDateTime(DATE_TIME, ZoneOffset.UTC);

        assertThatThrownBy(() -> value.setValue("invalid"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Invalid xsd:dateTime: invalid");
        assertThat(value.getDateTime()).isSameAs(DATE_TIME);
        assertThat(value.getOffset()).isSameAs(ZoneOffset.UTC);
    }
}
