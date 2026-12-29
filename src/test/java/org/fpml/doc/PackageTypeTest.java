package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.Scheme;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PackageTypeTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI packageTypeScheme = SampleValues.uri();

        PackageType packageType = new PackageType(value, packageTypeScheme);

        assertThat(packageType.getPackageType()).isSameAs(value);
        assertThat(packageType.getPackageTypeScheme()).isSameAs(packageTypeScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        PackageType packageType = new PackageType(SampleValues.scheme(), null);

        assertThat(packageType.getPackageTypeScheme()).isNull();
    }

    @Test
    void shouldRejectANullPackageType() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PackageType(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("packageType value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        PackageType packageType = new PackageType(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newPackageTypeScheme = SampleValues.uri();

        packageType.setPackageType(newValue);
        assertThat(packageType.getPackageType()).isSameAs(newValue);
        packageType.setPackageTypeScheme(newPackageTypeScheme);
        assertThat(packageType.getPackageTypeScheme()).isSameAs(newPackageTypeScheme);
    }

    @Test
    void shouldRejectANullPackageTypeInTheSetterAndKeepThePreviousOne() {
        PackageType packageType = new PackageType(SampleValues.scheme(), SampleValues.uri());
        Scheme before = packageType.getPackageType();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> packageType.setPackageType(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("packageType value must not be null");
        assertThat(packageType.getPackageType()).isSameAs(before);
    }

    @Test
    void shouldRemoveThePackageTypeScheme() {
        PackageType packageType = new PackageType(SampleValues.scheme(), SampleValues.uri());

        packageType.setPackageTypeScheme(null);

        assertThat(packageType.getPackageTypeScheme()).isNull();
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        PackageType packageType = new PackageType(SampleValues.scheme());

        assertThat(packageType.getPackageTypeScheme().getNonEmptyURI()).isEqualTo(URI.create("http://www.fpml.org/coding-scheme/package-type"));
    }

    @Test
    void shouldRejectANullPackageTypeWithTheShortConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new PackageType(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("packageType value must not be null");
    }
}
