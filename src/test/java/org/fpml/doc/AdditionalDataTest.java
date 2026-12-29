package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.shared.MimeType;
import org.fpml.shared.NonEmptyString;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AdditionalDataTest {

    @Test
    void shouldKeepAString() {
        MimeType mimeType = SampleValues.mimeType();
        NonEmptyString string = SampleValues.nonEmptyString();

        AdditionalData data = new AdditionalData(mimeType, AdditionalData.Kind.STRING, string, null, null);

        assertThat(data.getMimeType()).isSameAs(mimeType);
        assertThat(data.getKind()).isSameAs(AdditionalData.Kind.STRING);
        assertThat(data.getString()).isSameAs(string);
        assertThat(data.getBinary()).isNull();
        assertThat(data.getOriginalMessage()).isNull();
    }

    @Test
    void shouldKeepHexadecimalBinaryData() {
        byte[] bytes = {1, 2, 3};

        AdditionalData data = AdditionalData.hexadecimalBinary(SampleValues.mimeType(), bytes);

        assertThat(data.getKind()).isSameAs(AdditionalData.Kind.HEXADECIMAL_BINARY);
        assertThat(data.getBinary()).containsExactly(bytes);
        assertThat(data.getString()).isNull();
    }

    @Test
    void shouldKeepBase64BinaryData() {
        byte[] bytes = {4, 5};

        AdditionalData data = AdditionalData.base64Binary(SampleValues.mimeType(), bytes);

        assertThat(data.getKind()).isSameAs(AdditionalData.Kind.BASE64_BINARY);
        assertThat(data.getBinary()).containsExactly(bytes);
    }

    @Test
    void shouldKeepAnOriginalMessage() {
        UnprocessedElementWrapper message = SampleValues.unprocessedElementWrapper();

        AdditionalData data = AdditionalData.originalMessage(SampleValues.mimeType(), message);

        assertThat(data.getKind()).isSameAs(AdditionalData.Kind.ORIGINAL_MESSAGE);
        assertThat(data.getOriginalMessage()).isSameAs(message);
    }

    @Test
    void shouldCopyTheBinaryData() {
        byte[] bytes = {1, 2, 3};
        AdditionalData data = AdditionalData.base64Binary(SampleValues.mimeType(), bytes);

        bytes[0] = 9;
        data.getBinary()[1] = 9;

        assertThat(data.getBinary()).containsExactly(new byte[]{1, 2, 3});
    }

    @Test
    void shouldRejectANullMimeType() {
        NonEmptyString string = SampleValues.nonEmptyString();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new AdditionalData(null, AdditionalData.Kind.STRING, string, null, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("mimeType is required");
    }

    @Test
    void shouldRejectANullKind() {
        MimeType mimeType = SampleValues.mimeType();
        NonEmptyString string = SampleValues.nonEmptyString();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new AdditionalData(mimeType, null, string, null, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("kind is required");
    }

    @Test
    void shouldRejectAContentThatDoesNotMatchTheKind() {
        MimeType mimeType = SampleValues.mimeType();
        NonEmptyString string = SampleValues.nonEmptyString();
        byte[] bytes = {1};

        assertThatThrownBy(() -> new AdditionalData(mimeType, AdditionalData.Kind.STRING, null, bytes, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("the content does not match the kind STRING");
        assertThatThrownBy(() -> new AdditionalData(mimeType, AdditionalData.Kind.BASE64_BINARY, string, null, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("the content does not match the kind BASE64_BINARY");
        assertThatThrownBy(() -> new AdditionalData(mimeType, AdditionalData.Kind.STRING, string, bytes, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("the content does not match the kind STRING");
        assertThatThrownBy(() -> new AdditionalData(mimeType, AdditionalData.Kind.ORIGINAL_MESSAGE, null, null, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("the content does not match the kind ORIGINAL_MESSAGE");
    }

    @Test
    void shouldRejectMissingBinaryData() {
        MimeType mimeType = SampleValues.mimeType();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> AdditionalData.hexadecimalBinary(mimeType, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("binary data is required");
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> AdditionalData.base64Binary(mimeType, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("binary data is required");
    }

    @Test
    void shouldRejectAMissingOriginalMessage() {
        MimeType mimeType = SampleValues.mimeType();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> AdditionalData.originalMessage(mimeType, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("originalMessage is required");
    }

    @Test
    void shouldReplaceTheElements() {
        AdditionalData data = new AdditionalData(SampleValues.mimeType(), AdditionalData.Kind.STRING,
                SampleValues.nonEmptyString(), null, null);
        MimeType mimeType = SampleValues.mimeType();
        NonEmptyString string = SampleValues.nonEmptyString();

        data.setMimeType(mimeType);
        data.setString(string);
        data.setKind(AdditionalData.Kind.STRING);

        assertThat(data.getMimeType()).isSameAs(mimeType);
        assertThat(data.getString()).isSameAs(string);
        assertThat(data.getKind()).isSameAs(AdditionalData.Kind.STRING);
    }

    @Test
    void shouldRejectANullMimeTypeOrKindInTheSettersAndKeepThePreviousValues() {
        MimeType mimeType = SampleValues.mimeType();
        AdditionalData data = new AdditionalData(mimeType, AdditionalData.Kind.STRING, SampleValues.nonEmptyString(), null, null);
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> data.setMimeType(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("mimeType is required");
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> data.setKind(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("kind is required");
        assertThat(data.getMimeType()).isSameAs(mimeType);
        assertThat(data.getKind()).isSameAs(AdditionalData.Kind.STRING);
    }

    @Test
    void shouldCopyTheBinaryDataInTheSetter() {
        AdditionalData data = AdditionalData.base64Binary(SampleValues.mimeType(), new byte[]{1});
        byte[] bytes = {7, 8};

        data.setBinary(bytes);
        bytes[0] = 0;

        assertThat(data.getBinary()).containsExactly(new byte[]{7, 8});
    }
}
