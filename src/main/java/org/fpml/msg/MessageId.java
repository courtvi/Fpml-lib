package org.fpml.msg;

import org.fpml.shared.NonEmptyScheme;
import org.fpml.shared.NonEmptyURI;

/**
 * <pre>{@code
 * <xsd:complexType name="MessageId">
 *   <xsd:simpleContent>
 *     <xsd:extension base="NonEmptyScheme">
 *       <xsd:attribute name="messageIdScheme" type="NonEmptyURI" use="required"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * The data type use for message identifiers.
 */
public final class MessageId {

    private NonEmptyScheme value;
    private NonEmptyURI messageIdScheme;

    public MessageId(NonEmptyScheme value, NonEmptyURI messageIdScheme) {
        if (value == null) {
            throw new IllegalArgumentException("messageId value must not be null");
        }
        if (messageIdScheme == null) {
            throw new IllegalArgumentException("messageIdScheme is required");
        }
        this.value = value;
        this.messageIdScheme = messageIdScheme;
    }

    public NonEmptyScheme getMessageId() {
        return value;
    }

    public void setMessageId(NonEmptyScheme v) {
        if (v == null) {
            throw new IllegalArgumentException("messageId value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getMessageIdScheme() {
        return messageIdScheme;
    }

    public void setMessageIdScheme(NonEmptyURI v) {
        if (v == null) {
            throw new IllegalArgumentException("messageIdScheme is required");
        }
        this.messageIdScheme = v;
    }
}