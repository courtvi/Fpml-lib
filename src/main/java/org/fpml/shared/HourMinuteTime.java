package org.fpml.shared;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;

/**
 * FpML simpleType {@code HourMinuteTime}: restriction of {@code xsd:time} with the pattern
 * {@code [0-2][0-9]:[0-5][0-9]:00} (hours and minutes, seconds always 00). E.g. {@code 14:15:00}.
 */
public final class HourMinuteTime {

    private static final Pattern PATTERN = Pattern.compile("[0-2][0-9]:[0-5][0-9]:00");

    private LocalTime value;

    public HourMinuteTime(LocalTime value) {
        if (value == null) {
            throw new IllegalArgumentException("HourMinuteTime value must not be null");
        }
        if (value.getSecond() != 0 || value.getNano() != 0) {
            throw new IllegalArgumentException("HourMinuteTime must have no seconds: " + value);
        }
        this.value = value;
    }

    public static HourMinuteTime of(String value) {
        if (value == null) {
            throw new IllegalArgumentException("HourMinuteTime value must not be null");
        }
        String trimmed = value.strip();
        if (!PATTERN.matcher(trimmed).matches()) {
            throw new IllegalArgumentException("Invalid HourMinuteTime format (hh:mm:00 expected): " + value);
        }
        try {
            return new HourMinuteTime(LocalTime.parse(trimmed));
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid HourMinuteTime: " + value);
        }
    }

    public LocalTime getValue() {
        return value;
    }

    public void setValue(LocalTime v) {
        this.value = new HourMinuteTime(v).value;
    }

}
