package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.shared.NonEmptyNormalizedString;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ReasonTest {

    @Test
    void shouldKeepEveryElement() {
        ReasonCode reasonCode = SampleValues.reasonCode();
        ProblemLocation location = SampleValues.problemLocation();
        NonEmptyNormalizedString description = SampleValues.nonEmptyNormalizedString();
        Validation validationRuleId = SampleValues.validation();
        List<AdditionalData> additionalData = List.of(SampleValues.additionalData());

        Reason reason = new Reason(reasonCode, location, description, validationRuleId, additionalData);

        assertThat(reason.getLocation()).isSameAs(location);
        assertThat(reason.getDescription()).isSameAs(description);
        assertThat(reason.getValidationRuleId()).isSameAs(validationRuleId);
        assertThat(reason.getAdditionalData()).containsExactlyElementsOf(additionalData);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        Reason reason = new Reason(SampleValues.reasonCode(), null, null, null, null);

        assertThat(reason.getLocation()).isNull();
        assertThat(reason.getDescription()).isNull();
        assertThat(reason.getValidationRuleId()).isNull();
        assertThat(reason.getAdditionalData()).isEmpty();
    }

    @Test
    void shouldRejectANullReasonCode() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Reason(null, SampleValues.problemLocation(), SampleValues.nonEmptyNormalizedString(), SampleValues.validation(), List.of(SampleValues.additionalData())))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("reasonCode is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        Reason reason = new Reason(SampleValues.reasonCode(), SampleValues.problemLocation(), SampleValues.nonEmptyNormalizedString(), SampleValues.validation(), List.of(SampleValues.additionalData()));
        ProblemLocation newLocation = SampleValues.problemLocation();
        NonEmptyNormalizedString newDescription = SampleValues.nonEmptyNormalizedString();
        Validation newValidationRuleId = SampleValues.validation();
        List<AdditionalData> newAdditionalData = List.of(SampleValues.additionalData());

        reason.setLocation(newLocation);
        assertThat(reason.getLocation()).isSameAs(newLocation);
        reason.setDescription(newDescription);
        assertThat(reason.getDescription()).isSameAs(newDescription);
        reason.setValidationRuleId(newValidationRuleId);
        assertThat(reason.getValidationRuleId()).isSameAs(newValidationRuleId);
        reason.setAdditionalData(newAdditionalData);
        assertThat(reason.getAdditionalData()).containsExactlyElementsOf(newAdditionalData);
    }

    @Test
    void shouldRemoveTheLocation() {
        Reason reason = new Reason(SampleValues.reasonCode(), SampleValues.problemLocation(), SampleValues.nonEmptyNormalizedString(), SampleValues.validation(), List.of(SampleValues.additionalData()));

        reason.setLocation(null);

        assertThat(reason.getLocation()).isNull();
    }

    @Test
    void shouldRemoveTheDescription() {
        Reason reason = new Reason(SampleValues.reasonCode(), SampleValues.problemLocation(), SampleValues.nonEmptyNormalizedString(), SampleValues.validation(), List.of(SampleValues.additionalData()));

        reason.setDescription(null);

        assertThat(reason.getDescription()).isNull();
    }

    @Test
    void shouldRemoveTheValidationRuleId() {
        Reason reason = new Reason(SampleValues.reasonCode(), SampleValues.problemLocation(), SampleValues.nonEmptyNormalizedString(), SampleValues.validation(), List.of(SampleValues.additionalData()));

        reason.setValidationRuleId(null);

        assertThat(reason.getValidationRuleId()).isNull();
    }

    @Test
    void shouldRemoveTheAdditionalData() {
        Reason reason = new Reason(SampleValues.reasonCode(), SampleValues.problemLocation(), SampleValues.nonEmptyNormalizedString(), SampleValues.validation(), List.of(SampleValues.additionalData()));

        reason.setAdditionalData(null);

        assertThat(reason.getAdditionalData()).isEmpty();
    }

    @Test
    void shouldCopyTheAdditionalData() {
        List<AdditionalData> source = new ArrayList<>(List.of(SampleValues.additionalData()));
        Reason reason = new Reason(SampleValues.reasonCode(), SampleValues.problemLocation(), SampleValues.nonEmptyNormalizedString(), SampleValues.validation(), source);
        source.add(SampleValues.additionalData());

        assertThat(reason.getAdditionalData()).hasSize(1);
        assertThatThrownBy(() -> reason.getAdditionalData().add(SampleValues.additionalData()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
