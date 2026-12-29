package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.shared.NormalizedString;
import org.fpml.shared.Token;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ProblemLocationTest {

    @Test
    void shouldKeepEveryElement() {
        NormalizedString value = SampleValues.normalizedString();
        Token locationType = SampleValues.token();

        ProblemLocation problemLocation = new ProblemLocation(value, locationType);

        assertThat(problemLocation.getProblemLocation()).isSameAs(value);
        assertThat(problemLocation.getLocationType()).isSameAs(locationType);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        ProblemLocation problemLocation = new ProblemLocation(SampleValues.normalizedString(), null);

        assertThat(problemLocation.getLocationType()).isNull();
    }

    @Test
    void shouldRejectANullProblemLocation() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new ProblemLocation(null, SampleValues.token()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("problemLocation value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        ProblemLocation problemLocation = new ProblemLocation(SampleValues.normalizedString(), SampleValues.token());
        NormalizedString newValue = SampleValues.normalizedString();
        Token newLocationType = SampleValues.token();

        problemLocation.setProblemLocation(newValue);
        assertThat(problemLocation.getProblemLocation()).isSameAs(newValue);
        problemLocation.setLocationType(newLocationType);
        assertThat(problemLocation.getLocationType()).isSameAs(newLocationType);
    }

    @Test
    void shouldRejectANullProblemLocationInTheSetterAndKeepThePreviousOne() {
        ProblemLocation problemLocation = new ProblemLocation(SampleValues.normalizedString(), SampleValues.token());
        NormalizedString before = problemLocation.getProblemLocation();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> problemLocation.setProblemLocation(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("problemLocation value must not be null");
        assertThat(problemLocation.getProblemLocation()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheLocationType() {
        ProblemLocation problemLocation = new ProblemLocation(SampleValues.normalizedString(), SampleValues.token());

        problemLocation.setLocationType(null);

        assertThat(problemLocation.getLocationType()).isNull();
    }
}
