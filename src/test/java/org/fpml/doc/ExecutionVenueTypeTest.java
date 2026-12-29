package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ExecutionVenueTypeTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI executionVenueTypeScheme = SampleValues.uri();

        ExecutionVenueType executionVenueType = new ExecutionVenueType(value, executionVenueTypeScheme);

        assertThat(executionVenueType.getExecutionVenueType()).isSameAs(value);
        assertThat(executionVenueType.getExecutionVenueTypeScheme()).isSameAs(executionVenueTypeScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        ExecutionVenueType executionVenueType = new ExecutionVenueType(SampleValues.scheme(), null);

        assertThat(executionVenueType.getExecutionVenueTypeScheme()).isNull();
    }

    @Test
    void shouldRejectANullExecutionVenueType() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExecutionVenueType(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("executionVenueType value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        ExecutionVenueType executionVenueType = new ExecutionVenueType(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newExecutionVenueTypeScheme = SampleValues.uri();

        executionVenueType.setExecutionVenueType(newValue);
        assertThat(executionVenueType.getExecutionVenueType()).isSameAs(newValue);
        executionVenueType.setExecutionVenueTypeScheme(newExecutionVenueTypeScheme);
        assertThat(executionVenueType.getExecutionVenueTypeScheme()).isSameAs(newExecutionVenueTypeScheme);
    }

    @Test
    void shouldRejectANullExecutionVenueTypeInTheSetterAndKeepThePreviousOne() {
        ExecutionVenueType executionVenueType = new ExecutionVenueType(SampleValues.scheme(), SampleValues.uri());
        Scheme before = executionVenueType.getExecutionVenueType();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> executionVenueType.setExecutionVenueType(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("executionVenueType value must not be null");
        assertThat(executionVenueType.getExecutionVenueType()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheExecutionVenueTypeScheme() {
        ExecutionVenueType executionVenueType = new ExecutionVenueType(SampleValues.scheme(), SampleValues.uri());

        executionVenueType.setExecutionVenueTypeScheme(null);

        assertThat(executionVenueType.getExecutionVenueTypeScheme()).isNull();
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        ExecutionVenueType executionVenueType = new ExecutionVenueType(SampleValues.scheme());

        assertThat(executionVenueType.getExecutionVenueTypeScheme().getNonEmptyURI()).isEqualTo(URI.create("http://www.fpml.org/coding-scheme/execution-venue-type"));
    }

    @Test
    void shouldRejectANullExecutionVenueTypeWithTheShortConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExecutionVenueType(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("executionVenueType value must not be null");
    }
}
