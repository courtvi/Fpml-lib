package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.xsd.Href;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AccountReferenceTest {

    @Test
    void shouldKeepEveryElement() {
        Href href = SampleValues.href();

        AccountReference accountReference = new AccountReference(href);

        assertThat(accountReference.getHref()).isSameAs(href);
    }

    @Test
    void shouldRejectANullHref() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new AccountReference(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("href must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        AccountReference accountReference = new AccountReference(SampleValues.href());
        Href newHref = SampleValues.href();

        accountReference.setHref(newHref);
        assertThat(accountReference.getHref()).isSameAs(newHref);
    }

    @Test
    void shouldRejectANullHrefInTheSetterAndKeepThePreviousOne() {
        AccountReference accountReference = new AccountReference(SampleValues.href());
        Href before = accountReference.getHref();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> accountReference.setHref(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("href must not be null");
        assertThat(accountReference.getHref()).isSameAs(before);
    }
}
