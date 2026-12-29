package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PersonIdTest {

    @Test
    void shouldKeepEveryElement() {
        NonEmptyScheme value = SampleValues.nonEmptyScheme();
        NonEmptyURI personIdScheme = SampleValues.uri();

        PersonId personId = new PersonId(value, personIdScheme);

        assertThat(personId.getPersonId()).isSameAs(value);
        assertThat(personId.getPersonIdScheme()).isSameAs(personIdScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        PersonId personId = new PersonId(SampleValues.nonEmptyScheme(), null);

        assertThat(personId.getPersonIdScheme()).isNull();
    }

    @Test
    void shouldRejectANullPersonId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PersonId(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("personId value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        PersonId personId = new PersonId(SampleValues.nonEmptyScheme(), SampleValues.uri());
        NonEmptyScheme newValue = SampleValues.nonEmptyScheme();
        NonEmptyURI newPersonIdScheme = SampleValues.uri();

        personId.setPersonId(newValue);
        assertThat(personId.getPersonId()).isSameAs(newValue);
        personId.setPersonIdScheme(newPersonIdScheme);
        assertThat(personId.getPersonIdScheme()).isSameAs(newPersonIdScheme);
    }

    @Test
    void shouldRejectANullPersonIdInTheSetterAndKeepThePreviousOne() {
        PersonId personId = new PersonId(SampleValues.nonEmptyScheme(), SampleValues.uri());
        NonEmptyScheme before = personId.getPersonId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> personId.setPersonId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("personId value must not be null");
        assertThat(personId.getPersonId()).isSameAs(before);
    }

    @Test
    void shouldRemoveThePersonIdScheme() {
        PersonId personId = new PersonId(SampleValues.nonEmptyScheme(), SampleValues.uri());

        personId.setPersonIdScheme(null);

        assertThat(personId.getPersonIdScheme()).isNull();
    }
}
