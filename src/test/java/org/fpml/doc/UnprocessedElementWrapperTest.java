package org.fpml.doc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class UnprocessedElementWrapperTest {

    @Test
    void shouldKeepOneElement() {
        UnprocessedElementWrapper wrapper = new UnprocessedElementWrapper("<trade id=\"t1\">text</trade>");

        assertThat(wrapper.getXml()).isEqualTo("<trade id=\"t1\">text</trade>");
    }

    @Test
    void shouldRemoveTheIndentationBetweenElements() {
        UnprocessedElementWrapper wrapper = new UnprocessedElementWrapper("""
                <trade>
                    <tradeHeader>
                        <tradeDate>2026-12-29</tradeDate>
                    </tradeHeader>
                </trade>
                """);

        assertThat(wrapper.getXml()).isEqualTo("<trade><tradeHeader><tradeDate>2026-12-29</tradeDate></tradeHeader></trade>");
    }

    @Test
    void shouldKeepTheTextOfALeafElement() {
        UnprocessedElementWrapper wrapper = new UnprocessedElementWrapper("<description>  two  spaces  </description>");

        assertThat(wrapper.getXml()).isEqualTo("<description>  two  spaces  </description>");
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   "})
    void shouldRejectAnEmptyXml(String xml) {
        assertThatThrownBy(() -> new UnprocessedElementWrapper(xml))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("UnprocessedElementWrapper xml must not be empty");
    }

    @Test
    void shouldRejectANullXml() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new UnprocessedElementWrapper(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("UnprocessedElementWrapper xml must not be empty");
    }

    @ParameterizedTest
    @ValueSource(strings = {"<trade>", "text", "<a/><b/>", "<!DOCTYPE a [<!ENTITY x \"y\">]><a>&x;</a>"})
    void shouldRejectAnXmlThatIsNotOneWellFormedElement(String xml) {
        assertThatThrownBy(() -> new UnprocessedElementWrapper(xml))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("UnprocessedElementWrapper expects one well-formed XML element");
    }

    @Test
    void shouldReplaceTheXml() {
        UnprocessedElementWrapper wrapper = new UnprocessedElementWrapper("<a/>");

        wrapper.setXml("<b>x</b>");

        assertThat(wrapper.getXml()).isEqualTo("<b>x</b>");
    }

    @Test
    void shouldRejectAnInvalidXmlInTheSetterAndKeepThePreviousOne() {
        UnprocessedElementWrapper wrapper = new UnprocessedElementWrapper("<a/>");

        assertThatThrownBy(() -> wrapper.setXml("<b>"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("UnprocessedElementWrapper expects one well-formed XML element");
        assertThat(wrapper.getXml()).isEqualTo("<a/>");
    }
}
