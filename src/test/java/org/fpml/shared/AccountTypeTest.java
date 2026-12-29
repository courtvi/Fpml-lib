package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AccountTypeTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI accountTypeScheme = SampleValues.uri();

        AccountType accountType = new AccountType(value, accountTypeScheme);

        assertThat(accountType.getAccountType()).isSameAs(value);
        assertThat(accountType.getAccountTypeScheme()).isSameAs(accountTypeScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        AccountType accountType = new AccountType(SampleValues.scheme(), null);

        assertThat(accountType.getAccountTypeScheme()).isNull();
    }

    @Test
    void shouldRejectANullAccountType() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new AccountType(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("accountType value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        AccountType accountType = new AccountType(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newAccountTypeScheme = SampleValues.uri();

        accountType.setAccountType(newValue);
        assertThat(accountType.getAccountType()).isSameAs(newValue);
        accountType.setAccountTypeScheme(newAccountTypeScheme);
        assertThat(accountType.getAccountTypeScheme()).isSameAs(newAccountTypeScheme);
    }

    @Test
    void shouldRejectANullAccountTypeInTheSetterAndKeepThePreviousOne() {
        AccountType accountType = new AccountType(SampleValues.scheme(), SampleValues.uri());
        Scheme before = accountType.getAccountType();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> accountType.setAccountType(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("accountType value must not be null");
        assertThat(accountType.getAccountType()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheAccountTypeScheme() {
        AccountType accountType = new AccountType(SampleValues.scheme(), SampleValues.uri());

        accountType.setAccountTypeScheme(null);

        assertThat(accountType.getAccountTypeScheme()).isNull();
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        AccountType accountType = new AccountType(SampleValues.scheme());

        assertThat(accountType.getAccountTypeScheme().getNonEmptyURI()).isEqualTo(URI.create("http://www.fpml.org/coding-scheme/account-type"));
    }

    @Test
    void shouldRejectANullAccountTypeWithTheShortConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new AccountType(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("accountType value must not be null");
    }
}
