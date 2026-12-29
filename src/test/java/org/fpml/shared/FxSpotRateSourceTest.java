package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FxSpotRateSourceTest {

    @Test
    void shouldKeepEveryElement() {
        InformationSource primaryRateSource = SampleValues.informationSource();
        InformationSource secondaryRateSource = SampleValues.informationSource();
        BusinessCenterTime fixingTime = SampleValues.businessCenterTime();

        FxSpotRateSource fxSpotRateSource = new FxSpotRateSource(primaryRateSource, secondaryRateSource, fixingTime);

        assertThat(fxSpotRateSource.getPrimaryRateSource()).isSameAs(primaryRateSource);
        assertThat(fxSpotRateSource.getSecondaryRateSource()).isSameAs(secondaryRateSource);
        assertThat(fxSpotRateSource.getFixingTime()).isSameAs(fixingTime);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        FxSpotRateSource fxSpotRateSource = new FxSpotRateSource(SampleValues.informationSource(), null, null);

        assertThat(fxSpotRateSource.getSecondaryRateSource()).isNull();
        assertThat(fxSpotRateSource.getFixingTime()).isNull();
    }

    @Test
    void shouldRejectANullPrimaryRateSource() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxSpotRateSource(null, SampleValues.informationSource(), SampleValues.businessCenterTime()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("primaryRateSource is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        FxSpotRateSource fxSpotRateSource = new FxSpotRateSource(SampleValues.informationSource(), SampleValues.informationSource(), SampleValues.businessCenterTime());
        InformationSource newPrimaryRateSource = SampleValues.informationSource();
        InformationSource newSecondaryRateSource = SampleValues.informationSource();
        BusinessCenterTime newFixingTime = SampleValues.businessCenterTime();

        fxSpotRateSource.setPrimaryRateSource(newPrimaryRateSource);
        assertThat(fxSpotRateSource.getPrimaryRateSource()).isSameAs(newPrimaryRateSource);
        fxSpotRateSource.setSecondaryRateSource(newSecondaryRateSource);
        assertThat(fxSpotRateSource.getSecondaryRateSource()).isSameAs(newSecondaryRateSource);
        fxSpotRateSource.setFixingTime(newFixingTime);
        assertThat(fxSpotRateSource.getFixingTime()).isSameAs(newFixingTime);
    }

    @Test
    void shouldRejectANullPrimaryRateSourceInTheSetterAndKeepThePreviousOne() {
        FxSpotRateSource fxSpotRateSource = new FxSpotRateSource(SampleValues.informationSource(), SampleValues.informationSource(), SampleValues.businessCenterTime());
        InformationSource before = fxSpotRateSource.getPrimaryRateSource();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> fxSpotRateSource.setPrimaryRateSource(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("primaryRateSource is required");
        assertThat(fxSpotRateSource.getPrimaryRateSource()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheSecondaryRateSource() {
        FxSpotRateSource fxSpotRateSource = new FxSpotRateSource(SampleValues.informationSource(), SampleValues.informationSource(), SampleValues.businessCenterTime());

        fxSpotRateSource.setSecondaryRateSource(null);

        assertThat(fxSpotRateSource.getSecondaryRateSource()).isNull();
    }

    @Test
    void shouldRemoveTheFixingTime() {
        FxSpotRateSource fxSpotRateSource = new FxSpotRateSource(SampleValues.informationSource(), SampleValues.informationSource(), SampleValues.businessCenterTime());

        fxSpotRateSource.setFixingTime(null);

        assertThat(fxSpotRateSource.getFixingTime()).isNull();
    }
}
