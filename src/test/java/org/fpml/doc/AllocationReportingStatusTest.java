package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AllocationReportingStatusTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI allocationReportingStatusScheme = SampleValues.uri();

        AllocationReportingStatus allocationReportingStatus = new AllocationReportingStatus(value, allocationReportingStatusScheme);

        assertThat(allocationReportingStatus.getAllocationReportingStatus()).isSameAs(value);
        assertThat(allocationReportingStatus.getAllocationReportingStatusScheme()).isSameAs(allocationReportingStatusScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        AllocationReportingStatus allocationReportingStatus = new AllocationReportingStatus(SampleValues.scheme(), null);

        assertThat(allocationReportingStatus.getAllocationReportingStatusScheme()).isNull();
    }

    @Test
    void shouldRejectANullAllocationReportingStatus() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new AllocationReportingStatus(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("allocationReportingStatus value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        AllocationReportingStatus allocationReportingStatus = new AllocationReportingStatus(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newAllocationReportingStatusScheme = SampleValues.uri();

        allocationReportingStatus.setAllocationReportingStatus(newValue);
        assertThat(allocationReportingStatus.getAllocationReportingStatus()).isSameAs(newValue);
        allocationReportingStatus.setAllocationReportingStatusScheme(newAllocationReportingStatusScheme);
        assertThat(allocationReportingStatus.getAllocationReportingStatusScheme()).isSameAs(newAllocationReportingStatusScheme);
    }

    @Test
    void shouldRejectANullAllocationReportingStatusInTheSetterAndKeepThePreviousOne() {
        AllocationReportingStatus allocationReportingStatus = new AllocationReportingStatus(SampleValues.scheme(), SampleValues.uri());
        Scheme before = allocationReportingStatus.getAllocationReportingStatus();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> allocationReportingStatus.setAllocationReportingStatus(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("allocationReportingStatus value must not be null");
        assertThat(allocationReportingStatus.getAllocationReportingStatus()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheAllocationReportingStatusScheme() {
        AllocationReportingStatus allocationReportingStatus = new AllocationReportingStatus(SampleValues.scheme(), SampleValues.uri());

        allocationReportingStatus.setAllocationReportingStatusScheme(null);

        assertThat(allocationReportingStatus.getAllocationReportingStatusScheme()).isNull();
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        AllocationReportingStatus allocationReportingStatus = new AllocationReportingStatus(SampleValues.scheme());

        assertThat(allocationReportingStatus.getAllocationReportingStatusScheme().getNonEmptyURI()).isEqualTo(URI.create("http://www.fpml.org/coding-scheme/allocation-reporting-status"));
    }

    @Test
    void shouldRejectANullAllocationReportingStatusWithTheShortConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new AllocationReportingStatus(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("allocationReportingStatus value must not be null");
    }
}
