package org.fpml.shared;

import org.fpml.xsd.Id;

import java.util.List;

/**
 * FpML complexType {@code Account} (fpml-shared), attribute {@code id} required:
 * <pre>
 * accountId+, accountName?, accountType?,
 * ((accountBeneficiary, servicingParty?) | servicingParty)
 * </pre>
 */
public final class Account {

    private Id id;
    private List<AccountId> accountIds;
    private AccountName accountName;
    private AccountType accountType;
    private PartyReference accountBeneficiary;
    private PartyReference servicingParty;

    public Account(
            Id id,
            List<AccountId> accountIds,
            AccountName accountName,
            AccountType accountType,
            PartyReference accountBeneficiary,
            PartyReference servicingParty) {
        accountIds = accountIds == null ? List.of() : accountIds;
        if (id == null) throw new IllegalArgumentException("id is required");
        if (accountIds.isEmpty()) throw new IllegalArgumentException("at least one accountId is required");
        if (accountBeneficiary == null && servicingParty == null) {
            throw new IllegalArgumentException("accountBeneficiary or servicingParty is required");
        }
        this.id = id;
        this.accountIds = List.copyOf(accountIds);
        this.accountName = accountName;
        this.accountType = accountType;
        this.accountBeneficiary = accountBeneficiary;
        this.servicingParty = servicingParty;
    }

    public Id getId() { return id; }

    public List<AccountId> getAccountIds() { return accountIds; }

    public AccountName getAccountName() { return accountName; }

    public AccountType getAccountType() { return accountType; }

    public PartyReference getAccountBeneficiary() { return accountBeneficiary; }

    public PartyReference getServicingParty() { return servicingParty; }

    public void setId(Id v) {
        if (v == null) {
            throw new IllegalArgumentException("id is required");
        }
        this.id = v;
    }

    public void setAccountIds(List<AccountId> v) {
        this.accountIds = v == null ? List.of() : List.copyOf(v);
    }

    public void setAccountName(AccountName v) {
        this.accountName = v;
    }

    public void setAccountType(AccountType v) {
        this.accountType = v;
    }

    public void setAccountBeneficiary(PartyReference v) {
        this.accountBeneficiary = v;
    }

    public void setServicingParty(PartyReference v) {
        this.servicingParty = v;
    }
}
