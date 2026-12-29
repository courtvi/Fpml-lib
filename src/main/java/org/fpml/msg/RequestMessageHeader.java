package org.fpml.msg;

import org.fpml.xsd.XsdDateTime;

import java.util.List;

/**
 * FpML complexType {@code RequestMessageHeader} (fpml-msg): {@code messageId} (from {@code MessageHeader})
 * followed by the {@code MessageHeader.model} group:
 * <pre>
 * messageId, sentBy, sendTo*, copyTo*, creationTimestamp, expiryTimestamp?
 * </pre>
 * Not supported: implementationSpecification, partyMessageInformation, dsig:Signature.
 */
public final class RequestMessageHeader {

    private MessageId messageId;
    private MessageAddress sentBy;
    private List<MessageAddress> sendTo;
    private List<MessageAddress> copyTo;
    private XsdDateTime creationTimestamp;
    private XsdDateTime expiryTimestamp;

    public RequestMessageHeader(
            MessageId messageId,
            MessageAddress sentBy,
            List<MessageAddress> sendTo,
            List<MessageAddress> copyTo,
            XsdDateTime creationTimestamp,
            XsdDateTime expiryTimestamp) {
        sendTo = sendTo == null ? List.of() : sendTo;
        copyTo = copyTo == null ? List.of() : copyTo;
        if (messageId == null) throw new IllegalArgumentException("messageId is required");
        if (sentBy == null) throw new IllegalArgumentException("sentBy is required");
        if (creationTimestamp == null) throw new IllegalArgumentException("creationTimestamp is required");
        this.messageId = messageId;
        this.sentBy = sentBy;
        this.sendTo = List.copyOf(sendTo);
        this.copyTo = List.copyOf(copyTo);
        this.creationTimestamp = creationTimestamp;
        this.expiryTimestamp = expiryTimestamp;
    }

    public MessageId getMessageId() { return messageId; }

    public MessageAddress getSentBy() { return sentBy; }

    public List<MessageAddress> getSendTo() { return sendTo; }

    public List<MessageAddress> getCopyTo() { return copyTo; }

    public XsdDateTime getCreationTimestamp() { return creationTimestamp; }

    public XsdDateTime getExpiryTimestamp() { return expiryTimestamp; }

    public void setMessageId(MessageId v) {
        if (v == null) {
            throw new IllegalArgumentException("messageId is required");
        }
        this.messageId = v;
    }

    public void setSentBy(MessageAddress v) {
        if (v == null) {
            throw new IllegalArgumentException("sentBy is required");
        }
        this.sentBy = v;
    }

    public void setSendTo(List<MessageAddress> v) {
        this.sendTo = v == null ? List.of() : List.copyOf(v);
    }

    public void setCopyTo(List<MessageAddress> v) {
        this.copyTo = v == null ? List.of() : List.copyOf(v);
    }

    public void setCreationTimestamp(XsdDateTime v) {
        if (v == null) {
            throw new IllegalArgumentException("creationTimestamp is required");
        }
        this.creationTimestamp = v;
    }

    public void setExpiryTimestamp(XsdDateTime v) {
        this.expiryTimestamp = v;
    }

}
