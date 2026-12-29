package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.shared.AccountReference;
import org.fpml.shared.PartyReference;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PartyTradeInformationTest {

    @Test
    void shouldKeepEveryElement() {
        PartyReference partyReference = SampleValues.partyReference();
        AccountReference accountReference = SampleValues.accountReference();
        Boolean isAccountingHedge = Boolean.TRUE;
        ExecutionDateTime executionDateTime = SampleValues.executionDateTime();
        Boolean intentToClear = Boolean.TRUE;
        Boolean nonStandardTerms = Boolean.TRUE;
        Boolean offMarketPrice = Boolean.TRUE;
        Boolean compressedTrade = Boolean.TRUE;
        Boolean isDisputed = Boolean.TRUE;

        PartyTradeInformation partyTradeInformation = new PartyTradeInformation(partyReference, accountReference, isAccountingHedge, executionDateTime, intentToClear, nonStandardTerms, offMarketPrice, compressedTrade, isDisputed);

        assertThat(partyTradeInformation.getPartyReference()).isSameAs(partyReference);
        assertThat(partyTradeInformation.getAccountReference()).isSameAs(accountReference);
        assertThat(partyTradeInformation.getIsAccountingHedge()).isSameAs(isAccountingHedge);
        assertThat(partyTradeInformation.getExecutionDateTime()).isSameAs(executionDateTime);
        assertThat(partyTradeInformation.getIntentToClear()).isSameAs(intentToClear);
        assertThat(partyTradeInformation.getNonStandardTerms()).isSameAs(nonStandardTerms);
        assertThat(partyTradeInformation.getOffMarketPrice()).isSameAs(offMarketPrice);
        assertThat(partyTradeInformation.getCompressedTrade()).isSameAs(compressedTrade);
        assertThat(partyTradeInformation.getIsDisputed()).isSameAs(isDisputed);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        PartyTradeInformation partyTradeInformation = new PartyTradeInformation(SampleValues.partyReference(), null, null, null, null, null, null, null, null);

        assertThat(partyTradeInformation.getAccountReference()).isNull();
        assertThat(partyTradeInformation.getIsAccountingHedge()).isNull();
        assertThat(partyTradeInformation.getExecutionDateTime()).isNull();
        assertThat(partyTradeInformation.getIntentToClear()).isNull();
        assertThat(partyTradeInformation.getNonStandardTerms()).isNull();
        assertThat(partyTradeInformation.getOffMarketPrice()).isNull();
        assertThat(partyTradeInformation.getCompressedTrade()).isNull();
        assertThat(partyTradeInformation.getIsDisputed()).isNull();
    }

    @Test
    void shouldRejectANullPartyReference() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PartyTradeInformation(null, SampleValues.accountReference(), Boolean.TRUE, SampleValues.executionDateTime(), Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("partyReference is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        PartyTradeInformation partyTradeInformation = new PartyTradeInformation(SampleValues.partyReference(), SampleValues.accountReference(), Boolean.TRUE, SampleValues.executionDateTime(), Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);
        PartyReference newPartyReference = SampleValues.partyReference();
        AccountReference newAccountReference = SampleValues.accountReference();
        Boolean newIsAccountingHedge = Boolean.FALSE;
        ExecutionDateTime newExecutionDateTime = SampleValues.executionDateTime();
        Boolean newIntentToClear = Boolean.FALSE;
        Boolean newNonStandardTerms = Boolean.FALSE;
        Boolean newOffMarketPrice = Boolean.FALSE;
        Boolean newCompressedTrade = Boolean.FALSE;
        Boolean newIsDisputed = Boolean.FALSE;

        partyTradeInformation.setPartyReference(newPartyReference);
        assertThat(partyTradeInformation.getPartyReference()).isSameAs(newPartyReference);
        partyTradeInformation.setAccountReference(newAccountReference);
        assertThat(partyTradeInformation.getAccountReference()).isSameAs(newAccountReference);
        partyTradeInformation.setIsAccountingHedge(newIsAccountingHedge);
        assertThat(partyTradeInformation.getIsAccountingHedge()).isSameAs(newIsAccountingHedge);
        partyTradeInformation.setExecutionDateTime(newExecutionDateTime);
        assertThat(partyTradeInformation.getExecutionDateTime()).isSameAs(newExecutionDateTime);
        partyTradeInformation.setIntentToClear(newIntentToClear);
        assertThat(partyTradeInformation.getIntentToClear()).isSameAs(newIntentToClear);
        partyTradeInformation.setNonStandardTerms(newNonStandardTerms);
        assertThat(partyTradeInformation.getNonStandardTerms()).isSameAs(newNonStandardTerms);
        partyTradeInformation.setOffMarketPrice(newOffMarketPrice);
        assertThat(partyTradeInformation.getOffMarketPrice()).isSameAs(newOffMarketPrice);
        partyTradeInformation.setCompressedTrade(newCompressedTrade);
        assertThat(partyTradeInformation.getCompressedTrade()).isSameAs(newCompressedTrade);
        partyTradeInformation.setIsDisputed(newIsDisputed);
        assertThat(partyTradeInformation.getIsDisputed()).isSameAs(newIsDisputed);
    }

    @Test
    void shouldRejectANullPartyReferenceInTheSetterAndKeepThePreviousOne() {
        PartyTradeInformation partyTradeInformation = new PartyTradeInformation(SampleValues.partyReference(), SampleValues.accountReference(), Boolean.TRUE, SampleValues.executionDateTime(), Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);
        PartyReference before = partyTradeInformation.getPartyReference();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> partyTradeInformation.setPartyReference(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("partyReference is required");
        assertThat(partyTradeInformation.getPartyReference()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheAccountReference() {
        PartyTradeInformation partyTradeInformation = new PartyTradeInformation(SampleValues.partyReference(), SampleValues.accountReference(), Boolean.TRUE, SampleValues.executionDateTime(), Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);

        partyTradeInformation.setAccountReference(null);

        assertThat(partyTradeInformation.getAccountReference()).isNull();
    }

    @Test
    void shouldRemoveTheIsAccountingHedge() {
        PartyTradeInformation partyTradeInformation = new PartyTradeInformation(SampleValues.partyReference(), SampleValues.accountReference(), Boolean.TRUE, SampleValues.executionDateTime(), Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);

        partyTradeInformation.setIsAccountingHedge(null);

        assertThat(partyTradeInformation.getIsAccountingHedge()).isNull();
    }

    @Test
    void shouldRemoveTheExecutionDateTime() {
        PartyTradeInformation partyTradeInformation = new PartyTradeInformation(SampleValues.partyReference(), SampleValues.accountReference(), Boolean.TRUE, SampleValues.executionDateTime(), Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);

        partyTradeInformation.setExecutionDateTime(null);

        assertThat(partyTradeInformation.getExecutionDateTime()).isNull();
    }

    @Test
    void shouldRemoveTheIntentToClear() {
        PartyTradeInformation partyTradeInformation = new PartyTradeInformation(SampleValues.partyReference(), SampleValues.accountReference(), Boolean.TRUE, SampleValues.executionDateTime(), Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);

        partyTradeInformation.setIntentToClear(null);

        assertThat(partyTradeInformation.getIntentToClear()).isNull();
    }

    @Test
    void shouldRemoveTheNonStandardTerms() {
        PartyTradeInformation partyTradeInformation = new PartyTradeInformation(SampleValues.partyReference(), SampleValues.accountReference(), Boolean.TRUE, SampleValues.executionDateTime(), Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);

        partyTradeInformation.setNonStandardTerms(null);

        assertThat(partyTradeInformation.getNonStandardTerms()).isNull();
    }

    @Test
    void shouldRemoveTheOffMarketPrice() {
        PartyTradeInformation partyTradeInformation = new PartyTradeInformation(SampleValues.partyReference(), SampleValues.accountReference(), Boolean.TRUE, SampleValues.executionDateTime(), Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);

        partyTradeInformation.setOffMarketPrice(null);

        assertThat(partyTradeInformation.getOffMarketPrice()).isNull();
    }

    @Test
    void shouldRemoveTheCompressedTrade() {
        PartyTradeInformation partyTradeInformation = new PartyTradeInformation(SampleValues.partyReference(), SampleValues.accountReference(), Boolean.TRUE, SampleValues.executionDateTime(), Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);

        partyTradeInformation.setCompressedTrade(null);

        assertThat(partyTradeInformation.getCompressedTrade()).isNull();
    }

    @Test
    void shouldRemoveTheIsDisputed() {
        PartyTradeInformation partyTradeInformation = new PartyTradeInformation(SampleValues.partyReference(), SampleValues.accountReference(), Boolean.TRUE, SampleValues.executionDateTime(), Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);

        partyTradeInformation.setIsDisputed(null);

        assertThat(partyTradeInformation.getIsDisputed()).isNull();
    }
}
