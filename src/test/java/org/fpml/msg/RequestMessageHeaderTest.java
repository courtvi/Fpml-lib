package org.fpml.msg;

import org.fpml.SampleValues;
import org.fpml.xsd.XsdDateTime;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RequestMessageHeaderTest {

    @Test
    void shouldKeepEveryElement() {
        MessageId messageId = SampleValues.messageId();
        MessageAddress sentBy = SampleValues.messageAddress();
        List<MessageAddress> sendTo = List.of(SampleValues.messageAddress());
        List<MessageAddress> copyTo = List.of(SampleValues.messageAddress());
        XsdDateTime creationTimestamp = SampleValues.xsdDateTime();
        XsdDateTime expiryTimestamp = SampleValues.xsdDateTime();

        RequestMessageHeader requestMessageHeader = new RequestMessageHeader(messageId, sentBy, sendTo, copyTo, creationTimestamp, expiryTimestamp);

        assertThat(requestMessageHeader.getMessageId()).isSameAs(messageId);
        assertThat(requestMessageHeader.getSentBy()).isSameAs(sentBy);
        assertThat(requestMessageHeader.getSendTo()).containsExactlyElementsOf(sendTo);
        assertThat(requestMessageHeader.getCopyTo()).containsExactlyElementsOf(copyTo);
        assertThat(requestMessageHeader.getCreationTimestamp()).isSameAs(creationTimestamp);
        assertThat(requestMessageHeader.getExpiryTimestamp()).isSameAs(expiryTimestamp);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        RequestMessageHeader requestMessageHeader = new RequestMessageHeader(SampleValues.messageId(), SampleValues.messageAddress(), null, null, SampleValues.xsdDateTime(), null);

        assertThat(requestMessageHeader.getSendTo()).isEmpty();
        assertThat(requestMessageHeader.getCopyTo()).isEmpty();
        assertThat(requestMessageHeader.getExpiryTimestamp()).isNull();
    }

    @Test
    void shouldRejectANullMessageId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new RequestMessageHeader(null, SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("messageId is required");
    }

    @Test
    void shouldRejectANullSentBy() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new RequestMessageHeader(SampleValues.messageId(), null, List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("sentBy is required");
    }

    @Test
    void shouldRejectANullCreationTimestamp() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new RequestMessageHeader(SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), null, SampleValues.xsdDateTime()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("creationTimestamp is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        RequestMessageHeader requestMessageHeader = new RequestMessageHeader(SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());
        MessageId newMessageId = SampleValues.messageId();
        MessageAddress newSentBy = SampleValues.messageAddress();
        List<MessageAddress> newSendTo = List.of(SampleValues.messageAddress());
        List<MessageAddress> newCopyTo = List.of(SampleValues.messageAddress());
        XsdDateTime newCreationTimestamp = SampleValues.xsdDateTime();
        XsdDateTime newExpiryTimestamp = SampleValues.xsdDateTime();

        requestMessageHeader.setMessageId(newMessageId);
        assertThat(requestMessageHeader.getMessageId()).isSameAs(newMessageId);
        requestMessageHeader.setSentBy(newSentBy);
        assertThat(requestMessageHeader.getSentBy()).isSameAs(newSentBy);
        requestMessageHeader.setSendTo(newSendTo);
        assertThat(requestMessageHeader.getSendTo()).containsExactlyElementsOf(newSendTo);
        requestMessageHeader.setCopyTo(newCopyTo);
        assertThat(requestMessageHeader.getCopyTo()).containsExactlyElementsOf(newCopyTo);
        requestMessageHeader.setCreationTimestamp(newCreationTimestamp);
        assertThat(requestMessageHeader.getCreationTimestamp()).isSameAs(newCreationTimestamp);
        requestMessageHeader.setExpiryTimestamp(newExpiryTimestamp);
        assertThat(requestMessageHeader.getExpiryTimestamp()).isSameAs(newExpiryTimestamp);
    }

    @Test
    void shouldRejectANullMessageIdInTheSetterAndKeepThePreviousOne() {
        RequestMessageHeader requestMessageHeader = new RequestMessageHeader(SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());
        MessageId before = requestMessageHeader.getMessageId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> requestMessageHeader.setMessageId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("messageId is required");
        assertThat(requestMessageHeader.getMessageId()).isSameAs(before);
    }

    @Test
    void shouldRejectANullSentByInTheSetterAndKeepThePreviousOne() {
        RequestMessageHeader requestMessageHeader = new RequestMessageHeader(SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());
        MessageAddress before = requestMessageHeader.getSentBy();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> requestMessageHeader.setSentBy(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("sentBy is required");
        assertThat(requestMessageHeader.getSentBy()).isSameAs(before);
    }

    @Test
    void shouldRejectANullCreationTimestampInTheSetterAndKeepThePreviousOne() {
        RequestMessageHeader requestMessageHeader = new RequestMessageHeader(SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());
        XsdDateTime before = requestMessageHeader.getCreationTimestamp();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> requestMessageHeader.setCreationTimestamp(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("creationTimestamp is required");
        assertThat(requestMessageHeader.getCreationTimestamp()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheSendTo() {
        RequestMessageHeader requestMessageHeader = new RequestMessageHeader(SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());

        requestMessageHeader.setSendTo(null);

        assertThat(requestMessageHeader.getSendTo()).isEmpty();
    }

    @Test
    void shouldRemoveTheCopyTo() {
        RequestMessageHeader requestMessageHeader = new RequestMessageHeader(SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());

        requestMessageHeader.setCopyTo(null);

        assertThat(requestMessageHeader.getCopyTo()).isEmpty();
    }

    @Test
    void shouldRemoveTheExpiryTimestamp() {
        RequestMessageHeader requestMessageHeader = new RequestMessageHeader(SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());

        requestMessageHeader.setExpiryTimestamp(null);

        assertThat(requestMessageHeader.getExpiryTimestamp()).isNull();
    }

    @Test
    void shouldCopyTheSendTo() {
        List<MessageAddress> source = new ArrayList<>(List.of(SampleValues.messageAddress()));
        RequestMessageHeader requestMessageHeader = new RequestMessageHeader(SampleValues.messageId(), SampleValues.messageAddress(), source, List.of(SampleValues.messageAddress()), SampleValues.xsdDateTime(), SampleValues.xsdDateTime());
        source.add(SampleValues.messageAddress());

        assertThat(requestMessageHeader.getSendTo()).hasSize(1);
        assertThatThrownBy(() -> requestMessageHeader.getSendTo().add(SampleValues.messageAddress()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldCopyTheCopyTo() {
        List<MessageAddress> source = new ArrayList<>(List.of(SampleValues.messageAddress()));
        RequestMessageHeader requestMessageHeader = new RequestMessageHeader(SampleValues.messageId(), SampleValues.messageAddress(), List.of(SampleValues.messageAddress()), source, SampleValues.xsdDateTime(), SampleValues.xsdDateTime());
        source.add(SampleValues.messageAddress());

        assertThat(requestMessageHeader.getCopyTo()).hasSize(1);
        assertThatThrownBy(() -> requestMessageHeader.getCopyTo().add(SampleValues.messageAddress()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
