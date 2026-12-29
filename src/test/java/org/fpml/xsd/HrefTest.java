package org.fpml.xsd;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class HrefTest {

    @ParameterizedTest
    @ValueSource(strings = {"party1", "Party1", "_party", "p", "party-1", "party.1", "party_1", "pàrty"})
    void shouldAcceptAnNcName(String value) {
        assertThat(new Href(value).getHref()).isEqualTo(value);
    }

    @Test
    void shouldRejectNull() {
        assertThatThrownBy(() -> new Href(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("href must not be null");
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "1party", "-party", ".party", "party 1", "ns:party", "party#1", "#party1"})
    void shouldRejectAValueThatIsNotAnNcName(String value) {
        assertThatThrownBy(() -> new Href(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Invalid href (XML NCName expected): " + value);
    }

    @Test
    void shouldReplaceTheValue() {
        Href href = new Href("party1");
        href.setHref("party2");
        assertThat(href.getHref()).isEqualTo("party2");
    }

}
