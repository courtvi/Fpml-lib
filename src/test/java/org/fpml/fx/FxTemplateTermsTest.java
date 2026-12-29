package org.fpml.fx;

import org.fpml.SampleValues;
import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FxTemplateTermsTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI fxTemplateTermsScheme = SampleValues.uri();

        FxTemplateTerms fxTemplateTerms = new FxTemplateTerms(value, fxTemplateTermsScheme);

        assertThat(fxTemplateTerms.getFxTemplateTerms()).isSameAs(value);
        assertThat(fxTemplateTerms.getFxTemplateTermsScheme()).isSameAs(fxTemplateTermsScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        FxTemplateTerms fxTemplateTerms = new FxTemplateTerms(SampleValues.scheme(), null);

        assertThat(fxTemplateTerms.getFxTemplateTermsScheme()).isNull();
    }

    @Test
    void shouldRejectANullFxTemplateTerms() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxTemplateTerms(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("fxTemplateTerms value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        FxTemplateTerms fxTemplateTerms = new FxTemplateTerms(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newFxTemplateTermsScheme = SampleValues.uri();

        fxTemplateTerms.setFxTemplateTerms(newValue);
        assertThat(fxTemplateTerms.getFxTemplateTerms()).isSameAs(newValue);
        fxTemplateTerms.setFxTemplateTermsScheme(newFxTemplateTermsScheme);
        assertThat(fxTemplateTerms.getFxTemplateTermsScheme()).isSameAs(newFxTemplateTermsScheme);
    }

    @Test
    void shouldRejectANullFxTemplateTermsInTheSetterAndKeepThePreviousOne() {
        FxTemplateTerms fxTemplateTerms = new FxTemplateTerms(SampleValues.scheme(), SampleValues.uri());
        Scheme before = fxTemplateTerms.getFxTemplateTerms();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> fxTemplateTerms.setFxTemplateTerms(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("fxTemplateTerms value must not be null");
        assertThat(fxTemplateTerms.getFxTemplateTerms()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheFxTemplateTermsScheme() {
        FxTemplateTerms fxTemplateTerms = new FxTemplateTerms(SampleValues.scheme(), SampleValues.uri());

        fxTemplateTerms.setFxTemplateTermsScheme(null);

        assertThat(fxTemplateTerms.getFxTemplateTermsScheme()).isNull();
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        FxTemplateTerms fxTemplateTerms = new FxTemplateTerms(SampleValues.scheme());

        assertThat(fxTemplateTerms.getFxTemplateTermsScheme().getNonEmptyURI()).isEqualTo(URI.create("http://www.fpml.org/coding-scheme/fx-template-terms"));
    }

    @Test
    void shouldRejectANullFxTemplateTermsWithTheShortConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxTemplateTerms(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("fxTemplateTerms value must not be null");
    }
}
