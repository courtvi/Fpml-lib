package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AccountIdTest {

    @Test
    void shouldKeepEveryElement() {
        NonEmptyScheme value = SampleValues.nonEmptyScheme();
        NonEmptyURI accountIdScheme = SampleValues.uri();

        AccountId accountId = new AccountId(value, accountIdScheme);

        assertThat(accountId.getAccountId()).isSameAs(value);
        assertThat(accountId.getAccountIdScheme()).isSameAs(accountIdScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        AccountId accountId = new AccountId(SampleValues.nonEmptyScheme(), null);

        assertThat(accountId.getAccountIdScheme()).isNull();
    }

    @Test
    void shouldRejectANullAccountId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new AccountId(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("accountId value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        AccountId accountId = new AccountId(SampleValues.nonEmptyScheme(), SampleValues.uri());
        NonEmptyScheme newValue = SampleValues.nonEmptyScheme();
        NonEmptyURI newAccountIdScheme = SampleValues.uri();

        accountId.setAccountId(newValue);
        assertThat(accountId.getAccountId()).isSameAs(newValue);
        accountId.setAccountIdScheme(newAccountIdScheme);
        assertThat(accountId.getAccountIdScheme()).isSameAs(newAccountIdScheme);
    }

    @Test
    void shouldRejectANullAccountIdInTheSetterAndKeepThePreviousOne() {
        AccountId accountId = new AccountId(SampleValues.nonEmptyScheme(), SampleValues.uri());
        NonEmptyScheme before = accountId.getAccountId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> accountId.setAccountId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("accountId value must not be null");
        assertThat(accountId.getAccountId()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheAccountIdScheme() {
        AccountId accountId = new AccountId(SampleValues.nonEmptyScheme(), SampleValues.uri());

        accountId.setAccountIdScheme(null);

        assertThat(accountId.getAccountIdScheme()).isNull();
    }
}
