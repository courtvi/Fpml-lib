package org.fpml.msg;

import org.fpml.SampleValues;
import org.fpml.doc.AdditionalData;
import org.fpml.doc.Reason;
import org.fpml.doc.Validation;
import org.fpml.doc.VersionAttributes;
import org.fpml.xsd.PositiveInteger;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ExceptionMessageTest {

    @Test
    void shouldKeepEveryElement() {
        VersionAttributes versionAttributes = SampleValues.versionAttributes();
        ExceptionMessageHeader header = SampleValues.exceptionMessageHeader();
        List<Validation> validations = List.of(SampleValues.validation());
        CorrelationId parentCorrelationId = SampleValues.correlationId();
        CorrelationId correlationId = SampleValues.correlationId();
        PositiveInteger sequenceNumber = SampleValues.positiveInteger();
        List<Reason> reasons = List.of(SampleValues.reason());
        AdditionalData additionalData = SampleValues.additionalData();

        ExceptionMessage exceptionMessage = new ExceptionMessage(versionAttributes, header, validations, parentCorrelationId, correlationId, sequenceNumber, reasons, additionalData);

        assertThat(exceptionMessage.getVersionAttributes()).isSameAs(versionAttributes);
        assertThat(exceptionMessage.getHeader()).isSameAs(header);
        assertThat(exceptionMessage.getValidations()).containsExactlyElementsOf(validations);
        assertThat(exceptionMessage.getParentCorrelationId()).isSameAs(parentCorrelationId);
        assertThat(exceptionMessage.getCorrelationId()).isSameAs(correlationId);
        assertThat(exceptionMessage.getSequenceNumber()).isSameAs(sequenceNumber);
        assertThat(exceptionMessage.getReasons()).containsExactlyElementsOf(reasons);
        assertThat(exceptionMessage.getAdditionalData()).isSameAs(additionalData);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        ExceptionMessage exceptionMessage = new ExceptionMessage(SampleValues.versionAttributes(), SampleValues.exceptionMessageHeader(), null, null, SampleValues.correlationId(), null, List.of(SampleValues.reason()), null);

        assertThat(exceptionMessage.getValidations()).isEmpty();
        assertThat(exceptionMessage.getParentCorrelationId()).isNull();
        assertThat(exceptionMessage.getSequenceNumber()).isNull();
        assertThat(exceptionMessage.getAdditionalData()).isNull();
    }

    @Test
    void shouldRejectANullVersionAttributes() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExceptionMessage(null, SampleValues.exceptionMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), List.of(SampleValues.reason()), SampleValues.additionalData()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("fpmlVersion is required");
    }

    @Test
    void shouldRejectANullHeader() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExceptionMessage(SampleValues.versionAttributes(), null, List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), List.of(SampleValues.reason()), SampleValues.additionalData()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("header is required");
    }

    @Test
    void shouldRejectANullCorrelationId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExceptionMessage(SampleValues.versionAttributes(), SampleValues.exceptionMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), null, SampleValues.positiveInteger(), List.of(SampleValues.reason()), SampleValues.additionalData()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("parentCorrelationId and sequenceNumber require a correlationId");
    }

    @Test
    void shouldRejectANullReasons() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ExceptionMessage(SampleValues.versionAttributes(), SampleValues.exceptionMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), null, SampleValues.additionalData()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one reason is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        ExceptionMessage exceptionMessage = new ExceptionMessage(SampleValues.versionAttributes(), SampleValues.exceptionMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), List.of(SampleValues.reason()), SampleValues.additionalData());
        VersionAttributes newVersionAttributes = SampleValues.versionAttributes();
        ExceptionMessageHeader newHeader = SampleValues.exceptionMessageHeader();
        List<Validation> newValidations = List.of(SampleValues.validation());
        CorrelationId newParentCorrelationId = SampleValues.correlationId();
        CorrelationId newCorrelationId = SampleValues.correlationId();
        PositiveInteger newSequenceNumber = SampleValues.positiveInteger();
        List<Reason> newReasons = List.of(SampleValues.reason());
        AdditionalData newAdditionalData = SampleValues.additionalData();

        exceptionMessage.setVersionAttributes(newVersionAttributes);
        assertThat(exceptionMessage.getVersionAttributes()).isSameAs(newVersionAttributes);
        exceptionMessage.setHeader(newHeader);
        assertThat(exceptionMessage.getHeader()).isSameAs(newHeader);
        exceptionMessage.setValidations(newValidations);
        assertThat(exceptionMessage.getValidations()).containsExactlyElementsOf(newValidations);
        exceptionMessage.setParentCorrelationId(newParentCorrelationId);
        assertThat(exceptionMessage.getParentCorrelationId()).isSameAs(newParentCorrelationId);
        exceptionMessage.setCorrelationId(newCorrelationId);
        assertThat(exceptionMessage.getCorrelationId()).isSameAs(newCorrelationId);
        exceptionMessage.setSequenceNumber(newSequenceNumber);
        assertThat(exceptionMessage.getSequenceNumber()).isSameAs(newSequenceNumber);
        exceptionMessage.setReasons(newReasons);
        assertThat(exceptionMessage.getReasons()).containsExactlyElementsOf(newReasons);
        exceptionMessage.setAdditionalData(newAdditionalData);
        assertThat(exceptionMessage.getAdditionalData()).isSameAs(newAdditionalData);
    }

    @Test
    void shouldRejectANullVersionAttributesInTheSetterAndKeepThePreviousOne() {
        ExceptionMessage exceptionMessage = new ExceptionMessage(SampleValues.versionAttributes(), SampleValues.exceptionMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), List.of(SampleValues.reason()), SampleValues.additionalData());
        VersionAttributes before = exceptionMessage.getVersionAttributes();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> exceptionMessage.setVersionAttributes(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("fpmlVersion is required");
        assertThat(exceptionMessage.getVersionAttributes()).isSameAs(before);
    }

    @Test
    void shouldRejectANullHeaderInTheSetterAndKeepThePreviousOne() {
        ExceptionMessage exceptionMessage = new ExceptionMessage(SampleValues.versionAttributes(), SampleValues.exceptionMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), List.of(SampleValues.reason()), SampleValues.additionalData());
        ExceptionMessageHeader before = exceptionMessage.getHeader();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> exceptionMessage.setHeader(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("header is required");
        assertThat(exceptionMessage.getHeader()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheValidations() {
        ExceptionMessage exceptionMessage = new ExceptionMessage(SampleValues.versionAttributes(), SampleValues.exceptionMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), List.of(SampleValues.reason()), SampleValues.additionalData());

        exceptionMessage.setValidations(null);

        assertThat(exceptionMessage.getValidations()).isEmpty();
    }

    @Test
    void shouldRemoveTheParentCorrelationId() {
        ExceptionMessage exceptionMessage = new ExceptionMessage(SampleValues.versionAttributes(), SampleValues.exceptionMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), List.of(SampleValues.reason()), SampleValues.additionalData());

        exceptionMessage.setParentCorrelationId(null);

        assertThat(exceptionMessage.getParentCorrelationId()).isNull();
    }

    @Test
    void shouldRemoveTheCorrelationId() {
        ExceptionMessage exceptionMessage = new ExceptionMessage(SampleValues.versionAttributes(), SampleValues.exceptionMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), List.of(SampleValues.reason()), SampleValues.additionalData());

        exceptionMessage.setCorrelationId(null);

        assertThat(exceptionMessage.getCorrelationId()).isNull();
    }

    @Test
    void shouldRemoveTheSequenceNumber() {
        ExceptionMessage exceptionMessage = new ExceptionMessage(SampleValues.versionAttributes(), SampleValues.exceptionMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), List.of(SampleValues.reason()), SampleValues.additionalData());

        exceptionMessage.setSequenceNumber(null);

        assertThat(exceptionMessage.getSequenceNumber()).isNull();
    }

    @Test
    void shouldRemoveTheReasons() {
        ExceptionMessage exceptionMessage = new ExceptionMessage(SampleValues.versionAttributes(), SampleValues.exceptionMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), List.of(SampleValues.reason()), SampleValues.additionalData());

        exceptionMessage.setReasons(null);

        assertThat(exceptionMessage.getReasons()).isEmpty();
    }

    @Test
    void shouldRemoveTheAdditionalData() {
        ExceptionMessage exceptionMessage = new ExceptionMessage(SampleValues.versionAttributes(), SampleValues.exceptionMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), List.of(SampleValues.reason()), SampleValues.additionalData());

        exceptionMessage.setAdditionalData(null);

        assertThat(exceptionMessage.getAdditionalData()).isNull();
    }

    @Test
    void shouldCopyTheValidations() {
        List<Validation> source = new ArrayList<>(List.of(SampleValues.validation()));
        ExceptionMessage exceptionMessage = new ExceptionMessage(SampleValues.versionAttributes(), SampleValues.exceptionMessageHeader(), source, SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), List.of(SampleValues.reason()), SampleValues.additionalData());
        source.add(SampleValues.validation());

        assertThat(exceptionMessage.getValidations()).hasSize(1);
        assertThatThrownBy(() -> exceptionMessage.getValidations().add(SampleValues.validation()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldCopyTheReasons() {
        List<Reason> source = new ArrayList<>(List.of(SampleValues.reason()));
        ExceptionMessage exceptionMessage = new ExceptionMessage(SampleValues.versionAttributes(), SampleValues.exceptionMessageHeader(), List.of(SampleValues.validation()), SampleValues.correlationId(), SampleValues.correlationId(), SampleValues.positiveInteger(), source, SampleValues.additionalData());
        source.add(SampleValues.reason());

        assertThat(exceptionMessage.getReasons()).hasSize(1);
        assertThatThrownBy(() -> exceptionMessage.getReasons().add(SampleValues.reason()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
