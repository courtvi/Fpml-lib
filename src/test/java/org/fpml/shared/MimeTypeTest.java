package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MimeTypeTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI mimeTypeScheme = SampleValues.uri();

        MimeType mimeType = new MimeType(value, mimeTypeScheme);

        assertThat(mimeType.getMimeType()).isSameAs(value);
        assertThat(mimeType.getMimeTypeScheme()).isSameAs(mimeTypeScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        MimeType mimeType = new MimeType(SampleValues.scheme(), null);

        assertThat(mimeType.getMimeTypeScheme()).isNull();
    }

    @Test
    void shouldRejectANullMimeType() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new MimeType(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("mimeType value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        MimeType mimeType = new MimeType(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newMimeTypeScheme = SampleValues.uri();

        mimeType.setMimeType(newValue);
        assertThat(mimeType.getMimeType()).isSameAs(newValue);
        mimeType.setMimeTypeScheme(newMimeTypeScheme);
        assertThat(mimeType.getMimeTypeScheme()).isSameAs(newMimeTypeScheme);
    }

    @Test
    void shouldRejectANullMimeTypeInTheSetterAndKeepThePreviousOne() {
        MimeType mimeType = new MimeType(SampleValues.scheme(), SampleValues.uri());
        Scheme before = mimeType.getMimeType();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> mimeType.setMimeType(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("mimeType value must not be null");
        assertThat(mimeType.getMimeType()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheMimeTypeScheme() {
        MimeType mimeType = new MimeType(SampleValues.scheme(), SampleValues.uri());

        mimeType.setMimeTypeScheme(null);

        assertThat(mimeType.getMimeTypeScheme()).isNull();
    }
}
