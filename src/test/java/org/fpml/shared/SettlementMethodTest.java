package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SettlementMethodTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI settlementMethodScheme = SampleValues.uri();

        SettlementMethod settlementMethod = new SettlementMethod(value, settlementMethodScheme);

        assertThat(settlementMethod.getSettlementMethod()).isSameAs(value);
        assertThat(settlementMethod.getSettlementMethodScheme()).isSameAs(settlementMethodScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        SettlementMethod settlementMethod = new SettlementMethod(SampleValues.scheme(), null);

        assertThat(settlementMethod.getSettlementMethodScheme()).isNull();
    }

    @Test
    void shouldRejectANullSettlementMethod() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new SettlementMethod(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("settlementMethod value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        SettlementMethod settlementMethod = new SettlementMethod(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newSettlementMethodScheme = SampleValues.uri();

        settlementMethod.setSettlementMethod(newValue);
        assertThat(settlementMethod.getSettlementMethod()).isSameAs(newValue);
        settlementMethod.setSettlementMethodScheme(newSettlementMethodScheme);
        assertThat(settlementMethod.getSettlementMethodScheme()).isSameAs(newSettlementMethodScheme);
    }

    @Test
    void shouldRejectANullSettlementMethodInTheSetterAndKeepThePreviousOne() {
        SettlementMethod settlementMethod = new SettlementMethod(SampleValues.scheme(), SampleValues.uri());
        Scheme before = settlementMethod.getSettlementMethod();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> settlementMethod.setSettlementMethod(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("settlementMethod value must not be null");
        assertThat(settlementMethod.getSettlementMethod()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheSettlementMethodScheme() {
        SettlementMethod settlementMethod = new SettlementMethod(SampleValues.scheme(), SampleValues.uri());

        settlementMethod.setSettlementMethodScheme(null);

        assertThat(settlementMethod.getSettlementMethodScheme()).isNull();
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        SettlementMethod settlementMethod = new SettlementMethod(SampleValues.scheme());

        assertThat(settlementMethod.getSettlementMethodScheme().getNonEmptyURI()).isEqualTo(URI.create("http://www.fpml.org/coding-scheme/settlement-method"));
    }

    @Test
    void shouldRejectANullSettlementMethodWithTheShortConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new SettlementMethod(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("settlementMethod value must not be null");
    }
}
