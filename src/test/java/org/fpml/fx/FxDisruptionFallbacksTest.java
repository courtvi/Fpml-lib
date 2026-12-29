package org.fpml.fx;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FxDisruptionFallbacksTest {

    @Test
    void shouldKeepEveryElement() {
        List<FxDisruptionFallback> fallbacks = List.of(SampleValues.fxDisruptionFallback());

        FxDisruptionFallbacks fxDisruptionFallbacks = new FxDisruptionFallbacks(fallbacks);

        assertThat(fxDisruptionFallbacks.getFxDisruptionFallbacks()).containsExactlyElementsOf(fallbacks);
    }

    @Test
    void shouldRejectANullFallbacks() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxDisruptionFallbacks(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one fxDisruptionFallback is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        FxDisruptionFallbacks fxDisruptionFallbacks = new FxDisruptionFallbacks(List.of(SampleValues.fxDisruptionFallback()));
        List<FxDisruptionFallback> newFallbacks = List.of(SampleValues.fxDisruptionFallback());

        fxDisruptionFallbacks.setFxDisruptionFallbacks(newFallbacks);
        assertThat(fxDisruptionFallbacks.getFxDisruptionFallbacks()).containsExactlyElementsOf(newFallbacks);
    }

    @Test
    void shouldRejectANullFallbacksInTheSetterAndKeepThePreviousOne() {
        FxDisruptionFallbacks fxDisruptionFallbacks = new FxDisruptionFallbacks(List.of(SampleValues.fxDisruptionFallback()));
        List<FxDisruptionFallback> before = fxDisruptionFallbacks.getFxDisruptionFallbacks();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> fxDisruptionFallbacks.setFxDisruptionFallbacks(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one fxDisruptionFallback is required");
        assertThat(fxDisruptionFallbacks.getFxDisruptionFallbacks()).isSameAs(before);
    }

    @Test
    void shouldCopyTheFallbacks() {
        List<FxDisruptionFallback> source = new ArrayList<>(List.of(SampleValues.fxDisruptionFallback()));
        FxDisruptionFallbacks fxDisruptionFallbacks = new FxDisruptionFallbacks(source);
        source.add(SampleValues.fxDisruptionFallback());

        assertThat(fxDisruptionFallbacks.getFxDisruptionFallbacks()).hasSize(1);
        assertThatThrownBy(() -> fxDisruptionFallbacks.getFxDisruptionFallbacks().add(SampleValues.fxDisruptionFallback()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
