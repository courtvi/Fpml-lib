package org.fpml.msg;

import org.fpml.SampleValues;
import org.fpml.xsd.XsdDateTime;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ResponseMessageHeaderTest {

    @Test
    void shouldKeepEveryElement() {
        MessageId messageId = SampleValues.messageId();
        MessageId inReplyTo = SampleValues.messageId();
        MessageAddress sentBy = SampleValues.messageAddress();
        List<MessageAddress> sendTo = List.of(SampleValues.messageAddress());
        List<MessageAddress> copyTo = List.of(SampleValues.messageAddress());
        XsdDateTime creationTimestamp = SampleValues.xsdDateTime();
        XsdDateTime expiryTimestamp = SampleValues.xsdDateTime();

        ResponseMessageHeader responseMessageHeader = new ResponseMessageHeader(messageId, inReplyTo, sentBy, sendTo, copyTo, creationTimestamp, expiryTimestamp);

        assertThat(responseMessageHeader.getMessageId()).isSameAs(messageId);
        assertThat(responseMessageHeader.getInReplyTo()).isSameAs(inReplyTo);
        assertThat(responseMessageHeader.getSentBy()).isSameAs(sentBy);
        assertThat(responseMessageHeader.getSendTo()).containsExactlyElementsOf(sendTo);
        assertThat(responseMessageHeader.getCopyTo()).containsExactlyElementsOf(copyTo);
        assertThat(responseMessageHeader.getCreationTimestamp()).isSameAs(creationTimestamp);
        assertThat(responseMessageHeader.getExpiryTimestamp()).isSameAs(expiryTimestamp);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        ResponseMessageHeader responseMessageHeader = new ResponseMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), null, null, SampleValues.xsdDateTime(), null);

        assertThat(responseMessageHeader.getSendTo()).isEmpty();
        assertThat(responseMessageHeader.getCopyTo()).isEmpty();
        assertThat(responseMessageHeader.getExpiryTimestamp()).isNull();
    }

    @Test
    void shouldRejectANullMessageId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ResponseMessageHeader(null, SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("messageId is required");
    }

    @Test
    void shouldRejectANullInReplyTo() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ResponseMessageHeader(SampleValues.messageId(), null, SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("inReplyTo is required");
    }

    @Test
    void shouldRejectANullSentBy() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ResponseMessageHeader(SampleValues.messageId(), SampleValues.messageId(), null, List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("sentBy is required");
    }

    @Test
    void shouldRejectANullCreationTimestamp() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ResponseMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), null, SampleValues.xsdDateTime()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("creationTimestamp is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        ResponseMessageHeader responseMessageHeader = new ResponseMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());
        MessageId newMessageId = SampleValues.messageId();
        MessageId newInReplyTo = SampleValues.messageId();
        MessageAddress newSentBy = SampleValues.messageAddress();
        List<MessageAddress> newSendTo = List.of(SampleValues.messageAddress());
        List<MessageAddress> newCopyTo = List.of(SampleValues.messageAddress());
        XsdDateTime newCreationTimestamp = SampleValues.xsdDateTime();
        XsdDateTime newExpiryTimestamp = SampleValues.xsdDateTime();

        responseMessageHeader.setMessageId(newMessageId);
        assertThat(responseMessageHeader.getMessageId()).isSameAs(newMessageId);
        responseMessageHeader.setInReplyTo(newInReplyTo);
        assertThat(responseMessageHeader.getInReplyTo()).isSameAs(newInReplyTo);
        responseMessageHeader.setSentBy(newSentBy);
        assertThat(responseMessageHeader.getSentBy()).isSameAs(newSentBy);
        responseMessageHeader.setSendTo(newSendTo);
        assertThat(responseMessageHeader.getSendTo()).containsExactlyElementsOf(newSendTo);
        responseMessageHeader.setCopyTo(newCopyTo);
        assertThat(responseMessageHeader.getCopyTo()).containsExactlyElementsOf(newCopyTo);
        responseMessageHeader.setCreationTimestamp(newCreationTimestamp);
        assertThat(responseMessageHeader.getCreationTimestamp()).isSameAs(newCreationTimestamp);
        responseMessageHeader.setExpiryTimestamp(newExpiryTimestamp);
        assertThat(responseMessageHeader.getExpiryTimestamp()).isSameAs(newExpiryTimestamp);
    }

    @Test
    void shouldRejectANullMessageIdInTheSetterAndKeepThePreviousOne() {
        ResponseMessageHeader responseMessageHeader = new ResponseMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());
        MessageId before = responseMessageHeader.getMessageId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> responseMessageHeader.setMessageId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("messageId is required");
        assertThat(responseMessageHeader.getMessageId()).isSameAs(before);
    }

    @Test
    void shouldRejectANullInReplyToInTheSetterAndKeepThePreviousOne() {
        ResponseMessageHeader responseMessageHeader = new ResponseMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());
        MessageId before = responseMessageHeader.getInReplyTo();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> responseMessageHeader.setInReplyTo(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("inReplyTo is required");
        assertThat(responseMessageHeader.getInReplyTo()).isSameAs(before);
    }

    @Test
    void shouldRejectANullSentByInTheSetterAndKeepThePreviousOne() {
        ResponseMessageHeader responseMessageHeader = new ResponseMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());
        MessageAddress before = responseMessageHeader.getSentBy();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> responseMessageHeader.setSentBy(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("sentBy is required");
        assertThat(responseMessageHeader.getSentBy()).isSameAs(before);
    }

    @Test
    void shouldRejectANullCreationTimestampInTheSetterAndKeepThePreviousOne() {
        ResponseMessageHeader responseMessageHeader = new ResponseMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());
        XsdDateTime before = responseMessageHeader.getCreationTimestamp();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> responseMessageHeader.setCreationTimestamp(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("creationTimestamp is required");
        assertThat(responseMessageHeader.getCreationTimestamp()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheSendTo() {
        ResponseMessageHeader responseMessageHeader = new ResponseMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());

        responseMessageHeader.setSendTo(null);

        assertThat(responseMessageHeader.getSendTo()).isEmpty();
    }

    @Test
    void shouldRemoveTheCopyTo() {
        ResponseMessageHeader responseMessageHeader = new ResponseMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());

        responseMessageHeader.setCopyTo(null);

        assertThat(responseMessageHeader.getCopyTo()).isEmpty();
    }

    @Test
    void shouldRemoveTheExpiryTimestamp() {
        ResponseMessageHeader responseMessageHeader = new ResponseMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());

        responseMessageHeader.setExpiryTimestamp(null);

        assertThat(responseMessageHeader.getExpiryTimestamp()).isNull();
    }

    @Test
    void shouldCopyTheSendTo() {
        List<MessageAddress> source = new ArrayList<>(List.of(SampleValues.messageAddress()));
        ResponseMessageHeader responseMessageHeader = new ResponseMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), source, List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());
        source.add(SampleValues.messageAddress());

        assertThat(responseMessageHeader.getSendTo()).hasSize(1);
        assertThatThrownBy(() -> responseMessageHeader.getSendTo().add(SampleValues.messageAddress()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldCopyTheCopyTo() {
        List<MessageAddress> source = new ArrayList<>(List.of(SampleValues.messageAddress()));
        ResponseMessageHeader responseMessageHeader = new ResponseMessageHeader(SampleValues.messageId(), SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), source, SampleValues.xsdDateTime(), SampleValues.xsdDateTime());
        source.add(SampleValues.messageAddress());

        assertThat(responseMessageHeader.getCopyTo()).hasSize(1);
        assertThatThrownBy(() -> responseMessageHeader.getCopyTo().add(SampleValues.messageAddress()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
