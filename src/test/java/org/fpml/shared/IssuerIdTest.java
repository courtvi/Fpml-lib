package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class IssuerIdTest {

    @Test
    void shouldKeepEveryElement() {
        NonEmptyScheme value = SampleValues.nonEmptyScheme();
        NonEmptyURI issuerIdScheme = SampleValues.uri();

        IssuerId issuerId = new IssuerId(value, issuerIdScheme);

        assertThat(issuerId.getIssuerId()).isSameAs(value);
        assertThat(issuerId.getIssuerIdScheme()).isSameAs(issuerIdScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        IssuerId issuerId = new IssuerId(SampleValues.nonEmptyScheme(), null);

        assertThat(issuerId.getIssuerIdScheme()).isNull();
    }

    @Test
    void shouldRejectANullIssuerId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new IssuerId(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("issuerId value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        IssuerId issuerId = new IssuerId(SampleValues.nonEmptyScheme(), SampleValues.uri());
        NonEmptyScheme newValue = SampleValues.nonEmptyScheme();
        NonEmptyURI newIssuerIdScheme = SampleValues.uri();

        issuerId.setIssuerId(newValue);
        assertThat(issuerId.getIssuerId()).isSameAs(newValue);
        issuerId.setIssuerIdScheme(newIssuerIdScheme);
        assertThat(issuerId.getIssuerIdScheme()).isSameAs(newIssuerIdScheme);
    }

    @Test
    void shouldRejectANullIssuerIdInTheSetterAndKeepThePreviousOne() {
        IssuerId issuerId = new IssuerId(SampleValues.nonEmptyScheme(), SampleValues.uri());
        NonEmptyScheme before = issuerId.getIssuerId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> issuerId.setIssuerId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("issuerId value must not be null");
        assertThat(issuerId.getIssuerId()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheIssuerIdScheme() {
        IssuerId issuerId = new IssuerId(SampleValues.nonEmptyScheme(), SampleValues.uri());

        issuerId.setIssuerIdScheme(null);

        assertThat(issuerId.getIssuerIdScheme()).isNull();
    }
}
