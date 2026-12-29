package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OriginatingEventTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI originatingEventScheme = SampleValues.uri();

        OriginatingEvent originatingEvent = new OriginatingEvent(value, originatingEventScheme);

        assertThat(originatingEvent.getOriginatingEvent()).isSameAs(value);
        assertThat(originatingEvent.getOriginatingEventScheme()).isSameAs(originatingEventScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        OriginatingEvent originatingEvent = new OriginatingEvent(SampleValues.scheme(), null);

        assertThat(originatingEvent.getOriginatingEventScheme()).isNull();
    }

    @Test
    void shouldRejectANullOriginatingEvent() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new OriginatingEvent(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("originatingEvent value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        OriginatingEvent originatingEvent = new OriginatingEvent(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newOriginatingEventScheme = SampleValues.uri();

        originatingEvent.setOriginatingEvent(newValue);
        assertThat(originatingEvent.getOriginatingEvent()).isSameAs(newValue);
        originatingEvent.setOriginatingEventScheme(newOriginatingEventScheme);
        assertThat(originatingEvent.getOriginatingEventScheme()).isSameAs(newOriginatingEventScheme);
    }

    @Test
    void shouldRejectANullOriginatingEventInTheSetterAndKeepThePreviousOne() {
        OriginatingEvent originatingEvent = new OriginatingEvent(SampleValues.scheme(), SampleValues.uri());
        Scheme before = originatingEvent.getOriginatingEvent();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> originatingEvent.setOriginatingEvent(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("originatingEvent value must not be null");
        assertThat(originatingEvent.getOriginatingEvent()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheOriginatingEventScheme() {
        OriginatingEvent originatingEvent = new OriginatingEvent(SampleValues.scheme(), SampleValues.uri());

        originatingEvent.setOriginatingEventScheme(null);

        assertThat(originatingEvent.getOriginatingEventScheme()).isNull();
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        OriginatingEvent originatingEvent = new OriginatingEvent(SampleValues.scheme());

        assertThat(originatingEvent.getOriginatingEventScheme().getNonEmptyURI()).isEqualTo(URI.create("http://www.fpml.org/coding-scheme/originating-event"));
    }

    @Test
    void shouldRejectANullOriginatingEventWithTheShortConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new OriginatingEvent(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("originatingEvent value must not be null");
    }
}
