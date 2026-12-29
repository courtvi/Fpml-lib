package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.xsd.Id;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AdjustableDateTest {

    @Test
    void shouldKeepEveryElement() {
        IdentifiedDate unadjustedDate = SampleValues.identifiedDate();
        BusinessDayAdjustments dateAdjustments = SampleValues.businessDayAdjustments();
        IdentifiedDate adjustedDate = SampleValues.identifiedDate();
        Id id = SampleValues.id();

        AdjustableDate adjustableDate = new AdjustableDate(unadjustedDate, dateAdjustments, adjustedDate, id);

        assertThat(adjustableDate.getUnadjustedDate()).isSameAs(unadjustedDate);
        assertThat(adjustableDate.getDateAdjustments()).isSameAs(dateAdjustments);
        assertThat(adjustableDate.getAdjustedDate()).isSameAs(adjustedDate);
        assertThat(adjustableDate.getId()).isSameAs(id);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        AdjustableDate adjustableDate = new AdjustableDate(SampleValues.identifiedDate(), SampleValues.businessDayAdjustments(), null, null);

        assertThat(adjustableDate.getAdjustedDate()).isNull();
        assertThat(adjustableDate.getId()).isNull();
    }

    @Test
    void shouldRejectANullUnadjustedDate() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new AdjustableDate(null, SampleValues.businessDayAdjustments(), SampleValues.identifiedDate(), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("unadjustedDate is required");
    }

    @Test
    void shouldRejectANullDateAdjustments() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new AdjustableDate(SampleValues.identifiedDate(), null, SampleValues.identifiedDate(), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("dateAdjustments is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        AdjustableDate adjustableDate = new AdjustableDate(SampleValues.identifiedDate(), SampleValues.businessDayAdjustments(), SampleValues.identifiedDate(), SampleValues.id());
        IdentifiedDate newUnadjustedDate = SampleValues.identifiedDate();
        BusinessDayAdjustments newDateAdjustments = SampleValues.businessDayAdjustments();
        IdentifiedDate newAdjustedDate = SampleValues.identifiedDate();
        Id newId = SampleValues.id();

        adjustableDate.setUnadjustedDate(newUnadjustedDate);
        assertThat(adjustableDate.getUnadjustedDate()).isSameAs(newUnadjustedDate);
        adjustableDate.setDateAdjustments(newDateAdjustments);
        assertThat(adjustableDate.getDateAdjustments()).isSameAs(newDateAdjustments);
        adjustableDate.setAdjustedDate(newAdjustedDate);
        assertThat(adjustableDate.getAdjustedDate()).isSameAs(newAdjustedDate);
        adjustableDate.setId(newId);
        assertThat(adjustableDate.getId()).isSameAs(newId);
    }

    @Test
    void shouldRejectANullUnadjustedDateInTheSetterAndKeepThePreviousOne() {
        AdjustableDate adjustableDate = new AdjustableDate(SampleValues.identifiedDate(), SampleValues.businessDayAdjustments(), SampleValues.identifiedDate(), SampleValues.id());
        IdentifiedDate before = adjustableDate.getUnadjustedDate();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> adjustableDate.setUnadjustedDate(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("unadjustedDate is required");
        assertThat(adjustableDate.getUnadjustedDate()).isSameAs(before);
    }

    @Test
    void shouldRejectANullDateAdjustmentsInTheSetterAndKeepThePreviousOne() {
        AdjustableDate adjustableDate = new AdjustableDate(SampleValues.identifiedDate(), SampleValues.businessDayAdjustments(), SampleValues.identifiedDate(), SampleValues.id());
        BusinessDayAdjustments before = adjustableDate.getDateAdjustments();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> adjustableDate.setDateAdjustments(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("dateAdjustments is required");
        assertThat(adjustableDate.getDateAdjustments()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheAdjustedDate() {
        AdjustableDate adjustableDate = new AdjustableDate(SampleValues.identifiedDate(), SampleValues.businessDayAdjustments(), SampleValues.identifiedDate(), SampleValues.id());

        adjustableDate.setAdjustedDate(null);

        assertThat(adjustableDate.getAdjustedDate()).isNull();
    }

    @Test
    void shouldRemoveTheId() {
        AdjustableDate adjustableDate = new AdjustableDate(SampleValues.identifiedDate(), SampleValues.businessDayAdjustments(), SampleValues.identifiedDate(), SampleValues.id());

        adjustableDate.setId(null);

        assertThat(adjustableDate.getId()).isNull();
    }
}
