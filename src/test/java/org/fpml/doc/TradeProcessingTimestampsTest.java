package org.fpml.doc;

import org.fpml.shared.Scheme;
import org.fpml.xsd.XsdDateTime;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TradeProcessingTimestampsTest {

    private static XsdDateTime dateTime(int hour) {
        return new XsdDateTime(LocalDateTime.of(2026, 12, 29, hour, 0), ZoneOffset.UTC);
    }

    private static TradeTimestamp timestamp() {
        return new TradeTimestamp(new TimestampTypeScheme(new Scheme("Received"), null), dateTime(9));
    }

    @Test
    void shouldBeEmptyWhenCreated() {
        TradeProcessingTimestamps timestamps = new TradeProcessingTimestamps();

        assertThat(timestamps.getOrderEntered()).isNull();
        assertThat(timestamps.getConfirmed()).isNull();
        assertThat(timestamps.getCleared()).isNull();
        assertThat(timestamps.getAllocationsCompleted()).isNull();
        assertThat(timestamps.getTimestamps()).isEmpty();
    }

    @Test
    void shouldKeepEveryDateTime() {
        TradeProcessingTimestamps t = new TradeProcessingTimestamps();
        List<XsdDateTime> values = new ArrayList<>();
        for (int hour = 0; hour < 17; hour++) {
            values.add(dateTime(hour));
        }

        t.setOrderEntered(values.get(0));
        t.setOrderSubmitted(values.get(1));
        t.setPubliclyReported(values.get(2));
        t.setPublicReportAccepted(values.get(3));
        t.setPublicReportUpdated(values.get(4));
        t.setNonpubliclyReported(values.get(5));
        t.setNonpublicReportAccepted(values.get(6));
        t.setNonpublicReportUpdated(values.get(7));
        t.setSubmittedForConfirmation(values.get(8));
        t.setUpdatedForConfirmation(values.get(9));
        t.setConfirmed(values.get(10));
        t.setSubmittedForClearing(values.get(11));
        t.setUpdatedForClearing(values.get(12));
        t.setCleared(values.get(13));
        t.setAllocationsSubmitted(values.get(14));
        t.setAllocationsUpdated(values.get(15));
        t.setAllocationsCompleted(values.get(16));

        assertThat(t.getOrderEntered()).isSameAs(values.get(0));
        assertThat(t.getOrderSubmitted()).isSameAs(values.get(1));
        assertThat(t.getPubliclyReported()).isSameAs(values.get(2));
        assertThat(t.getPublicReportAccepted()).isSameAs(values.get(3));
        assertThat(t.getPublicReportUpdated()).isSameAs(values.get(4));
        assertThat(t.getNonpubliclyReported()).isSameAs(values.get(5));
        assertThat(t.getNonpublicReportAccepted()).isSameAs(values.get(6));
        assertThat(t.getNonpublicReportUpdated()).isSameAs(values.get(7));
        assertThat(t.getSubmittedForConfirmation()).isSameAs(values.get(8));
        assertThat(t.getUpdatedForConfirmation()).isSameAs(values.get(9));
        assertThat(t.getConfirmed()).isSameAs(values.get(10));
        assertThat(t.getSubmittedForClearing()).isSameAs(values.get(11));
        assertThat(t.getUpdatedForClearing()).isSameAs(values.get(12));
        assertThat(t.getCleared()).isSameAs(values.get(13));
        assertThat(t.getAllocationsSubmitted()).isSameAs(values.get(14));
        assertThat(t.getAllocationsUpdated()).isSameAs(values.get(15));
        assertThat(t.getAllocationsCompleted()).isSameAs(values.get(16));
    }

    @Test
    void shouldAcceptNullToRemoveADateTime() {
        TradeProcessingTimestamps t = new TradeProcessingTimestamps();
        t.setConfirmed(dateTime(10));

        t.setConfirmed(null);

        assertThat(t.getConfirmed()).isNull();
    }

    @Test
    void shouldKeepTheOtherTimestamps() {
        TradeProcessingTimestamps t = new TradeProcessingTimestamps();
        TradeTimestamp timestamp = timestamp();

        t.setTimestamps(List.of(timestamp));

        assertThat(t.getTimestamps()).containsExactly(timestamp);
    }

    @Test
    void shouldTurnNullTimestampsIntoAnEmptyList() {
        TradeProcessingTimestamps t = new TradeProcessingTimestamps();
        t.setTimestamps(List.of(timestamp()));

        t.setTimestamps(null);

        assertThat(t.getTimestamps()).isEmpty();
    }

    @Test
    void shouldCopyTheTimestamps() {
        TradeProcessingTimestamps t = new TradeProcessingTimestamps();
        List<TradeTimestamp> source = new ArrayList<>(List.of(timestamp()));

        t.setTimestamps(source);
        source.add(timestamp());

        assertThat(t.getTimestamps()).hasSize(1);
        assertThatThrownBy(() -> t.getTimestamps().add(timestamp()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}