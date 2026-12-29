package org.fpml.msg;

import org.fpml.SampleValues;
import org.fpml.xsd.XsdDateTime;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ExceptionMessageHeaderTest {

    @Test
    void shouldKeepEveryElement() {
        MessageId messageId = SampleValues.messageId();
        MessageId inReplyTo = SampleValues.messageId();
        MessageAddress sentBy = SampleValues.messageAddress();
        List<MessageAddress> sendTo = List.of(SampleValues.messageAddress());
        List<MessageAddress> copyTo = List.of(SampleValues.messageAddress());
        XsdDateTime creationTimestamp = SampleValues.xsdDateTime();
        XsdDateTime expiryTimestamp = SampleValues.xsdDateTime();

        ExceptionMessageHeader exceptionMessageHeader = new ExceptionMessageHeader(messageId, inReplyTo, sentBy, sendTo, copyTo, creationTimestamp, expiryTimestamp);

        assertThat(exceptionMessageHeader.getMessageId()).isSameAs(messageId);
        assertThat(exceptionMessageHeader.getInReplyTo()).isSameAs(inReplyTo);
        assertThat(exceptionMessageHeader.getSentBy()).isSameAs(sentBy);
        assertThat(exceptionMessageHeader.getSendTo()).containsExactlyElementsOf(sendTo);
        assertThat(exceptionMessageHeader.getCopyTo()).containsExactlyElementsOf(copyTo);
        assertThat(exceptionMessageHeader.getCreationTimestamp()).isSameAs(creationTimestamp);
        assertThat(exceptionMessageHeader.getExpiryTimestamp()).isSameAs(expiryTimestamp);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        ExceptionMessageHeader exceptionMessageHeader = new ExceptionMessageHeader(SampleValues.messageId(), null, SampleValues.messageAddress(), null, null, SampleValues.xsdDateTime(), null);

        assertThat(exceptionMessageHeader.getInReplyTo()).isNull();
        assertThat(exceptionMessageHeader.getSendTo()).isEmpty();
        assertThat(exceptionMessageHeader.getCopyTo()).isEmpty();
        assertThat(exceptionMessageHeader.getExpiryTimestamp()).isNull();
    }

    @Test
    void shouldRejectANullMessageId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExceptionMessageHeader(null, SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("messageId is required");
    }

    @Test
    void shouldRejectANullSentBy() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExceptionMessageHeader(SampleValues.messageId(), SampleValues.messageId(), null, List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("sentBy is required");
    }

    @Test
    void shouldRejectANullCreationTimestamp() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExceptionMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), null, SampleValues.xsdDateTime()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("creationTimestamp is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        ExceptionMessageHeader exceptionMessageHeader = new ExceptionMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());
        MessageId newMessageId = SampleValues.messageId();
        MessageId newInReplyTo = SampleValues.messageId();
        MessageAddress newSentBy = SampleValues.messageAddress();
        List<MessageAddress> newSendTo = List.of(SampleValues.messageAddress());
        List<MessageAddress> newCopyTo = List.of(SampleValues.messageAddress());
        XsdDateTime newCreationTimestamp = SampleValues.xsdDateTime();
        XsdDateTime newExpiryTimestamp = SampleValues.xsdDateTime();

        exceptionMessageHeader.setMessageId(newMessageId);
        assertThat(exceptionMessageHeader.getMessageId()).isSameAs(newMessageId);
        exceptionMessageHeader.setInReplyTo(newInReplyTo);
        assertThat(exceptionMessageHeader.getInReplyTo()).isSameAs(newInReplyTo);
        exceptionMessageHeader.setSentBy(newSentBy);
        assertThat(exceptionMessageHeader.getSentBy()).isSameAs(newSentBy);
        exceptionMessageHeader.setSendTo(newSendTo);
        assertThat(exceptionMessageHeader.getSendTo()).containsExactlyElementsOf(newSendTo);
        exceptionMessageHeader.setCopyTo(newCopyTo);
        assertThat(exceptionMessageHeader.getCopyTo()).containsExactlyElementsOf(newCopyTo);
        exceptionMessageHeader.setCreationTimestamp(newCreationTimestamp);
        assertThat(exceptionMessageHeader.getCreationTimestamp()).isSameAs(newCreationTimestamp);
        exceptionMessageHeader.setExpiryTimestamp(newExpiryTimestamp);
        assertThat(exceptionMessageHeader.getExpiryTimestamp()).isSameAs(newExpiryTimestamp);
    }

    @Test
    void shouldRejectANullMessageIdInTheSetterAndKeepThePreviousOne() {
        ExceptionMessageHeader exceptionMessageHeader = new ExceptionMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());
        MessageId before = exceptionMessageHeader.getMessageId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> exceptionMessageHeader.setMessageId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("messageId is required");
        assertThat(exceptionMessageHeader.getMessageId()).isSameAs(before);
    }

    @Test
    void shouldRejectANullSentByInTheSetterAndKeepThePreviousOne() {
        ExceptionMessageHeader exceptionMessageHeader = new ExceptionMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());
        MessageAddress before = exceptionMessageHeader.getSentBy();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> exceptionMessageHeader.setSentBy(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("sentBy is required");
        assertThat(exceptionMessageHeader.getSentBy()).isSameAs(before);
    }

    @Test
    void shouldRejectANullCreationTimestampInTheSetterAndKeepThePreviousOne() {
        ExceptionMessageHeader exceptionMessageHeader = new ExceptionMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());
        XsdDateTime before = exceptionMessageHeader.getCreationTimestamp();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> exceptionMessageHeader.setCreationTimestamp(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("creationTimestamp is required");
        assertThat(exceptionMessageHeader.getCreationTimestamp()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheInReplyTo() {
        ExceptionMessageHeader exceptionMessageHeader = new ExceptionMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());

        exceptionMessageHeader.setInReplyTo(null);

        assertThat(exceptionMessageHeader.getInReplyTo()).isNull();
    }

    @Test
    void shouldRemoveTheSendTo() {
        ExceptionMessageHeader exceptionMessageHeader = new ExceptionMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());

        exceptionMessageHeader.setSendTo(null);

        assertThat(exceptionMessageHeader.getSendTo()).isEmpty();
    }

    @Test
    void shouldRemoveTheCopyTo() {
        ExceptionMessageHeader exceptionMessageHeader = new ExceptionMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());

        exceptionMessageHeader.setCopyTo(null);

        assertThat(exceptionMessageHeader.getCopyTo()).isEmpty();
    }

    @Test
    void shouldRemoveTheExpiryTimestamp() {
        ExceptionMessageHeader exceptionMessageHeader = new ExceptionMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());

        exceptionMessageHeader.setExpiryTimestamp(null);

        assertThat(exceptionMessageHeader.getExpiryTimestamp()).isNull();
    }

    @Test
    void shouldCopyTheSendTo() {
        List<MessageAddress> source = new ArrayList<>(List.of(SampleValues.messageAddress()));
        ExceptionMessageHeader exceptionMessageHeader = new ExceptionMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), source, List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());
        source.add(SampleValues.messageAddress());

        assertThat(exceptionMessageHeader.getSendTo()).hasSize(1);
        assertThatThrownBy(() -> exceptionMessageHeader.getSendTo().add(SampleValues.messageAddress()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldCopyTheCopyTo() {
        List<MessageAddress> source = new ArrayList<>(List.of(SampleValues.messageAddress()));
        ExceptionMessageHeader exceptionMessageHeader = new ExceptionMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), source, SampleValues.xsdDateTime(), SampleValues.xsdDateTime());
        source.add(SampleValues.messageAddress());

        assertThat(exceptionMessageHeader.getCopyTo()).hasSize(1);
        assertThatThrownBy(() -> exceptionMessageHeader.getCopyTo().add(SampleValues.messageAddress()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
