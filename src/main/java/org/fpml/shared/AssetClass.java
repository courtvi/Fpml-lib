package org.fpml.shared;

import java.net.URI;

/**
 * <pre>{@code
 * <xsd:complexType name="AssetClass">
 *   <xsd:simpleContent>
 *     <xsd:extension base="Scheme">
 *       <xsd:attribute name="assetClassScheme" type="NonEmptyURI"
 *                      default="http://www.fpml.org/coding-scheme/asset-class"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 */
public final class AssetClass {

    private Scheme value;
    private NonEmptyURI assetClassScheme;

    public AssetClass(Scheme value) {
        if (value == null) {
            throw new IllegalArgumentException("assetClass value must not be null");
        }
        this.assetClassScheme = new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/asset-class"));
        this.value = value;
    }

    public AssetClass(Scheme value, NonEmptyURI assetClassScheme) {
        this(value);
        this.assetClassScheme = assetClassScheme;
    }

    public Scheme getAssetClass() {
        return value;
    }

    public void setAssetClass(Scheme v) {
        if (v == null) {
            throw new IllegalArgumentException("assetClass value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getAssetClassScheme() {
        return assetClassScheme;
    }

    public void setAssetClassScheme(NonEmptyURI v) {
        this.assetClassScheme = v;
    }
}