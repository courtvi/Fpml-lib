package org.fpml.doc;

import org.fpml.shared.NormalizedString;
import org.fpml.shared.Scheme;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApprovalsTest {

    private static final String MESSAGE = "at least one approval is required";

    private static Approval approval() {
        return new Approval(new ApprovalType(new Scheme("Credit")), new NormalizedString("Approved"), null, null, null, null);
    }

    @Test
    void shouldKeepTheApprovals() {
        Approval first = approval();
        Approval second = approval();

        Approvals approvals = new Approvals(List.of(first, second));

        assertThat(approvals.getApprovals()).containsExactly(first, second);
    }

    @Test
    void shouldRequireAtLeastOneApproval() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Approvals(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
        assertThatThrownBy(() -> new Approvals(List.of()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
    }

    @Test
    void shouldReplaceTheApprovals() {
        Approvals approvals = new Approvals(List.of(approval()));
        Approval other = approval();

        approvals.setApprovals(List.of(other));

        assertThat(approvals.getApprovals()).containsExactly(other);
    }

    @Test
    void shouldRejectAnEmptyListInTheSetterAndKeepThePreviousOne() {
        Approval approval = approval();
        Approvals approvals = new Approvals(List.of(approval));

        //noinspection DataFlowIssue
        assertThatThrownBy(() -> approvals.setApprovals(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
        assertThatThrownBy(() -> approvals.setApprovals(List.of()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
        assertThat(approvals.getApprovals()).containsExactly(approval);
    }

    @Test
    void shouldCopyTheList() {
        List<Approval> list = new ArrayList<>(List.of(approval()));
        Approvals approvals = new Approvals(list);

        list.add(approval());

        assertThat(approvals.getApprovals()).hasSize(1);
        assertThatThrownBy(() -> approvals.getApprovals().add(approval()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}