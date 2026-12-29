package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SettlementRateOptionTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI settlementRateOptionScheme = SampleValues.uri();

        SettlementRateOption settlementRateOption = new SettlementRateOption(value, settlementRateOptionScheme);

        assertThat(settlementRateOption.getSettlementRateOption()).isSameAs(value);
        assertThat(settlementRateOption.getSettlementRateOptionScheme()).isSameAs(settlementRateOptionScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        SettlementRateOption settlementRateOption = new SettlementRateOption(SampleValues.scheme(), null);

        assertThat(settlementRateOption.getSettlementRateOptionScheme()).isNull();
    }

    @Test
    void shouldRejectANullSettlementRateOption() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new SettlementRateOption(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("settlementRateOption value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        SettlementRateOption settlementRateOption = new SettlementRateOption(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newSettlementRateOptionScheme = SampleValues.uri();

        settlementRateOption.setSettlementRateOption(newValue);
        assertThat(settlementRateOption.getSettlementRateOption()).isSameAs(newValue);
        settlementRateOption.setSettlementRateOptionScheme(newSettlementRateOptionScheme);
        assertThat(settlementRateOption.getSettlementRateOptionScheme()).isSameAs(newSettlementRateOptionScheme);
    }

    @Test
    void shouldRejectANullSettlementRateOptionInTheSetterAndKeepThePreviousOne() {
        SettlementRateOption settlementRateOption = new SettlementRateOption(SampleValues.scheme(), SampleValues.uri());
        Scheme before = settlementRateOption.getSettlementRateOption();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> settlementRateOption.setSettlementRateOption(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("settlementRateOption value must not be null");
        assertThat(settlementRateOption.getSettlementRateOption()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheSettlementRateOptionScheme() {
        SettlementRateOption settlementRateOption = new SettlementRateOption(SampleValues.scheme(), SampleValues.uri());

        settlementRateOption.setSettlementRateOptionScheme(null);

        assertThat(settlementRateOption.getSettlementRateOptionScheme()).isNull();
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        SettlementRateOption settlementRateOption = new SettlementRateOption(SampleValues.scheme());

        assertThat(settlementRateOption.getSettlementRateOptionScheme().getNonEmptyURI()).isEqualTo(URI.create("http://www.fpml.org/coding-scheme/settlement-rate-option"));
    }

    @Test
    void shouldRejectANullSettlementRateOptionWithTheShortConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new SettlementRateOption(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("settlementRateOption value must not be null");
    }
}
