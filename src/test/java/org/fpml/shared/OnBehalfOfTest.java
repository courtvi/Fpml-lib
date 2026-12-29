package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OnBehalfOfTest {

    @Test
    void shouldKeepEveryElement() {
        PartyReference partyReference = SampleValues.partyReference();
        List<AccountReference> accountReferences = List.of(SampleValues.accountReference());

        OnBehalfOf onBehalfOf = new OnBehalfOf(partyReference, accountReferences);

        assertThat(onBehalfOf.getPartyReference()).isSameAs(partyReference);
        assertThat(onBehalfOf.getAccountReferences()).containsExactlyElementsOf(accountReferences);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        OnBehalfOf onBehalfOf = new OnBehalfOf(SampleValues.partyReference(), null);

        assertThat(onBehalfOf.getAccountReferences()).isEmpty();
    }

    @Test
    void shouldRejectANullPartyReference() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new OnBehalfOf(null, List.of(SampleValues.accountReference())))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("partyReference is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        OnBehalfOf onBehalfOf = new OnBehalfOf(SampleValues.partyReference(), List.of(SampleValues.accountReference()));
        PartyReference newPartyReference = SampleValues.partyReference();
        List<AccountReference> newAccountReferences = List.of(SampleValues.accountReference());

        onBehalfOf.setPartyReference(newPartyReference);
        assertThat(onBehalfOf.getPartyReference()).isSameAs(newPartyReference);
        onBehalfOf.setAccountReferences(newAccountReferences);
        assertThat(onBehalfOf.getAccountReferences()).containsExactlyElementsOf(newAccountReferences);
    }

    @Test
    void shouldRejectANullPartyReferenceInTheSetterAndKeepThePreviousOne() {
        OnBehalfOf onBehalfOf = new OnBehalfOf(SampleValues.partyReference(), List.of(SampleValues.accountReference()));
        PartyReference before = onBehalfOf.getPartyReference();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> onBehalfOf.setPartyReference(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("partyReference is required");
        assertThat(onBehalfOf.getPartyReference()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheAccountReferences() {
        OnBehalfOf onBehalfOf = new OnBehalfOf(SampleValues.partyReference(), List.of(SampleValues.accountReference()));

        onBehalfOf.setAccountReferences(null);

        assertThat(onBehalfOf.getAccountReferences()).isEmpty();
    }

    @Test
    void shouldCopyTheAccountReferences() {
        List<AccountReference> source = new ArrayList<>(List.of(SampleValues.accountReference()));
        OnBehalfOf onBehalfOf = new OnBehalfOf(SampleValues.partyReference(), source);
        source.add(SampleValues.accountReference());

        assertThat(onBehalfOf.getAccountReferences()).hasSize(1);
        assertThatThrownBy(() -> onBehalfOf.getAccountReferences().add(SampleValues.accountReference()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
