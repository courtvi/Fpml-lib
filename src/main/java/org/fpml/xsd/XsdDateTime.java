package org.fpml.xsd;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * XML Schema built-in type {@code xsd:dateTime}: a date and time, with an optional time zone offset.
 * FpML examples use both forms, e.g. {@code 2001-07-13T08:57:00} and {@code 2001-07-13T08:57:00Z}.
 */
public final class XsdDateTime {

    private static final DateTimeFormatter LEXICAL = DateTimeFormatter.ofPattern("uuuu-MM-dd'T'HH:mm:ss");

    private LocalDateTime dateTime;
    private ZoneOffset offset;

    public XsdDateTime(LocalDateTime dateTime, ZoneOffset offset) {
        if (dateTime == null) {
            throw new IllegalArgumentException("xsd:dateTime value must not be null");
        }
        this.dateTime = dateTime;
        this.offset = offset;
    }

    public static XsdDateTime of(String value) {
        if (value == null) {
            throw new IllegalArgumentException("xsd:dateTime value must not be null");
        }
        String v = value.strip();
        try {
            OffsetDateTime odt = OffsetDateTime.parse(v);
            return new XsdDateTime(odt.toLocalDateTime(), odt.getOffset());
        } catch (DateTimeParseException withoutOffset) {
            try {
                return new XsdDateTime(LocalDateTime.parse(v), null);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid xsd:dateTime: " + value);
            }
        }
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public ZoneOffset getOffset() { return offset; }

    public void setDateTime(LocalDateTime v) {
        if (v == null) {
            throw new IllegalArgumentException("xsd:dateTime value must not be null");
        }
        this.dateTime = v;
    }

    public void setOffset(ZoneOffset v) {
        this.offset = v;
    }

    public void setValue(String lexical) {
        XsdDateTime d = of(lexical);
        this.dateTime = d.dateTime;
        this.offset = d.offset;
    }

    public String getLexical() {
        if (dateTime == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder(LEXICAL.format(dateTime));
        if (dateTime.getNano() != 0) {
            sb.append('.').append(String.format("%09d", dateTime.getNano()).replaceAll("0+$", ""));
        }
        if (offset != null) {
            sb.append(offset.getId());
        }
        return sb.toString();
    }
}
