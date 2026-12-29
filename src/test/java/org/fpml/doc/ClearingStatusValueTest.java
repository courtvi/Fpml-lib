package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ClearingStatusValueTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI clearingStatusScheme = SampleValues.uri();

        ClearingStatusValue clearingStatusValue = new ClearingStatusValue(value, clearingStatusScheme);

        assertThat(clearingStatusValue.getClearingStatusValue()).isSameAs(value);
        assertThat(clearingStatusValue.getClearingStatusScheme()).isSameAs(clearingStatusScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        ClearingStatusValue clearingStatusValue = new ClearingStatusValue(SampleValues.scheme(), null);

        assertThat(clearingStatusValue.getClearingStatusScheme()).isNull();
    }

    @Test
    void shouldRejectANullClearingStatusValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ClearingStatusValue(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("clearingStatusValue value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        ClearingStatusValue clearingStatusValue = new ClearingStatusValue(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newClearingStatusScheme = SampleValues.uri();

        clearingStatusValue.setClearingStatusValue(newValue);
        assertThat(clearingStatusValue.getClearingStatusValue()).isSameAs(newValue);
        clearingStatusValue.setClearingStatusScheme(newClearingStatusScheme);
        assertThat(clearingStatusValue.getClearingStatusScheme()).isSameAs(newClearingStatusScheme);
    }

    @Test
    void shouldRejectANullClearingStatusValueInTheSetterAndKeepThePreviousOne() {
        ClearingStatusValue clearingStatusValue = new ClearingStatusValue(SampleValues.scheme(), SampleValues.uri());
        Scheme before = clearingStatusValue.getClearingStatusValue();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> clearingStatusValue.setClearingStatusValue(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("clearingStatusValue value must not be null");
        assertThat(clearingStatusValue.getClearingStatusValue()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheClearingStatusScheme() {
        ClearingStatusValue clearingStatusValue = new ClearingStatusValue(SampleValues.scheme(), SampleValues.uri());

        clearingStatusValue.setClearingStatusScheme(null);

        assertThat(clearingStatusValue.getClearingStatusScheme()).isNull();
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        ClearingStatusValue clearingStatusValue = new ClearingStatusValue(SampleValues.scheme());

        assertThat(clearingStatusValue.getClearingStatusScheme().getNonEmptyURI()).isEqualTo(URI.create("http://www.fpml.org/coding-scheme/clearing-status"));
    }

    @Test
    void shouldRejectANullClearingStatusValueWithTheShortConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ClearingStatusValue(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("clearingStatusValue value must not be null");
    }
}
