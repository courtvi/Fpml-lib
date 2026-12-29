package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RateSourcePageTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI rateSourcePageScheme = SampleValues.uri();

        RateSourcePage rateSourcePage = new RateSourcePage(value, rateSourcePageScheme);

        assertThat(rateSourcePage.getRateSourcePage()).isSameAs(value);
        assertThat(rateSourcePage.getRateSourcePageScheme()).isSameAs(rateSourcePageScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        RateSourcePage rateSourcePage = new RateSourcePage(SampleValues.scheme(), null);

        assertThat(rateSourcePage.getRateSourcePageScheme()).isNull();
    }

    @Test
    void shouldRejectANullRateSourcePage() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new RateSourcePage(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("rateSourcePage value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        RateSourcePage rateSourcePage = new RateSourcePage(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newRateSourcePageScheme = SampleValues.uri();

        rateSourcePage.setRateSourcePage(newValue);
        assertThat(rateSourcePage.getRateSourcePage()).isSameAs(newValue);
        rateSourcePage.setRateSourcePageScheme(newRateSourcePageScheme);
        assertThat(rateSourcePage.getRateSourcePageScheme()).isSameAs(newRateSourcePageScheme);
    }

    @Test
    void shouldRejectANullRateSourcePageInTheSetterAndKeepThePreviousOne() {
        RateSourcePage rateSourcePage = new RateSourcePage(SampleValues.scheme(), SampleValues.uri());
        Scheme before = rateSourcePage.getRateSourcePage();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> rateSourcePage.setRateSourcePage(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("rateSourcePage value must not be null");
        assertThat(rateSourcePage.getRateSourcePage()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheRateSourcePageScheme() {
        RateSourcePage rateSourcePage = new RateSourcePage(SampleValues.scheme(), SampleValues.uri());

        rateSourcePage.setRateSourcePageScheme(null);

        assertThat(rateSourcePage.getRateSourcePageScheme()).isNull();
    }
}
