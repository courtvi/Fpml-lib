package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AddressTest {

    @Test
    void shouldKeepEveryElement() {
        StreetAddress streetAddress = SampleValues.streetAddress();
        NonEmptyToken city = new NonEmptyToken("Paris");
        NonEmptyToken state = new NonEmptyToken("IDF");
        CountryCode country = SampleValues.countryCode();
        NonEmptyToken postalCode = new NonEmptyToken("75001");

        Address address = new Address(streetAddress, city, state, country, postalCode);

        assertThat(address.getStreetAddress()).isSameAs(streetAddress);
        assertThat(address.getCity()).isSameAs(city);
        assertThat(address.getState()).isSameAs(state);
        assertThat(address.getCountry()).isSameAs(country);
        assertThat(address.getPostalCode()).isSameAs(postalCode);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        Address address = new Address(null, null, null, null, null);

        assertThat(address.getStreetAddress()).isNull();
        assertThat(address.getCity()).isNull();
        assertThat(address.getState()).isNull();
        assertThat(address.getCountry()).isNull();
        assertThat(address.getPostalCode()).isNull();
    }

    @Test
    void shouldReplaceEveryElement() {
        Address address = new Address(SampleValues.streetAddress(), new NonEmptyToken("Paris"), new NonEmptyToken("IDF"), SampleValues.countryCode(), new NonEmptyToken("75001"));
        StreetAddress newStreetAddress = SampleValues.streetAddress();
        NonEmptyToken newCity = SampleValues.nonEmptyToken();
        NonEmptyToken newState = SampleValues.nonEmptyToken();
        CountryCode newCountry = SampleValues.countryCode();
        NonEmptyToken newPostalCode = SampleValues.nonEmptyToken();

        address.setStreetAddress(newStreetAddress);
        assertThat(address.getStreetAddress()).isSameAs(newStreetAddress);
        address.setCity(newCity);
        assertThat(address.getCity()).isSameAs(newCity);
        address.setState(newState);
        assertThat(address.getState()).isSameAs(newState);
        address.setCountry(newCountry);
        assertThat(address.getCountry()).isSameAs(newCountry);
        address.setPostalCode(newPostalCode);
        assertThat(address.getPostalCode()).isSameAs(newPostalCode);
    }

    @Test
    void shouldRemoveTheStreetAddress() {
        Address address = new Address(SampleValues.streetAddress(), new NonEmptyToken("Paris"), new NonEmptyToken("IDF"), SampleValues.countryCode(), new NonEmptyToken("75001"));

        address.setStreetAddress(null);

        assertThat(address.getStreetAddress()).isNull();
    }

    @Test
    void shouldRemoveTheCity() {
        Address address = new Address(SampleValues.streetAddress(), new NonEmptyToken("Paris"), new NonEmptyToken("IDF"), SampleValues.countryCode(), new NonEmptyToken("75001"));

        address.setCity(null);

        assertThat(address.getCity()).isNull();
    }

    @Test
    void shouldRemoveTheState() {
        Address address = new Address(SampleValues.streetAddress(), new NonEmptyToken("Paris"),new NonEmptyToken( "IDF"), SampleValues.countryCode(), new NonEmptyToken("75001"));

        address.setState(null);

        assertThat(address.getState()).isNull();
    }

    @Test
    void shouldRemoveTheCountry() {
        Address address = new Address(SampleValues.streetAddress(), new NonEmptyToken("Paris"),new NonEmptyToken( "IDF"), SampleValues.countryCode(), new NonEmptyToken("75001"));

        address.setCountry(null);

        assertThat(address.getCountry()).isNull();
    }

    @Test
    void shouldRemoveThePostalCode() {
        Address address = new Address(SampleValues.streetAddress(), new NonEmptyToken("Paris"), new NonEmptyToken( "IDF"), SampleValues.countryCode(), new NonEmptyToken("75001"));

        address.setPostalCode(null);

        assertThat(address.getPostalCode()).isNull();
    }
}
