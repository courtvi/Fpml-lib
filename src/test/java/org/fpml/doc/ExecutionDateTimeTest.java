package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.shared.NonEmptyURI;
import org.fpml.xsd.XsdDateTime;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ExecutionDateTimeTest {

    @Test
    void shouldKeepEveryElement() {
        XsdDateTime value = SampleValues.xsdDateTime();
        NonEmptyURI executionDateTimeScheme = SampleValues.uri();

        ExecutionDateTime executionDateTime = new ExecutionDateTime(value, executionDateTimeScheme);

        assertThat(executionDateTime.getValue()).isSameAs(value);
        assertThat(executionDateTime.getExecutionDateTimeScheme()).isSameAs(executionDateTimeScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        ExecutionDateTime executionDateTime = new ExecutionDateTime(SampleValues.xsdDateTime(), null);

        assertThat(executionDateTime.getExecutionDateTimeScheme()).isNull();
    }

    @Test
    void shouldRejectANullExecutionDateTime() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExecutionDateTime(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("ExecutionDateTime value is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        ExecutionDateTime executionDateTime = new ExecutionDateTime(SampleValues.xsdDateTime(), SampleValues.uri());
        XsdDateTime newValue = SampleValues.xsdDateTime();
        NonEmptyURI newExecutionDateTimeScheme = SampleValues.uri();

        executionDateTime.setValue(newValue);
        assertThat(executionDateTime.getValue()).isSameAs(newValue);
        executionDateTime.setExecutionDateTimeScheme(newExecutionDateTimeScheme);
        assertThat(executionDateTime.getExecutionDateTimeScheme()).isSameAs(newExecutionDateTimeScheme);
    }

    @Test
    void shouldRejectANullExecutionDateTimeInTheSetterAndKeepThePreviousOne() {
        ExecutionDateTime executionDateTime = new ExecutionDateTime(SampleValues.xsdDateTime(), SampleValues.uri());
        XsdDateTime before = executionDateTime.getValue();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> executionDateTime.setValue(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("ExecutionDateTime value is required");
        assertThat(executionDateTime.getValue()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheExecutionDateTimeScheme() {
        ExecutionDateTime executionDateTime = new ExecutionDateTime(SampleValues.xsdDateTime(), SampleValues.uri());

        executionDateTime.setExecutionDateTimeScheme(null);

        assertThat(executionDateTime.getExecutionDateTimeScheme()).isNull();
    }
}
