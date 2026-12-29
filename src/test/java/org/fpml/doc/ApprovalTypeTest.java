package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApprovalTypeTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI approvalTypeScheme = SampleValues.uri();

        ApprovalType approvalType = new ApprovalType(value, approvalTypeScheme);

        assertThat(approvalType.getApprovalType()).isSameAs(value);
        assertThat(approvalType.getApprovalTypeScheme()).isSameAs(approvalTypeScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        ApprovalType approvalType = new ApprovalType(SampleValues.scheme(), null);

        assertThat(approvalType.getApprovalTypeScheme()).isNull();
    }

    @Test
    void shouldRejectANullApprovalType() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ApprovalType(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("approvalType value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        ApprovalType approvalType = new ApprovalType(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newApprovalTypeScheme = SampleValues.uri();

        approvalType.setApprovalType(newValue);
        assertThat(approvalType.getApprovalType()).isSameAs(newValue);
        approvalType.setApprovalTypeScheme(newApprovalTypeScheme);
        assertThat(approvalType.getApprovalTypeScheme()).isSameAs(newApprovalTypeScheme);
    }

    @Test
    void shouldRejectANullApprovalTypeInTheSetterAndKeepThePreviousOne() {
        ApprovalType approvalType = new ApprovalType(SampleValues.scheme(), SampleValues.uri());
        Scheme before = approvalType.getApprovalType();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> approvalType.setApprovalType(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("approvalType value must not be null");
        assertThat(approvalType.getApprovalType()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheApprovalTypeScheme() {
        ApprovalType approvalType = new ApprovalType(SampleValues.scheme(), SampleValues.uri());

        approvalType.setApprovalTypeScheme(null);

        assertThat(approvalType.getApprovalTypeScheme()).isNull();
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        ApprovalType approvalType = new ApprovalType(SampleValues.scheme());

        assertThat(approvalType.getApprovalTypeScheme().getNonEmptyURI()).isEqualTo(URI.create("http://www.fpml.org/coding-scheme/approval-type"));
    }

    @Test
    void shouldRejectANullApprovalTypeWithTheShortConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ApprovalType(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("approvalType value must not be null");
    }
}
