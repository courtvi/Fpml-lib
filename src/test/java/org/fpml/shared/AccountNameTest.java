package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AccountNameTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI accountNameScheme = SampleValues.uri();

        AccountName accountName = new AccountName(value, accountNameScheme);

        assertThat(accountName.getAccountName()).isSameAs(value);
        assertThat(accountName.getAccountNameScheme()).isSameAs(accountNameScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        AccountName accountName = new AccountName(SampleValues.scheme(), null);

        assertThat(accountName.getAccountNameScheme()).isNull();
    }

    @Test
    void shouldRejectANullAccountName() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new AccountName(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("accountName value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        AccountName accountName = new AccountName(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newAccountNameScheme = SampleValues.uri();

        accountName.setAccountName(newValue);
        assertThat(accountName.getAccountName()).isSameAs(newValue);
        accountName.setAccountNameScheme(newAccountNameScheme);
        assertThat(accountName.getAccountNameScheme()).isSameAs(newAccountNameScheme);
    }

    @Test
    void shouldRejectANullAccountNameInTheSetterAndKeepThePreviousOne() {
        AccountName accountName = new AccountName(SampleValues.scheme(), SampleValues.uri());
        Scheme before = accountName.getAccountName();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> accountName.setAccountName(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("accountName value must not be null");
        assertThat(accountName.getAccountName()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheAccountNameScheme() {
        AccountName accountName = new AccountName(SampleValues.scheme(), SampleValues.uri());

        accountName.setAccountNameScheme(null);

        assertThat(accountName.getAccountNameScheme()).isNull();
    }
}
