package org.fpml.doc;

import org.fpml.shared.MimeType;
import org.fpml.shared.NonEmptyString;

/**
 * FpML complexType {@code AdditionalData} (fpml-doc): {@code mimeType}, then one of
 * {@code string | hexadecimalBinary | base64Binary | originalMessage}.
 */
public final class AdditionalData {

    public enum Kind { STRING, HEXADECIMAL_BINARY, BASE64_BINARY, ORIGINAL_MESSAGE }
    private MimeType mimeType;
    private Kind kind;
    private NonEmptyString string;
    private byte[] binary;
    private UnprocessedElementWrapper originalMessage;

     public AdditionalData(MimeType mimeType, Kind kind, NonEmptyString string, byte[] binary, UnprocessedElementWrapper originalMessage) {
        if (mimeType == null) {
            throw new IllegalArgumentException("mimeType is required");
        }
        if (kind == null) {
            throw new IllegalArgumentException("kind is required");
        }
        boolean consistent = switch (kind) {
            case STRING -> string != null && binary == null && originalMessage == null;
            case HEXADECIMAL_BINARY, BASE64_BINARY -> string == null && binary != null && originalMessage == null;
            case ORIGINAL_MESSAGE -> string == null && binary == null && originalMessage != null;
        };
        if (!consistent) {
            throw new IllegalArgumentException("the content does not match the kind " + kind);
        }
        this.mimeType = mimeType;
        this.kind = kind;
        this.string = string;
        this.binary = binary == null ? null : binary.clone();
        this.originalMessage = originalMessage;
    }

    public static AdditionalData hexadecimalBinary(MimeType mimeType, byte[] data) {
        return new AdditionalData(mimeType, Kind.HEXADECIMAL_BINARY, null, requireBytes(data), null);
    }

    public static AdditionalData base64Binary(MimeType mimeType, byte[] data) {
        return new AdditionalData(mimeType, Kind.BASE64_BINARY, null, requireBytes(data), null);
    }

    public static AdditionalData originalMessage(MimeType mimeType, UnprocessedElementWrapper message) {
        if (message == null) {
            throw new IllegalArgumentException("originalMessage is required");
        }
        return new AdditionalData(mimeType, Kind.ORIGINAL_MESSAGE, null, null, message);
    }

    private static byte[] requireBytes(byte[] data) {
        if (data == null) {
            throw new IllegalArgumentException("binary data is required");
        }
        return data;
    }

    public MimeType getMimeType() { return mimeType; }
    public Kind getKind() { return kind; }
    public NonEmptyString getString() { return string; }
    public byte[] getBinary() { return binary == null ? null : binary.clone(); }
    public UnprocessedElementWrapper getOriginalMessage() { return originalMessage; }

    public void setMimeType(MimeType v) {
        if (v == null) {
            throw new IllegalArgumentException("mimeType is required");
        }
        this.mimeType = v;
    }

    public void setKind(Kind v) {
        if (v == null) {
            throw new IllegalArgumentException("kind is required");
        }
        this.kind = v;
    }

    public void setString(NonEmptyString v) {
        this.string = v;
    }

    public void setBinary(byte[] v) {
        this.binary = v == null ? null : v.clone();
    }

    public void setOriginalMessage(UnprocessedElementWrapper v) {
        this.originalMessage = v;
    }

}
