package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FxInformationSourceTest {

    @Test
    void shouldKeepEveryElement() {
        InformationProvider rateSource = SampleValues.informationProvider();
        RateSourcePage rateSourcePage = SampleValues.rateSourcePage();
        NonEmptyToken rateSourcePageHeading = new NonEmptyToken("Heading");
        BusinessCenterTime fixingTime = SampleValues.businessCenterTime();

        FxInformationSource fxInformationSource = new FxInformationSource(rateSource, rateSourcePage, rateSourcePageHeading, fixingTime);

        assertThat(fxInformationSource.getRateSource()).isSameAs(rateSource);
        assertThat(fxInformationSource.getRateSourcePage()).isSameAs(rateSourcePage);
        assertThat(fxInformationSource.getRateSourcePageHeading()).isSameAs(rateSourcePageHeading);
        assertThat(fxInformationSource.getFixingTime()).isSameAs(fixingTime);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        FxInformationSource fxInformationSource = new FxInformationSource(SampleValues.informationProvider(), null, null, null);

        assertThat(fxInformationSource.getRateSourcePage()).isNull();
        assertThat(fxInformationSource.getRateSourcePageHeading()).isNull();
        assertThat(fxInformationSource.getFixingTime()).isNull();
    }

    @Test
    void shouldRejectANullRateSource() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxInformationSource(null, SampleValues.rateSourcePage(), new NonEmptyToken("Heading"), SampleValues.businessCenterTime()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("rateSource is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        FxInformationSource fxInformationSource = new FxInformationSource(SampleValues.informationProvider(), SampleValues.rateSourcePage(), new NonEmptyToken("Heading"), SampleValues.businessCenterTime());
        InformationProvider newRateSource = SampleValues.informationProvider();
        RateSourcePage newRateSourcePage = SampleValues.rateSourcePage();
        NonEmptyToken newRateSourcePageHeading = SampleValues.nonEmptyToken();
        BusinessCenterTime newFixingTime = SampleValues.businessCenterTime();

        fxInformationSource.setRateSource(newRateSource);
        assertThat(fxInformationSource.getRateSource()).isSameAs(newRateSource);
        fxInformationSource.setRateSourcePage(newRateSourcePage);
        assertThat(fxInformationSource.getRateSourcePage()).isSameAs(newRateSourcePage);
        fxInformationSource.setRateSourcePageHeading(newRateSourcePageHeading);
        assertThat(fxInformationSource.getRateSourcePageHeading()).isSameAs(newRateSourcePageHeading);
        fxInformationSource.setFixingTime(newFixingTime);
        assertThat(fxInformationSource.getFixingTime()).isSameAs(newFixingTime);
    }

    @Test
    void shouldRejectANullRateSourceInTheSetterAndKeepThePreviousOne() {
        FxInformationSource fxInformationSource = new FxInformationSource(SampleValues.informationProvider(), SampleValues.rateSourcePage(), new NonEmptyToken("Heading"), SampleValues.businessCenterTime());
        InformationProvider before = fxInformationSource.getRateSource();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> fxInformationSource.setRateSource(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("rateSource is required");
        assertThat(fxInformationSource.getRateSource()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheRateSourcePage() {
        FxInformationSource fxInformationSource = new FxInformationSource(SampleValues.informationProvider(), SampleValues.rateSourcePage(), new NonEmptyToken("Heading"), SampleValues.businessCenterTime());

        fxInformationSource.setRateSourcePage(null);

        assertThat(fxInformationSource.getRateSourcePage()).isNull();
    }

    @Test
    void shouldRemoveTheRateSourcePageHeading() {
        FxInformationSource fxInformationSource = new FxInformationSource(SampleValues.informationProvider(), SampleValues.rateSourcePage(), new NonEmptyToken("Heading"), SampleValues.businessCenterTime());

        fxInformationSource.setRateSourcePageHeading(null);

        assertThat(fxInformationSource.getRateSourcePageHeading()).isNull();
    }

    @Test
    void shouldRemoveTheFixingTime() {
        FxInformationSource fxInformationSource = new FxInformationSource(SampleValues.informationProvider(), SampleValues.rateSourcePage(), new NonEmptyToken("Heading"), SampleValues.businessCenterTime());

        fxInformationSource.setFixingTime(null);

        assertThat(fxInformationSource.getFixingTime()).isNull();
    }
}
