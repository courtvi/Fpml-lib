package org.fpml.shared;

import java.net.URI;

/**
 * <pre>{@code
 * <xsd:complexType name="AccountType">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="accountTypeScheme" type="NonEmptyURI"
 *                      default="http://www.fpml.org/coding-scheme/account-type"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * The data type used for account type.
 */
public final class AccountType {

    private Scheme value;
    private NonEmptyURI accountTypeScheme;

    public AccountType(Scheme value) {
        if (value == null) {
            throw new IllegalArgumentException("accountType value must not be null");
        }
        this.accountTypeScheme = new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/account-type"));
        this.value = value;
    }

    public AccountType(Scheme value, NonEmptyURI accountTypeScheme) {
        this(value);
        this.accountTypeScheme = accountTypeScheme;
    }

    public Scheme getAccountType() {
        return value;
    }

    public void setAccountType(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("accountType value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getAccountTypeScheme() {
        return accountTypeScheme;
    }

    public void setAccountTypeScheme(NonEmptyURI v) {
        this.accountTypeScheme = v;
    }
}