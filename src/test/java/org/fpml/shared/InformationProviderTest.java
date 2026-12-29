package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InformationProviderTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI informationProviderScheme = SampleValues.uri();

        InformationProvider informationProvider = new InformationProvider(value, informationProviderScheme);

        assertThat(informationProvider.getInformationProvider()).isSameAs(value);
        assertThat(informationProvider.getInformationProviderScheme()).isSameAs(informationProviderScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        InformationProvider informationProvider = new InformationProvider(SampleValues.scheme(), null);

        assertThat(informationProvider.getInformationProviderScheme()).isNull();
    }

    @Test
    void shouldRejectANullInformationProvider() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new InformationProvider(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("informationProvider value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        InformationProvider informationProvider = new InformationProvider(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newInformationProviderScheme = SampleValues.uri();

        informationProvider.setInformationProvider(newValue);
        assertThat(informationProvider.getInformationProvider()).isSameAs(newValue);
        informationProvider.setInformationProviderScheme(newInformationProviderScheme);
        assertThat(informationProvider.getInformationProviderScheme()).isSameAs(newInformationProviderScheme);
    }

    @Test
    void shouldRejectANullInformationProviderInTheSetterAndKeepThePreviousOne() {
        InformationProvider informationProvider = new InformationProvider(SampleValues.scheme(), SampleValues.uri());
        Scheme before = informationProvider.getInformationProvider();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> informationProvider.setInformationProvider(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("informationProvider value must not be null");
        assertThat(informationProvider.getInformationProvider()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheInformationProviderScheme() {
        InformationProvider informationProvider = new InformationProvider(SampleValues.scheme(), SampleValues.uri());

        informationProvider.setInformationProviderScheme(null);

        assertThat(informationProvider.getInformationProviderScheme()).isNull();
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        InformationProvider informationProvider = new InformationProvider(SampleValues.scheme());

        assertThat(informationProvider.getInformationProviderScheme().getNonEmptyURI()).isEqualTo(URI.create("http://www.fpml.org/coding-scheme/information-provider"));
    }

    @Test
    void shouldRejectANullInformationProviderWithTheShortConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new InformationProvider(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("informationProvider value must not be null");
    }
}
