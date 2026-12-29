package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InformationSourceTest {

    @Test
    void shouldKeepEveryElement() {
        InformationProvider rateSource = SampleValues.informationProvider();
        RateSourcePage rateSourcePage = SampleValues.rateSourcePage();
        NonEmptyToken rateSourcePageHeading = new NonEmptyToken("Heading");

        InformationSource informationSource = new InformationSource(rateSource, rateSourcePage, rateSourcePageHeading);

        assertThat(informationSource.getRateSource()).isSameAs(rateSource);
        assertThat(informationSource.getRateSourcePage()).isSameAs(rateSourcePage);
        assertThat(informationSource.getRateSourcePageHeading()).isNotNull();
        assertThat(informationSource.getRateSourcePageHeading()).isSameAs(rateSourcePageHeading);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        InformationSource informationSource = new InformationSource(SampleValues.informationProvider(), null, null);

        assertThat(informationSource.getRateSourcePage()).isNull();
        assertThat(informationSource.getRateSourcePageHeading()).isNull();
    }

    @Test
    void shouldRejectANullRateSource() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new InformationSource(null, SampleValues.rateSourcePage(), new NonEmptyToken("Heading")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("rateSource is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        InformationSource informationSource = new InformationSource(SampleValues.informationProvider(), SampleValues.rateSourcePage(), new NonEmptyToken("Heading"));
        InformationProvider newRateSource = SampleValues.informationProvider();
        RateSourcePage newRateSourcePage = SampleValues.rateSourcePage();
        NonEmptyToken newRateSourcePageHeading = SampleValues.nonEmptyToken();

        informationSource.setRateSource(newRateSource);
        assertThat(informationSource.getRateSource()).isSameAs(newRateSource);
        informationSource.setRateSourcePage(newRateSourcePage);
        assertThat(informationSource.getRateSourcePage()).isSameAs(newRateSourcePage);
        informationSource.setRateSourcePageHeading(newRateSourcePageHeading);
        assertThat(informationSource.getRateSourcePageHeading()).isSameAs(newRateSourcePageHeading);
    }

    @Test
    void shouldRejectANullRateSourceInTheSetterAndKeepThePreviousOne() {
        InformationSource informationSource = new InformationSource(SampleValues.informationProvider(), SampleValues.rateSourcePage(), new NonEmptyToken("Heading"));
        InformationProvider before = informationSource.getRateSource();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> informationSource.setRateSource(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("rateSource is required");
        assertThat(informationSource.getRateSource()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheRateSourcePage() {
        InformationSource informationSource = new InformationSource(SampleValues.informationProvider(), SampleValues.rateSourcePage(), new NonEmptyToken("Heading"));

        informationSource.setRateSourcePage(null);

        assertThat(informationSource.getRateSourcePage()).isNull();
    }

    @Test
    void shouldRemoveTheRateSourcePageHeading() {
        InformationSource informationSource = new InformationSource(SampleValues.informationProvider(), SampleValues.rateSourcePage(), new NonEmptyToken("Heading"));

        informationSource.setRateSourcePageHeading(null);

        assertThat(informationSource.getRateSourcePageHeading()).isNull();
    }
}
