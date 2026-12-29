package org.fpml.msg;

import org.fpml.SampleValues;
import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MessageAddressTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI messageAddressScheme = SampleValues.uri();

        MessageAddress messageAddress = new MessageAddress(value, messageAddressScheme);

        assertThat(messageAddress.getMessageAddress()).isSameAs(value);
        assertThat(messageAddress.getMessageAddressScheme()).isSameAs(messageAddressScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        MessageAddress messageAddress = new MessageAddress(SampleValues.scheme(), null);

        assertThat(messageAddress.getMessageAddressScheme()).isNull();
    }

    @Test
    void shouldRejectANullMessageAddress() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new MessageAddress(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("messageAddress value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        MessageAddress messageAddress = new MessageAddress(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newMessageAddressScheme = SampleValues.uri();

        messageAddress.setMessageAddress(newValue);
        assertThat(messageAddress.getMessageAddress()).isSameAs(newValue);
        messageAddress.setMessageAddressScheme(newMessageAddressScheme);
        assertThat(messageAddress.getMessageAddressScheme()).isSameAs(newMessageAddressScheme);
    }

    @Test
    void shouldRejectANullMessageAddressInTheSetterAndKeepThePreviousOne() {
        MessageAddress messageAddress = new MessageAddress(SampleValues.scheme(), SampleValues.uri());
        Scheme before = messageAddress.getMessageAddress();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> messageAddress.setMessageAddress(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("messageAddress value must not be null");
        assertThat(messageAddress.getMessageAddress()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheMessageAddressScheme() {
        MessageAddress messageAddress = new MessageAddress(SampleValues.scheme(), SampleValues.uri());

        messageAddress.setMessageAddressScheme(null);

        assertThat(messageAddress.getMessageAddressScheme()).isNull();
    }
}
