package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.shared.NonEmptyScheme;
import org.fpml.shared.NonEmptyURI;
import org.fpml.xsd.Id;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LinkIdTest {

    @Test
    void shouldKeepEveryElement() {
        NonEmptyScheme value = SampleValues.nonEmptyScheme();
        NonEmptyURI linkIdScheme = SampleValues.uri();
        Id id = SampleValues.id();

        LinkId linkId = new LinkId(value, linkIdScheme, id);

        assertThat(linkId.getLinkId()).isSameAs(value);
        assertThat(linkId.getLinkIdScheme()).isSameAs(linkIdScheme);
        assertThat(linkId.getId()).isSameAs(id);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        LinkId linkId = new LinkId(SampleValues.nonEmptyScheme(), SampleValues.uri(), null);

        assertThat(linkId.getId()).isNull();
    }

    @Test
    void shouldRejectANullLinkId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new LinkId(null, SampleValues.uri(), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("linkId value must not be null");
    }

    @Test
    void shouldRejectANullLinkIdScheme() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new LinkId(SampleValues.nonEmptyScheme(), null, SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("linkIdScheme is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        LinkId linkId = new LinkId(SampleValues.nonEmptyScheme(), SampleValues.uri(), SampleValues.id());
        NonEmptyScheme newValue = SampleValues.nonEmptyScheme();
        NonEmptyURI newLinkIdScheme = SampleValues.uri();
        Id newId = SampleValues.id();

        linkId.setLinkId(newValue);
        assertThat(linkId.getLinkId()).isSameAs(newValue);
        linkId.setLinkIdScheme(newLinkIdScheme);
        assertThat(linkId.getLinkIdScheme()).isSameAs(newLinkIdScheme);
        linkId.setId(newId);
        assertThat(linkId.getId()).isSameAs(newId);
    }

    @Test
    void shouldRejectANullLinkIdInTheSetterAndKeepThePreviousOne() {
        LinkId linkId = new LinkId(SampleValues.nonEmptyScheme(), SampleValues.uri(), SampleValues.id());
        NonEmptyScheme before = linkId.getLinkId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> linkId.setLinkId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("linkId value must not be null");
        assertThat(linkId.getLinkId()).isSameAs(before);
    }

    @Test
    void shouldRejectANullLinkIdSchemeInTheSetterAndKeepThePreviousOne() {
        LinkId linkId = new LinkId(SampleValues.nonEmptyScheme(), SampleValues.uri(), SampleValues.id());
        NonEmptyURI before = linkId.getLinkIdScheme();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> linkId.setLinkIdScheme(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("linkIdScheme is required");
        assertThat(linkId.getLinkIdScheme()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheId() {
        LinkId linkId = new LinkId(SampleValues.nonEmptyScheme(), SampleValues.uri(), SampleValues.id());

        linkId.setId(null);

        assertThat(linkId.getId()).isNull();
    }
}
