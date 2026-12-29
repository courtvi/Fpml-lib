package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ValidationTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI validationScheme = SampleValues.uri();

        Validation validation = new Validation(value, validationScheme);

        assertThat(validation.getValidation()).isSameAs(value);
        assertThat(validation.getValidationScheme()).isSameAs(validationScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        Validation validation = new Validation(SampleValues.scheme(), null);

        assertThat(validation.getValidationScheme()).isNull();
    }

    @Test
    void shouldRejectANullValidation() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Validation(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("validation value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        Validation validation = new Validation(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newValidationScheme = SampleValues.uri();

        validation.setValidation(newValue);
        assertThat(validation.getValidation()).isSameAs(newValue);
        validation.setValidationScheme(newValidationScheme);
        assertThat(validation.getValidationScheme()).isSameAs(newValidationScheme);
    }

    @Test
    void shouldRejectANullValidationInTheSetterAndKeepThePreviousOne() {
        Validation validation = new Validation(SampleValues.scheme(), SampleValues.uri());
        Scheme before = validation.getValidation();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> validation.setValidation(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("validation value must not be null");
        assertThat(validation.getValidation()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheValidationScheme() {
        Validation validation = new Validation(SampleValues.scheme(), SampleValues.uri());

        validation.setValidationScheme(null);

        assertThat(validation.getValidationScheme()).isNull();
    }
}
