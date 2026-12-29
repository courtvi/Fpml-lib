package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AssetClassTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI assetClassScheme = SampleValues.uri();

        AssetClass assetClass = new AssetClass(value, assetClassScheme);

        assertThat(assetClass.getAssetClass()).isSameAs(value);
        assertThat(assetClass.getAssetClassScheme()).isSameAs(assetClassScheme);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        AssetClass assetClass = new AssetClass(SampleValues.scheme(), null);

        assertThat(assetClass.getAssetClassScheme()).isNull();
    }

    @Test
    void shouldRejectANullAssetClass() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new AssetClass(null, SampleValues.uri()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("assetClass value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        AssetClass assetClass = new AssetClass(SampleValues.scheme(), SampleValues.uri());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newAssetClassScheme = SampleValues.uri();

        assetClass.setAssetClass(newValue);
        assertThat(assetClass.getAssetClass()).isSameAs(newValue);
        assetClass.setAssetClassScheme(newAssetClassScheme);
        assertThat(assetClass.getAssetClassScheme()).isSameAs(newAssetClassScheme);
    }

    @Test
    void shouldRejectANullAssetClassInTheSetterAndKeepThePreviousOne() {
        AssetClass assetClass = new AssetClass(SampleValues.scheme(), SampleValues.uri());
        Scheme before = assetClass.getAssetClass();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> assetClass.setAssetClass(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("assetClass value must not be null");
        assertThat(assetClass.getAssetClass()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheAssetClassScheme() {
        AssetClass assetClass = new AssetClass(SampleValues.scheme(), SampleValues.uri());

        assetClass.setAssetClassScheme(null);

        assertThat(assetClass.getAssetClassScheme()).isNull();
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        AssetClass assetClass = new AssetClass(SampleValues.scheme());

        assertThat(assetClass.getAssetClassScheme().getNonEmptyURI()).isEqualTo(URI.create("http://www.fpml.org/coding-scheme/asset-class"));
    }

    @Test
    void shouldRejectANullAssetClassWithTheShortConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new AssetClass(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("assetClass value must not be null");
    }
}
