package org.fpml.msg;

import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;

/**
 * <pre>{@code
 * <xsd:complexType name="MessageAddress">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="messageAddressScheme" type="NonEmptyURI"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * The data type used for identifying a message address.
 */
public final class MessageAddress {

    private Scheme value;
    private NonEmptyURI messageAddressScheme;

    public MessageAddress(Scheme value, NonEmptyURI messageAddressScheme) {
        if (value == null) {
            throw new IllegalArgumentException("messageAddress value must not be null");
        }
        this.value = value;
        this.messageAddressScheme = messageAddressScheme;
    }

    public Scheme getMessageAddress() {
        return value;
    }

    public void setMessageAddress(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("messageAddress value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getMessageAddressScheme() {
        return messageAddressScheme;
    }

    public void setMessageAddressScheme(NonEmptyURI v) {
        this.messageAddressScheme = v;
    }
}