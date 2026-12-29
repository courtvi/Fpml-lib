package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ReasonCodeTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI reasonCodeScheme = SampleValues.uri();

        ReasonCode reasonCode = new ReasonCode(value, reasonCodeScheme);

        assertThat(reasonCode.getReasonCode()).isSameAs(value);
        assertThat(reasonCode.getReasonCodeScheme()).isSameAs(reasonCodeScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        ReasonCode reasonCode = new ReasonCode(SampleValues.scheme(), null);

        assertThat(reasonCode.getReasonCodeScheme()).isNull();
    }

    @Test
    void shouldRejectANullReasonCode() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ReasonCode(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("reasonCode value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        ReasonCode reasonCode = new ReasonCode(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newReasonCodeScheme = SampleValues.uri();

        reasonCode.setReasonCode(newValue);
        assertThat(reasonCode.getReasonCode()).isSameAs(newValue);
        reasonCode.setReasonCodeScheme(newReasonCodeScheme);
        assertThat(reasonCode.getReasonCodeScheme()).isSameAs(newReasonCodeScheme);
    }

    @Test
    void shouldRejectANullReasonCodeInTheSetterAndKeepThePreviousOne() {
        ReasonCode reasonCode = new ReasonCode(SampleValues.scheme(), SampleValues.uri());
        Scheme before = reasonCode.getReasonCode();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> reasonCode.setReasonCode(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("reasonCode value must not be null");
        assertThat(reasonCode.getReasonCode()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheReasonCodeScheme() {
        ReasonCode reasonCode = new ReasonCode(SampleValues.scheme(), SampleValues.uri());

        reasonCode.setReasonCodeScheme(null);

        assertThat(reasonCode.getReasonCodeScheme()).isNull();
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        ReasonCode reasonCode = new ReasonCode(SampleValues.scheme());

        assertThat(reasonCode.getReasonCodeScheme().getNonEmptyURI()).isEqualTo(URI.create("http://www.fpml.org/coding-scheme/reason-code"));
    }

    @Test
    void shouldRejectANullReasonCodeWithTheShortConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ReasonCode(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("reasonCode value must not be null");
    }
}
