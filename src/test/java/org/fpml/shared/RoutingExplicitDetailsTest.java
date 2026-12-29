package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RoutingExplicitDetailsTest {

    @Test
    void shouldKeepEveryElement() {
        String routingName = "Bank";
        Address routingAddress = SampleValues.address();
        NonEmptyToken routingAccountNumber = new NonEmptyToken("12345");
        List<NonEmptyToken> routingReferenceTexts = List.of(new NonEmptyToken("Reference"));

        RoutingExplicitDetails routingExplicitDetails = new RoutingExplicitDetails(routingName, routingAddress, routingAccountNumber, routingReferenceTexts);

        assertThat(routingExplicitDetails.getRoutingName().getValue()).isEqualTo(routingName);
        assertThat(routingExplicitDetails.getRoutingAddress()).isSameAs(routingAddress);
        assertThat(routingExplicitDetails.getRoutingAccountNumber()).isSameAs(routingAccountNumber);
        assertThat(routingExplicitDetails.getRoutingReferenceTexts()).containsExactlyElementsOf(routingReferenceTexts);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        RoutingExplicitDetails routingExplicitDetails = new RoutingExplicitDetails("Bank", null, null, null);

        assertThat(routingExplicitDetails.getRoutingAddress()).isNull();
        assertThat(routingExplicitDetails.getRoutingAccountNumber()).isNull();
        assertThat(routingExplicitDetails.getRoutingReferenceTexts()).isEmpty();
    }

    @Test
    void shouldRejectANullRoutingName() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new RoutingExplicitDetails(null, SampleValues.address(), new NonEmptyToken("12345"), List.of(new NonEmptyToken("Reference"))))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("routingName is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        RoutingExplicitDetails routingExplicitDetails = new RoutingExplicitDetails("Bank", SampleValues.address(), new NonEmptyToken("12345"), List.of(new NonEmptyToken("Reference")));
        FpmlString newRoutingName = SampleValues.fpmlString();
        Address newRoutingAddress = SampleValues.address();
        NonEmptyToken newRoutingAccountNumber = SampleValues.nonEmptyToken();

        routingExplicitDetails.setRoutingName(newRoutingName);
        assertThat(routingExplicitDetails.getRoutingName()).isSameAs(newRoutingName);
        routingExplicitDetails.setRoutingAddress(newRoutingAddress);
        assertThat(routingExplicitDetails.getRoutingAddress()).isSameAs(newRoutingAddress);
        routingExplicitDetails.setRoutingAccountNumber(newRoutingAccountNumber);
        assertThat(routingExplicitDetails.getRoutingAccountNumber()).isSameAs(newRoutingAccountNumber);
    }

    @Test
    void shouldRejectANullRoutingNameInTheSetterAndKeepThePreviousOne() {
        RoutingExplicitDetails routingExplicitDetails = new RoutingExplicitDetails("Bank", SampleValues.address(), new NonEmptyToken("12345"), List.of(new NonEmptyToken("Reference")));
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> routingExplicitDetails.setRoutingName(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("routingName is required");
    }

    @Test
    void shouldRemoveTheRoutingAddress() {
        RoutingExplicitDetails routingExplicitDetails = new RoutingExplicitDetails("Bank", SampleValues.address(), new NonEmptyToken("12345"), List.of(new NonEmptyToken("Reference")));

        routingExplicitDetails.setRoutingAddress(null);

        assertThat(routingExplicitDetails.getRoutingAddress()).isNull();
    }

    @Test
    void shouldRemoveTheRoutingAccountNumber() {
        RoutingExplicitDetails routingExplicitDetails = new RoutingExplicitDetails("Bank", SampleValues.address(), new NonEmptyToken("12345"), List.of(new NonEmptyToken("Reference")));

        routingExplicitDetails.setRoutingAccountNumber(null);

        assertThat(routingExplicitDetails.getRoutingAccountNumber()).isNull();
    }

    @Test
    void shouldRemoveTheRoutingReferenceTexts() {
        RoutingExplicitDetails routingExplicitDetails = new RoutingExplicitDetails("Bank", SampleValues.address(), new NonEmptyToken("12345"), List.of(new NonEmptyToken("Reference")));

        routingExplicitDetails.setRoutingReferenceTexts(null);

        assertThat(routingExplicitDetails.getRoutingReferenceTexts()).isEmpty();
    }

    @Test
    void shouldCopyTheRoutingReferenceTexts() {
        List<NonEmptyToken> routingReferenceTexts = new ArrayList<>(List.of(new NonEmptyToken("Reference")));
        RoutingExplicitDetails routingExplicitDetails = new RoutingExplicitDetails("Bank", null, null, routingReferenceTexts);

        routingReferenceTexts.add(new NonEmptyToken("Other"));

        assertThat(routingExplicitDetails.getRoutingReferenceTexts()).hasSize(1);
        assertThatThrownBy(() -> routingExplicitDetails.getRoutingReferenceTexts().add(new NonEmptyToken("Other")))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldCopyTheRoutingReferenceTextsInTheSetter() {
        RoutingExplicitDetails routingExplicitDetails = new RoutingExplicitDetails("Bank", null, null, null);
        List<NonEmptyToken> routingReferenceTexts = new ArrayList<>(List.of(new NonEmptyToken("Reference")));

        routingExplicitDetails.setRoutingReferenceTexts(routingReferenceTexts);
        routingReferenceTexts.add(new NonEmptyToken("Other"));

        assertThat(routingExplicitDetails.getRoutingReferenceTexts()).hasSize(1);
        assertThatThrownBy(() -> routingExplicitDetails.getRoutingReferenceTexts().add(new NonEmptyToken("Other")))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
