package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.xsd.Id;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AccountTest {

    @Test
    void shouldKeepEveryElement() {
        Id id = SampleValues.id();
        List<AccountId> accountIds = List.of(SampleValues.accountId());
        AccountName accountName = SampleValues.accountName();
        AccountType accountType = SampleValues.accountType();
        PartyReference accountBeneficiary = SampleValues.partyReference();
        PartyReference servicingParty = SampleValues.partyReference();

        Account account = new Account(id, accountIds, accountName, accountType, accountBeneficiary, servicingParty);

        assertThat(account.getId()).isSameAs(id);
        assertThat(account.getAccountIds()).containsExactlyElementsOf(accountIds);
        assertThat(account.getAccountName()).isSameAs(accountName);
        assertThat(account.getAccountType()).isSameAs(accountType);
        assertThat(account.getAccountBeneficiary()).isSameAs(accountBeneficiary);
        assertThat(account.getServicingParty()).isSameAs(servicingParty);
    }

    @Test
    void shouldRejectANullId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Account(null, List.of(SampleValues.accountId()), SampleValues.accountName(), SampleValues.accountType(), SampleValues.partyReference(), SampleValues.partyReference()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("id is required");
    }

    @Test
    void shouldRejectANullAccountIds() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new Account(SampleValues.id(), null, SampleValues.accountName(), SampleValues.accountType(), SampleValues.partyReference(), SampleValues.partyReference()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one accountId is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        Account account = new Account(SampleValues.id(), List.of(SampleValues.accountId()), SampleValues.accountName(), SampleValues.accountType(), SampleValues.partyReference(), SampleValues.partyReference());
        Id newId = SampleValues.id();
        List<AccountId> newAccountIds = List.of(SampleValues.accountId());
        AccountName newAccountName = SampleValues.accountName();
        AccountType newAccountType = SampleValues.accountType();
        PartyReference newAccountBeneficiary = SampleValues.partyReference();
        PartyReference newServicingParty = SampleValues.partyReference();

        account.setId(newId);
        assertThat(account.getId()).isSameAs(newId);
        account.setAccountIds(newAccountIds);
        assertThat(account.getAccountIds()).containsExactlyElementsOf(newAccountIds);
        account.setAccountName(newAccountName);
        assertThat(account.getAccountName()).isSameAs(newAccountName);
        account.setAccountType(newAccountType);
        assertThat(account.getAccountType()).isSameAs(newAccountType);
        account.setAccountBeneficiary(newAccountBeneficiary);
        assertThat(account.getAccountBeneficiary()).isSameAs(newAccountBeneficiary);
        account.setServicingParty(newServicingParty);
        assertThat(account.getServicingParty()).isSameAs(newServicingParty);
    }

    @Test
    void shouldRejectANullIdInTheSetterAndKeepThePreviousOne() {
        Account account = new Account(SampleValues.id(), List.of(SampleValues.accountId()), SampleValues.accountName(), SampleValues.accountType(), SampleValues.partyReference(), SampleValues.partyReference());
        Id before = account.getId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> account.setId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("id is required");
        assertThat(account.getId()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheAccountIds() {
        Account account = new Account(SampleValues.id(), List.of(SampleValues.accountId()), SampleValues.accountName(), SampleValues.accountType(), SampleValues.partyReference(), SampleValues.partyReference());

        account.setAccountIds(null);

        assertThat(account.getAccountIds()).isEmpty();
    }

    @Test
    void shouldRemoveTheAccountName() {
        Account account = new Account(SampleValues.id(), List.of(SampleValues.accountId()), SampleValues.accountName(), SampleValues.accountType(), SampleValues.partyReference(), SampleValues.partyReference());

        account.setAccountName(null);

        assertThat(account.getAccountName()).isNull();
    }

    @Test
    void shouldRemoveTheAccountType() {
        Account account = new Account(SampleValues.id(), List.of(SampleValues.accountId()), SampleValues.accountName(), SampleValues.accountType(), SampleValues.partyReference(), SampleValues.partyReference());

        account.setAccountType(null);

        assertThat(account.getAccountType()).isNull();
    }

    @Test
    void shouldRemoveTheAccountBeneficiary() {
        Account account = new Account(SampleValues.id(), List.of(SampleValues.accountId()), SampleValues.accountName(), SampleValues.accountType(), SampleValues.partyReference(), SampleValues.partyReference());

        account.setAccountBeneficiary(null);

        assertThat(account.getAccountBeneficiary()).isNull();
    }

    @Test
    void shouldRemoveTheServicingParty() {
        Account account = new Account(SampleValues.id(), List.of(SampleValues.accountId()), SampleValues.accountName(), SampleValues.accountType(), SampleValues.partyReference(), SampleValues.partyReference());

        account.setServicingParty(null);

        assertThat(account.getServicingParty()).isNull();
    }

    @Test
    void shouldCopyTheAccountIds() {
        List<AccountId> source = new ArrayList<>(List.of(SampleValues.accountId()));
        Account account = new Account(SampleValues.id(), source, SampleValues.accountName(), SampleValues.accountType(), SampleValues.partyReference(), SampleValues.partyReference());
        source.add(SampleValues.accountId());

        assertThat(account.getAccountIds()).hasSize(1);
        assertThatThrownBy(() -> account.getAccountIds().add(SampleValues.accountId()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
