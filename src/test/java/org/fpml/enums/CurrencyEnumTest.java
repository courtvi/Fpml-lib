package org.fpml.enums;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CurrencyEnumTest {

    @Test
    void shouldExposeIsoData() {
        assertThat(CurrencyEnum.EUR.value()).isEqualTo("EUR");
        assertThat(CurrencyEnum.EUR.numericCode()).isEqualTo("978");
        assertThat(CurrencyEnum.EUR.getMinorUnits()).isEqualTo(2);
        assertThat(CurrencyEnum.EUR.currencyName()).isEqualTo("Euro");
    }

    @Test
    void shouldExposeMinorUnitsOfJpyAndBhd() {
        assertThat(CurrencyEnum.JPY.getMinorUnits()).isEqualTo(0);
        assertThat(CurrencyEnum.BHD.getMinorUnits()).isEqualTo(3);
    }

    @Test
    void shouldHaveNoMinorUnitsForGold() {
        assertThat(CurrencyEnum.XAU.getMinorUnits()).isNull();
    }

    @Test
    void shouldParseCode() {
        assertThat(CurrencyEnum.fromValue("USD")).isEqualTo(CurrencyEnum.USD);
        assertThat(CurrencyEnum.isValid("GBP")).isTrue();
    }

    @Test
    void shouldRejectWithdrawnCode() {
        assertThat(CurrencyEnum.isValid("FRF")).isFalse();
        assertThatThrownBy(() -> CurrencyEnum.fromValue("FRF"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Unknown ISO 4217 currency code: FRF");
    }

    @Test
    void shouldBeCaseSensitive() {
        assertThat(CurrencyEnum.isValid("eur")).isFalse();
    }
}
