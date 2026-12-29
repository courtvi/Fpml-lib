package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.xsd.Id;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class IdentifiedDateTest {

    @Test
    void shouldKeepEveryElement() {
        LocalDate value = LocalDate.of(2026, 12, 30);
        Id id = SampleValues.id();

        IdentifiedDate identifiedDate = new IdentifiedDate(value, id);

        assertThat(identifiedDate.getValue()).isSameAs(value);
        assertThat(identifiedDate.getId()).isSameAs(id);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        IdentifiedDate identifiedDate = new IdentifiedDate(LocalDate.of(2026, 12, 30), null);

        assertThat(identifiedDate.getId()).isNull();
    }

    @Test
    void shouldRejectANullIdentifiedDate() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new IdentifiedDate(null, SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("IdentifiedDate value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        IdentifiedDate identifiedDate = new IdentifiedDate(LocalDate.of(2026, 12, 30), SampleValues.id());
        LocalDate newValue = LocalDate.of(2026, 12, 31);
        Id newId = SampleValues.id();

        identifiedDate.setValue(newValue);
        assertThat(identifiedDate.getValue()).isSameAs(newValue);
        identifiedDate.setId(newId);
        assertThat(identifiedDate.getId()).isSameAs(newId);
    }

    @Test
    void shouldRejectANullIdentifiedDateInTheSetterAndKeepThePreviousOne() {
        IdentifiedDate identifiedDate = new IdentifiedDate(LocalDate.of(2026, 12, 30), SampleValues.id());
        LocalDate before = identifiedDate.getValue();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> identifiedDate.setValue(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("IdentifiedDate value must not be null");
        assertThat(identifiedDate.getValue()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheId() {
        IdentifiedDate identifiedDate = new IdentifiedDate(LocalDate.of(2026, 12, 30), SampleValues.id());

        identifiedDate.setId(null);

        assertThat(identifiedDate.getId()).isNull();
    }
}
