package org.fpml.msg;

import org.fpml.SampleValues;
import org.fpml.shared.NonEmptyScheme;
import org.fpml.shared.NonEmptyURI;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CorrelationIdTest {

    @Test
    void shouldKeepEveryElement() {
        NonEmptyScheme value = SampleValues.nonEmptyScheme();
        NonEmptyURI correlationIdScheme = SampleValues.uri();

        CorrelationId correlationId = new CorrelationId(value, correlationIdScheme);

        assertThat(correlationId.getCorrelationId()).isSameAs(value);
        assertThat(correlationId.getCorrelationIdScheme()).isSameAs(correlationIdScheme);
    }

    @Test
    void shouldRejectANullCorrelationId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new CorrelationId(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("correlationId value must not be null");
    }

    @Test
    void shouldRejectANullCorrelationIdScheme() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new CorrelationId(SampleValues.nonEmptyScheme(), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("correlationIdScheme is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        CorrelationId correlationId = new CorrelationId(SampleValues.nonEmptyScheme(), SampleValues.uri());
        NonEmptyScheme newValue = SampleValues.nonEmptyScheme();
        NonEmptyURI newCorrelationIdScheme = SampleValues.uri();

        correlationId.setCorrelationId(newValue);
        assertThat(correlationId.getCorrelationId()).isSameAs(newValue);
        correlationId.setCorrelationIdScheme(newCorrelationIdScheme);
        assertThat(correlationId.getCorrelationIdScheme()).isSameAs(newCorrelationIdScheme);
    }

    @Test
    void shouldRejectANullCorrelationIdInTheSetterAndKeepThePreviousOne() {
        CorrelationId correlationId = new CorrelationId(SampleValues.nonEmptyScheme(), SampleValues.uri());
        NonEmptyScheme before = correlationId.getCorrelationId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> correlationId.setCorrelationId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("correlationId value must not be null");
        assertThat(correlationId.getCorrelationId()).isSameAs(before);
    }

    @Test
    void shouldRejectANullCorrelationIdSchemeInTheSetterAndKeepThePreviousOne() {
        CorrelationId correlationId = new CorrelationId(SampleValues.nonEmptyScheme(), SampleValues.uri());
        NonEmptyURI before = correlationId.getCorrelationIdScheme();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> correlationId.setCorrelationIdScheme(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("correlationIdScheme is required");
        assertThat(correlationId.getCorrelationIdScheme()).isSameAs(before);
    }
}
