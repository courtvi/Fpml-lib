package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.shared.NonEmptyScheme;
import org.fpml.shared.NonEmptyURI;
import org.fpml.xsd.Id;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApprovalIdTest {

    @Test
    void shouldKeepEveryElement() {
        NonEmptyScheme value = SampleValues.nonEmptyScheme();
        NonEmptyURI approvalIdScheme = SampleValues.uri();
        Id id = SampleValues.id();

        ApprovalId approvalId = new ApprovalId(value, approvalIdScheme, id);

        assertThat(approvalId.getApprovalId()).isSameAs(value);
        assertThat(approvalId.getApprovalIdScheme()).isSameAs(approvalIdScheme);
        assertThat(approvalId.getId()).isSameAs(id);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        ApprovalId approvalId = new ApprovalId(SampleValues.nonEmptyScheme(), null, null);

        assertThat(approvalId.getApprovalIdScheme()).isNull();
        assertThat(approvalId.getId()).isNull();
    }

    @Test
    void shouldRejectANullApprovalId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ApprovalId(null, SampleValues.uri(), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("approvalId value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        ApprovalId approvalId = new ApprovalId(SampleValues.nonEmptyScheme(), SampleValues.uri(), SampleValues.id());
        NonEmptyScheme newValue = SampleValues.nonEmptyScheme();
        NonEmptyURI newApprovalIdScheme = SampleValues.uri();
        Id newId = SampleValues.id();

        approvalId.setApprovalId(newValue);
        assertThat(approvalId.getApprovalId()).isSameAs(newValue);
        approvalId.setApprovalIdScheme(newApprovalIdScheme);
        assertThat(approvalId.getApprovalIdScheme()).isSameAs(newApprovalIdScheme);
        approvalId.setId(newId);
        assertThat(approvalId.getId()).isSameAs(newId);
    }

    @Test
    void shouldRejectANullApprovalIdInTheSetterAndKeepThePreviousOne() {
        ApprovalId approvalId = new ApprovalId(SampleValues.nonEmptyScheme(), SampleValues.uri(), SampleValues.id());
        NonEmptyScheme before = approvalId.getApprovalId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> approvalId.setApprovalId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("approvalId value must not be null");
        assertThat(approvalId.getApprovalId()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheApprovalIdScheme() {
        ApprovalId approvalId = new ApprovalId(SampleValues.nonEmptyScheme(), SampleValues.uri(), SampleValues.id());

        approvalId.setApprovalIdScheme(null);

        assertThat(approvalId.getApprovalIdScheme()).isNull();
    }

    @Test
    void shouldRemoveTheId() {
        ApprovalId approvalId = new ApprovalId(SampleValues.nonEmptyScheme(), SampleValues.uri(), SampleValues.id());

        approvalId.setId(null);

        assertThat(approvalId.getId()).isNull();
    }
}
