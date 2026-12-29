package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CountryCodeTest {

    @Test
    void shouldKeepEveryElement() {
        Token value = SampleValues.token();
        NonEmptyURI countryScheme = SampleValues.uri();

        CountryCode countryCode = new CountryCode(value, countryScheme);

        assertThat(countryCode.getCountryCode()).isSameAs(value);
        assertThat(countryCode.getCountryScheme()).isSameAs(countryScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        CountryCode countryCode = new CountryCode(SampleValues.token(), null);

        assertThat(countryCode.getCountryScheme()).isNull();
    }

    @Test
    void shouldRejectANullCountryCode() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new CountryCode(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("countryCode value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        CountryCode countryCode = new CountryCode(SampleValues.token(), SampleValues.uri());
        Token newValue = SampleValues.token();
        NonEmptyURI newCountryScheme = SampleValues.uri();

        countryCode.setCountryCode(newValue);
        assertThat(countryCode.getCountryCode()).isSameAs(newValue);
        countryCode.setCountryScheme(newCountryScheme);
        assertThat(countryCode.getCountryScheme()).isSameAs(newCountryScheme);
    }

    @Test
    void shouldRejectANullCountryCodeInTheSetterAndKeepThePreviousOne() {
        CountryCode countryCode = new CountryCode(SampleValues.token(), SampleValues.uri());
        Token before = countryCode.getCountryCode();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> countryCode.setCountryCode(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("countryCode value must not be null");
        assertThat(countryCode.getCountryCode()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheCountryScheme() {
        CountryCode countryCode = new CountryCode(SampleValues.token(), SampleValues.uri());

        countryCode.setCountryScheme(null);

        assertThat(countryCode.getCountryScheme()).isNull();
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        CountryCode countryCode = new CountryCode(SampleValues.token());

        assertThat(countryCode.getCountryScheme().getNonEmptyURI()).isEqualTo(URI.create("http://www.fpml.org/coding-scheme/external/iso3166"));
    }

    @Test
    void shouldRejectANullCountryCodeWithTheShortConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new CountryCode(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("countryCode value must not be null");
    }
}
