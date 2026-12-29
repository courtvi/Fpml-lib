package org.fpml.shared;

/**
 * <pre>{@code
 * <xsd:complexType name="AccountId">
 *   <xsd:simpleContent>
 *     <xsd:extension base="NonEmptyScheme">
 *       <xsd:attribute name="accountIdScheme" type="NonEmptyURI"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * The data type used for account identifiers.
 */
public final class AccountId {

    private NonEmptyScheme value;
    private NonEmptyURI accountIdScheme;

    public AccountId(NonEmptyScheme value, NonEmptyURI accountIdScheme) {
        if (value == null) {
            throw new IllegalArgumentException("accountId value must not be null");
        }
        this.value = value;
        this.accountIdScheme = accountIdScheme;
    }

    public NonEmptyScheme getAccountId() {
        return value;
    }

    public void setAccountId(NonEmptyScheme v) {
        if (v == null) {
            throw new IllegalArgumentException("accountId value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getAccountIdScheme() {
        return accountIdScheme;
    }

    public void setAccountIdScheme(NonEmptyURI v) {
        this.accountIdScheme = v;
    }
}