package org.fpml.msg;

import org.fpml.SampleValues;
import org.fpml.shared.NonEmptyScheme;
import org.fpml.shared.NonEmptyURI;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MessageIdTest {

    @Test
    void shouldKeepEveryElement() {
        NonEmptyScheme value = SampleValues.nonEmptyScheme();
        NonEmptyURI messageIdScheme = SampleValues.uri();

        MessageId messageId = new MessageId(value, messageIdScheme);

        assertThat(messageId.getMessageId()).isSameAs(value);
        assertThat(messageId.getMessageIdScheme()).isSameAs(messageIdScheme);
    }

    @Test
    void shouldRejectANullMessageId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new MessageId(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("messageId value must not be null");
    }

    @Test
    void shouldRejectANullMessageIdScheme() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new MessageId(SampleValues.nonEmptyScheme(), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("messageIdScheme is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        MessageId messageId = new MessageId(SampleValues.nonEmptyScheme(), SampleValues.uri());
        NonEmptyScheme newValue = SampleValues.nonEmptyScheme();
        NonEmptyURI newMessageIdScheme = SampleValues.uri();

        messageId.setMessageId(newValue);
        assertThat(messageId.getMessageId()).isSameAs(newValue);
        messageId.setMessageIdScheme(newMessageIdScheme);
        assertThat(messageId.getMessageIdScheme()).isSameAs(newMessageIdScheme);
    }

    @Test
    void shouldRejectANullMessageIdInTheSetterAndKeepThePreviousOne() {
        MessageId messageId = new MessageId(SampleValues.nonEmptyScheme(), SampleValues.uri());
        NonEmptyScheme before = messageId.getMessageId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> messageId.setMessageId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("messageId value must not be null");
        assertThat(messageId.getMessageId()).isSameAs(before);
    }

    @Test
    void shouldRejectANullMessageIdSchemeInTheSetterAndKeepThePreviousOne() {
        MessageId messageId = new MessageId(SampleValues.nonEmptyScheme(), SampleValues.uri());
        NonEmptyURI before = messageId.getMessageIdScheme();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> messageId.setMessageIdScheme(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("messageIdScheme is required");
        assertThat(messageId.getMessageIdScheme()).isSameAs(before);
    }
}
