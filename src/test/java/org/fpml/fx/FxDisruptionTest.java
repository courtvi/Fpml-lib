package org.fpml.fx;

import org.fpml.SampleValues;
import org.fpml.shared.Currency;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FxDisruptionTest {

    @Test
    void shouldKeepEveryElement() {
        Currency baseCurrency = SampleValues.currency();
        Currency referenceCurrency = SampleValues.currency();
        List<FxDisruptionProvisions> provisions = List.of(SampleValues.fxDisruptionProvisions());

        FxDisruption fxDisruption = new FxDisruption(baseCurrency, referenceCurrency, provisions);

        assertThat(fxDisruption.getBaseCurrency()).isSameAs(baseCurrency);
        assertThat(fxDisruption.getReferenceCurrency()).isSameAs(referenceCurrency);
        assertThat(fxDisruption.getProvisions()).containsExactlyElementsOf(provisions);
    }

    @Test
    void shouldRejectANullBaseCurrency() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxDisruption(null, SampleValues.currency(), List.of(SampleValues.fxDisruptionProvisions())))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("baseCurrency is required");
    }

    @Test
    void shouldRejectANullReferenceCurrency() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxDisruption(SampleValues.currency(), null, List.of(SampleValues.fxDisruptionProvisions())))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("referenceCurrency is required");
    }

    @Test
    void shouldRejectANullProvisions() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxDisruption(SampleValues.currency(), SampleValues.currency(), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one provisions is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        FxDisruption fxDisruption = new FxDisruption(SampleValues.currency(), SampleValues.currency(), List.of(SampleValues.fxDisruptionProvisions()));
        Currency newBaseCurrency = SampleValues.currency();
        Currency newReferenceCurrency = SampleValues.currency();
        List<FxDisruptionProvisions> newProvisions = List.of(SampleValues.fxDisruptionProvisions());

        fxDisruption.setBaseCurrency(newBaseCurrency);
        assertThat(fxDisruption.getBaseCurrency()).isSameAs(newBaseCurrency);
        fxDisruption.setReferenceCurrency(newReferenceCurrency);
        assertThat(fxDisruption.getReferenceCurrency()).isSameAs(newReferenceCurrency);
        fxDisruption.setProvisions(newProvisions);
        assertThat(fxDisruption.getProvisions()).containsExactlyElementsOf(newProvisions);
    }

    @Test
    void shouldRejectANullBaseCurrencyInTheSetterAndKeepThePreviousOne() {
        FxDisruption fxDisruption = new FxDisruption(SampleValues.currency(), SampleValues.currency(), List.of(SampleValues.fxDisruptionProvisions()));
        Currency before = fxDisruption.getBaseCurrency();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> fxDisruption.setBaseCurrency(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("baseCurrency is required");
        assertThat(fxDisruption.getBaseCurrency()).isSameAs(before);
    }

    @Test
    void shouldRejectANullReferenceCurrencyInTheSetterAndKeepThePreviousOne() {
        FxDisruption fxDisruption = new FxDisruption(SampleValues.currency(), SampleValues.currency(), List.of(SampleValues.fxDisruptionProvisions()));
        Currency before = fxDisruption.getReferenceCurrency();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> fxDisruption.setReferenceCurrency(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("referenceCurrency is required");
        assertThat(fxDisruption.getReferenceCurrency()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheProvisions() {
        FxDisruption fxDisruption = new FxDisruption(SampleValues.currency(), SampleValues.currency(), List.of(SampleValues.fxDisruptionProvisions()));

        fxDisruption.setProvisions(null);

        assertThat(fxDisruption.getProvisions()).isEmpty();
    }

    @Test
    void shouldCopyTheProvisions() {
        List<FxDisruptionProvisions> source = new ArrayList<>(List.of(SampleValues.fxDisruptionProvisions()));
        FxDisruption fxDisruption = new FxDisruption(SampleValues.currency(), SampleValues.currency(), source);
        source.add(SampleValues.fxDisruptionProvisions());

        assertThat(fxDisruption.getProvisions()).hasSize(1);
        assertThatThrownBy(() -> fxDisruption.getProvisions().add(SampleValues.fxDisruptionProvisions()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
