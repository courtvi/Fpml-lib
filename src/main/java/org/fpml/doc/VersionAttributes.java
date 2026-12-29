package org.fpml.doc;

import org.fpml.xsd.PositiveInteger;

import java.math.BigInteger;

/**
 * XML Source : https://www.fpml.org/spec/fpml-5-13-8-rec-2/html/confirmation/schemaDocumentation/schemas/fpml-doc-5-13_xsd/schema-overview.html
 * <pre>{@code
 * <xsd:attributeGroup name="VersionAttributes.atts">
 *   <xsd:attribute name="fpmlVersion" use="required" type="FpMLVersion"/>
 *   <xsd:attribute name="expectedBuild" type="xsd:positiveInteger"/>
 *   <xsd:attribute name="actualBuild" type="xsd:positiveInteger" fixed="7"/>
 * </xsd:attributeGroup>
 * }</pre>
 * Set of attributes that define versioning information.
 */
public final class VersionAttributes {

    private static final BigInteger ACTUAL_BUILD = BigInteger.valueOf(7);

    private FpMLVersion fpmlVersion;
    private PositiveInteger expectedBuild;
    private PositiveInteger actualBuild;

    public VersionAttributes(FpMLVersion fpmlVersion, PositiveInteger expectedBuild, PositiveInteger actualBuild) {
        if (fpmlVersion == null) {
            throw new IllegalArgumentException("fpmlVersion is required");
        }
        this.fpmlVersion = fpmlVersion;
        this.expectedBuild = expectedBuild;
        this.actualBuild = checkActualBuild(actualBuild);
    }

    public VersionAttributes(FpMLVersion fpmlVersion) {
        this(fpmlVersion, null, null);
    }

    private static PositiveInteger checkActualBuild(PositiveInteger v) {
        if (v != null && !ACTUAL_BUILD.equals(v.getValue())) {
            throw new IllegalArgumentException("actualBuild is fixed to 7: " + v.getValue());
        }
        return v;
    }

    public FpMLVersion getFpmlVersion() {
        return fpmlVersion;
    }

    public void setFpmlVersion(FpMLVersion v) {
        if (v == null) {
            throw new IllegalArgumentException("fpmlVersion is required");
        }
        this.fpmlVersion = v;
    }

    public PositiveInteger getExpectedBuild() {
        return expectedBuild;
    }

    public void setExpectedBuild(PositiveInteger v) {
        this.expectedBuild = v;
    }

    public PositiveInteger getActualBuild() {
        return actualBuild;
    }

    public void setActualBuild(PositiveInteger v) {
        this.actualBuild = checkActualBuild(v);
    }
}
