package org.fpml.shared;

/**
 * <pre>{@code
 * <xsd:complexType name="AccountName">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="accountNameScheme" type="NonEmptyURI" use="optional"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * The data type used for the name of the account.
 */
public final class AccountName {

    private Scheme value;
    private NonEmptyURI accountNameScheme;

    public AccountName(Scheme value, NonEmptyURI accountNameScheme) {
        if (value == null) {
            throw new IllegalArgumentException("accountName value must not be null");
        }
        this.value = value;
        this.accountNameScheme = accountNameScheme;
    }

    public Scheme getAccountName() {
        return value;
    }

    public void setAccountName(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("accountName value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getAccountNameScheme() {
        return accountNameScheme;
    }

    public void setAccountNameScheme(NonEmptyURI v) {
        this.accountNameScheme = v;
    }
}