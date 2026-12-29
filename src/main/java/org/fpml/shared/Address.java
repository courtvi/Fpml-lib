package org.fpml.shared;

/**
 * FpML complexType {@code Address} (fpml-shared): {@code streetAddress?, city?, state?, country?, postalCode?}.
 */
public final class Address {

    private StreetAddress streetAddress;
    private NonEmptyToken city;
    private NonEmptyToken state;
    private CountryCode country;
    private NonEmptyToken postalCode;

    public Address(StreetAddress streetAddress, NonEmptyToken city, NonEmptyToken state, CountryCode country, NonEmptyToken postalCode) {
        this.streetAddress = streetAddress;
        this.country = country;
        this.city = city;
        this.state = state;
        this.postalCode = postalCode;
    }

    public StreetAddress getStreetAddress() { return streetAddress; }

    public NonEmptyToken getCity() { return city; }

    public NonEmptyToken getState() { return state; }

    public CountryCode getCountry() { return country; }

    public NonEmptyToken getPostalCode() { return postalCode; }

    public void setStreetAddress(StreetAddress v) {
        this.streetAddress = v;
    }

    public void setCity(NonEmptyToken v) {
        this.city = v;
    }

    public void setState(NonEmptyToken v) {
        this.state = v;
    }

    public void setCountry(CountryCode v) {
        this.country = v;
    }

    public void setPostalCode(NonEmptyToken v) {
        this.postalCode = v;
    }
}
