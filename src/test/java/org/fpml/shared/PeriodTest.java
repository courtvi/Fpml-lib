package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.enums.PeriodEnum;
import org.fpml.xsd.Id;
import org.fpml.xsd.XsdInteger;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PeriodTest {

    @Test
    void shouldKeepEveryElement() {
        XsdInteger periodMultiplier = SampleValues.xsdInteger();
        PeriodEnum period = PeriodEnum.D;
        Id id = SampleValues.id();

        Period thePeriod = new Period(periodMultiplier, period, id);

        assertThat(thePeriod.getPeriodMultiplier()).isSameAs(periodMultiplier);
        assertThat(thePeriod.getPeriod()).isSameAs(period);
        assertThat(thePeriod.getId()).isSameAs(id);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        Period thePeriod = new Period(SampleValues.xsdInteger(), PeriodEnum.D, null);

        assertThat(thePeriod.getId()).isNull();
    }

    @Test
    void shouldRejectANullPeriodMultiplier() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Period(null, PeriodEnum.D, SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("periodMultiplier is required");
    }

    @Test
    void shouldRejectANullPeriod() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Period(SampleValues.xsdInteger(), null, SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("period is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        Period thePeriod = new Period(SampleValues.xsdInteger(), PeriodEnum.D, SampleValues.id());
        XsdInteger newPeriodMultiplier = SampleValues.xsdInteger();
        PeriodEnum newPeriod = PeriodEnum.W;
        Id newId = SampleValues.id();

        thePeriod.setPeriodMultiplier(newPeriodMultiplier);
        assertThat(thePeriod.getPeriodMultiplier()).isSameAs(newPeriodMultiplier);
        thePeriod.setPeriod(newPeriod);
        assertThat(thePeriod.getPeriod()).isSameAs(newPeriod);
        thePeriod.setId(newId);
        assertThat(thePeriod.getId()).isSameAs(newId);
    }

    @Test
    void shouldRejectANullPeriodMultiplierInTheSetterAndKeepThePreviousOne() {
        Period thePeriod = new Period(SampleValues.xsdInteger(), PeriodEnum.D, SampleValues.id());
        XsdInteger before = thePeriod.getPeriodMultiplier();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> thePeriod.setPeriodMultiplier(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("periodMultiplier is required");
        assertThat(thePeriod.getPeriodMultiplier()).isSameAs(before);
    }

    @Test
    void shouldRejectANullPeriodInTheSetterAndKeepThePreviousOne() {
        Period thePeriod = new Period(SampleValues.xsdInteger(), PeriodEnum.D, SampleValues.id());
        PeriodEnum before = thePeriod.getPeriod();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> thePeriod.setPeriod(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("period is required");
        assertThat(thePeriod.getPeriod()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheId() {
        Period thePeriod = new Period(SampleValues.xsdInteger(), PeriodEnum.D, SampleValues.id());

        thePeriod.setId(null);

        assertThat(thePeriod.getId()).isNull();
    }
}
