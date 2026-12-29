package org.fpml.businessevents;

import org.fpml.SampleValues;
import org.fpml.doc.OrderIdentifier;
import org.fpml.doc.PackageInformation;
import org.fpml.doc.PackageType;
import org.fpml.shared.IssuerTradeId;
import org.fpml.shared.OriginatingEvent;
import org.fpml.shared.PositiveDecimal;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PackageHeaderTest {

    @Test
    void shouldKeepEveryElement() {
        IssuerTradeId packageIdentifier = SampleValues.issuerTradeId();
        OrderIdentifier orderIdentifier = SampleValues.orderIdentifier();
        List<PackageType> packageTypes = List.of(SampleValues.packageType());
        PositiveDecimal size = SampleValues.positiveDecimal();
        OriginatingEvent originatingEvent = SampleValues.originatingEvent();
        PackageInformation packageInformation = SampleValues.packageInformation();

        PackageHeader packageHeader = new PackageHeader(packageIdentifier, orderIdentifier, packageTypes, size, originatingEvent, packageInformation);

        assertThat(packageHeader.getPackageIdentifier()).isSameAs(packageIdentifier);
        assertThat(packageHeader.getOrderIdentifier()).isSameAs(orderIdentifier);
        assertThat(packageHeader.getPackageTypes()).containsExactlyElementsOf(packageTypes);
        assertThat(packageHeader.getSize()).isSameAs(size);
        assertThat(packageHeader.getOriginatingEvent()).isSameAs(originatingEvent);
        assertThat(packageHeader.getPackageInformation()).isSameAs(packageInformation);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        PackageHeader packageHeader = new PackageHeader(null, null, null, null, null, null);

        assertThat(packageHeader.getPackageIdentifier()).isNull();
        assertThat(packageHeader.getOrderIdentifier()).isNull();
        assertThat(packageHeader.getPackageTypes()).isEmpty();
        assertThat(packageHeader.getSize()).isNull();
        assertThat(packageHeader.getOriginatingEvent()).isNull();
        assertThat(packageHeader.getPackageInformation()).isNull();
    }

    @Test
    void shouldReplaceEveryElement() {
        PackageHeader packageHeader = new PackageHeader(SampleValues.issuerTradeId(), SampleValues.orderIdentifier(), List.of(SampleValues.packageType()), SampleValues.positiveDecimal(), SampleValues.originatingEvent(), SampleValues.packageInformation());
        IssuerTradeId newPackageIdentifier = SampleValues.issuerTradeId();
        OrderIdentifier newOrderIdentifier = SampleValues.orderIdentifier();
        List<PackageType> newPackageTypes = List.of(SampleValues.packageType());
        PositiveDecimal newSize = SampleValues.positiveDecimal();
        OriginatingEvent newOriginatingEvent = SampleValues.originatingEvent();
        PackageInformation newPackageInformation = SampleValues.packageInformation();

        packageHeader.setPackageIdentifier(newPackageIdentifier);
        assertThat(packageHeader.getPackageIdentifier()).isSameAs(newPackageIdentifier);
        packageHeader.setOrderIdentifier(newOrderIdentifier);
        assertThat(packageHeader.getOrderIdentifier()).isSameAs(newOrderIdentifier);
        packageHeader.setPackageTypes(newPackageTypes);
        assertThat(packageHeader.getPackageTypes()).containsExactlyElementsOf(newPackageTypes);
        packageHeader.setSize(newSize);
        assertThat(packageHeader.getSize()).isSameAs(newSize);
        packageHeader.setOriginatingEvent(newOriginatingEvent);
        assertThat(packageHeader.getOriginatingEvent()).isSameAs(newOriginatingEvent);
        packageHeader.setPackageInformation(newPackageInformation);
        assertThat(packageHeader.getPackageInformation()).isSameAs(newPackageInformation);
    }

    @Test
    void shouldRemoveThePackageIdentifier() {
        PackageHeader packageHeader = new PackageHeader(SampleValues.issuerTradeId(), SampleValues.orderIdentifier(), List.of(SampleValues.packageType()), SampleValues.positiveDecimal(), SampleValues.originatingEvent(), SampleValues.packageInformation());

        packageHeader.setPackageIdentifier(null);

        assertThat(packageHeader.getPackageIdentifier()).isNull();
    }

    @Test
    void shouldRemoveTheOrderIdentifier() {
        PackageHeader packageHeader = new PackageHeader(SampleValues.issuerTradeId(), SampleValues.orderIdentifier(), List.of(SampleValues.packageType()), SampleValues.positiveDecimal(), SampleValues.originatingEvent(), SampleValues.packageInformation());

        packageHeader.setOrderIdentifier(null);

        assertThat(packageHeader.getOrderIdentifier()).isNull();
    }

    @Test
    void shouldRemoveThePackageTypes() {
        PackageHeader packageHeader = new PackageHeader(SampleValues.issuerTradeId(), SampleValues.orderIdentifier(), List.of(SampleValues.packageType()), SampleValues.positiveDecimal(), SampleValues.originatingEvent(), SampleValues.packageInformation());

        packageHeader.setPackageTypes(null);

        assertThat(packageHeader.getPackageTypes()).isEmpty();
    }

    @Test
    void shouldRemoveTheSize() {
        PackageHeader packageHeader = new PackageHeader(SampleValues.issuerTradeId(), SampleValues.orderIdentifier(), List.of(SampleValues.packageType()), SampleValues.positiveDecimal(), SampleValues.originatingEvent(), SampleValues.packageInformation());

        packageHeader.setSize(null);

        assertThat(packageHeader.getSize()).isNull();
    }

    @Test
    void shouldRemoveTheOriginatingEvent() {
        PackageHeader packageHeader = new PackageHeader(SampleValues.issuerTradeId(), SampleValues.orderIdentifier(), List.of(SampleValues.packageType()), SampleValues.positiveDecimal(), SampleValues.originatingEvent(), SampleValues.packageInformation());

        packageHeader.setOriginatingEvent(null);

        assertThat(packageHeader.getOriginatingEvent()).isNull();
    }

    @Test
    void shouldRemoveThePackageInformation() {
        PackageHeader packageHeader = new PackageHeader(SampleValues.issuerTradeId(), SampleValues.orderIdentifier(), List.of(SampleValues.packageType()), SampleValues.positiveDecimal(), SampleValues.originatingEvent(), SampleValues.packageInformation());

        packageHeader.setPackageInformation(null);

        assertThat(packageHeader.getPackageInformation()).isNull();
    }

    @Test
    void shouldCopyThePackageTypes() {
        List<PackageType> source = new ArrayList<>(List.of(SampleValues.packageType()));
        PackageHeader packageHeader = new PackageHeader(SampleValues.issuerTradeId(), SampleValues.orderIdentifier(), source, SampleValues.positiveDecimal(), SampleValues.originatingEvent(), SampleValues.packageInformation());
        source.add(SampleValues.packageType());

        assertThat(packageHeader.getPackageTypes()).hasSize(1);
        assertThatThrownBy(() -> packageHeader.getPackageTypes().add(SampleValues.packageType()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
