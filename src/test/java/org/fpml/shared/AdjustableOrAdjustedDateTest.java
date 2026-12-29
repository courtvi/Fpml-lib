package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.xsd.Id;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AdjustableOrAdjustedDateTest {

    @Test
    void shouldKeepEveryElement() {
        IdentifiedDate unadjustedDate = SampleValues.identifiedDate();
        BusinessDayAdjustments dateAdjustments = SampleValues.businessDayAdjustments();
        IdentifiedDate adjustedDate = SampleValues.identifiedDate();
        Id id = SampleValues.id();

        AdjustableOrAdjustedDate adjustableOrAdjustedDate = new AdjustableOrAdjustedDate(unadjustedDate, dateAdjustments, adjustedDate, id);

        assertThat(adjustableOrAdjustedDate.getUnadjustedDate()).isSameAs(unadjustedDate);
        assertThat(adjustableOrAdjustedDate.getDateAdjustments()).isSameAs(dateAdjustments);
        assertThat(adjustableOrAdjustedDate.getAdjustedDate()).isSameAs(adjustedDate);
        assertThat(adjustableOrAdjustedDate.getId()).isSameAs(id);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        AdjustableOrAdjustedDate adjustableOrAdjustedDate = new AdjustableOrAdjustedDate(SampleValues.identifiedDate(), SampleValues.businessDayAdjustments(), null, null);

        assertThat(adjustableOrAdjustedDate.getAdjustedDate()).isNull();
        assertThat(adjustableOrAdjustedDate.getId()).isNull();
    }

    @Test
    void shouldRejectANullUnadjustedDate() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new AdjustableOrAdjustedDate(null, SampleValues.businessDayAdjustments(), SampleValues.identifiedDate(), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("unadjustedDate and dateAdjustments are required together");
    }

    @Test
    void shouldRejectANullDateAdjustments() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new AdjustableOrAdjustedDate(SampleValues.identifiedDate(), null, SampleValues.identifiedDate(), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("unadjustedDate and dateAdjustments are required together");
    }

    @Test
    void shouldReplaceEveryElement() {
        AdjustableOrAdjustedDate adjustableOrAdjustedDate = new AdjustableOrAdjustedDate(SampleValues.identifiedDate(), SampleValues.businessDayAdjustments(), SampleValues.identifiedDate(), SampleValues.id());
        IdentifiedDate newUnadjustedDate = SampleValues.identifiedDate();
        BusinessDayAdjustments newDateAdjustments = SampleValues.businessDayAdjustments();
        IdentifiedDate newAdjustedDate = SampleValues.identifiedDate();
        Id newId = SampleValues.id();

        adjustableOrAdjustedDate.setUnadjustedDate(newUnadjustedDate);
        assertThat(adjustableOrAdjustedDate.getUnadjustedDate()).isSameAs(newUnadjustedDate);
        adjustableOrAdjustedDate.setDateAdjustments(newDateAdjustments);
        assertThat(adjustableOrAdjustedDate.getDateAdjustments()).isSameAs(newDateAdjustments);
        adjustableOrAdjustedDate.setAdjustedDate(newAdjustedDate);
        assertThat(adjustableOrAdjustedDate.getAdjustedDate()).isSameAs(newAdjustedDate);
        adjustableOrAdjustedDate.setId(newId);
        assertThat(adjustableOrAdjustedDate.getId()).isSameAs(newId);
    }

    @Test
    void shouldRemoveTheUnadjustedDate() {
        AdjustableOrAdjustedDate adjustableOrAdjustedDate = new AdjustableOrAdjustedDate(SampleValues.identifiedDate(), SampleValues.businessDayAdjustments(), SampleValues.identifiedDate(), SampleValues.id());

        adjustableOrAdjustedDate.setUnadjustedDate(null);

        assertThat(adjustableOrAdjustedDate.getUnadjustedDate()).isNull();
    }

    @Test
    void shouldRemoveTheDateAdjustments() {
        AdjustableOrAdjustedDate adjustableOrAdjustedDate = new AdjustableOrAdjustedDate(SampleValues.identifiedDate(), SampleValues.businessDayAdjustments(), SampleValues.identifiedDate(), SampleValues.id());

        adjustableOrAdjustedDate.setDateAdjustments(null);

        assertThat(adjustableOrAdjustedDate.getDateAdjustments()).isNull();
    }

    @Test
    void shouldRemoveTheAdjustedDate() {
        AdjustableOrAdjustedDate adjustableOrAdjustedDate = new AdjustableOrAdjustedDate(SampleValues.identifiedDate(), SampleValues.businessDayAdjustments(), SampleValues.identifiedDate(), SampleValues.id());

        adjustableOrAdjustedDate.setAdjustedDate(null);

        assertThat(adjustableOrAdjustedDate.getAdjustedDate()).isNull();
    }

    @Test
    void shouldRemoveTheId() {
        AdjustableOrAdjustedDate adjustableOrAdjustedDate = new AdjustableOrAdjustedDate(SampleValues.identifiedDate(), SampleValues.businessDayAdjustments(), SampleValues.identifiedDate(), SampleValues.id());

        adjustableOrAdjustedDate.setId(null);

        assertThat(adjustableOrAdjustedDate.getId()).isNull();
    }
}
