package org.fpml.doc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FpMLVersionTest {

    @ParameterizedTest
    @ValueSource(strings = {"5-0", "5-12", "5-13", "5-999"})
    void shouldAcceptAVersionMatchingThePattern(String value) {
        assertThat(new FpMLVersion(value).getValue()).isEqualTo(value);
    }

    @ParameterizedTest
    @ValueSource(strings = {"4-4", "5-01", "5-1000", "5-", "6-1"})
    void shouldRejectAVersionOutsideThePattern(String value) {
        assertThatThrownBy(() -> new FpMLVersion(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Invalid FpMLVersion");
    }

    @Test
    void shouldRejectANullValue() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FpMLVersion(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("FpMLVersion value must not be null");
    }

    @Test
    void shouldReplaceTheValue() {
        FpMLVersion version = new FpMLVersion("5-13");

        version.setValue("5-12");

        assertThat(version.getValue()).isEqualTo("5-12");
    }
}
