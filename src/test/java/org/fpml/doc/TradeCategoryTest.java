package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TradeCategoryTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI categoryScheme = SampleValues.uri();

        TradeCategory tradeCategory = new TradeCategory(value, categoryScheme);

        assertThat(tradeCategory.getTradeCategory()).isSameAs(value);
        assertThat(tradeCategory.getCategoryScheme()).isSameAs(categoryScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        TradeCategory tradeCategory = new TradeCategory(SampleValues.scheme(), null);

        assertThat(tradeCategory.getCategoryScheme()).isNull();
    }

    @Test
    void shouldRejectANullTradeCategory() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new TradeCategory(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("tradeCategory value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        TradeCategory tradeCategory = new TradeCategory(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newCategoryScheme = SampleValues.uri();

        tradeCategory.setTradeCategory(newValue);
        assertThat(tradeCategory.getTradeCategory()).isSameAs(newValue);
        tradeCategory.setCategoryScheme(newCategoryScheme);
        assertThat(tradeCategory.getCategoryScheme()).isSameAs(newCategoryScheme);
    }

    @Test
    void shouldRejectANullTradeCategoryInTheSetterAndKeepThePreviousOne() {
        TradeCategory tradeCategory = new TradeCategory(SampleValues.scheme(), SampleValues.uri());
        Scheme before = tradeCategory.getTradeCategory();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> tradeCategory.setTradeCategory(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("tradeCategory value must not be null");
        assertThat(tradeCategory.getTradeCategory()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheCategoryScheme() {
        TradeCategory tradeCategory = new TradeCategory(SampleValues.scheme(), SampleValues.uri());

        tradeCategory.setCategoryScheme(null);

        assertThat(tradeCategory.getCategoryScheme()).isNull();
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        TradeCategory tradeCategory = new TradeCategory(SampleValues.scheme());

        assertThat(tradeCategory.getCategoryScheme().getNonEmptyURI()).isEqualTo(URI.create("http://www.fpml.org/coding-scheme/org-type-category"));
    }

    @Test
    void shouldRejectANullTradeCategoryWithTheShortConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new TradeCategory(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("tradeCategory value must not be null");
    }
}
