package org.fpml.doc;

import org.fpml.xsd.PositiveInteger;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class VersionAttributesTest {

    private static final String MESSAGE = "fpmlVersion is required";

    private static FpMLVersion version(String value) {
        return new FpMLVersion(value);
    }

    @Test
    void shouldKeepEveryAttribute() {
        FpMLVersion version = version("5-13");
        PositiveInteger expectedBuild = new PositiveInteger(7);
        PositiveInteger actualBuild = new PositiveInteger(7);

        VersionAttributes attributes = new VersionAttributes(version, expectedBuild, actualBuild);

        assertThat(attributes.getFpmlVersion()).isSameAs(version);
        assertThat(attributes.getExpectedBuild()).isSameAs(expectedBuild);
        assertThat(attributes.getActualBuild()).isSameAs(actualBuild);
    }

    @Test
    void shouldHaveNoBuildsWithTheSingleArgumentConstructor() {
        FpMLVersion version = version("5-13");

        VersionAttributes attributes = new VersionAttributes(version);

        assertThat(attributes.getFpmlVersion()).isSameAs(version);
        assertThat(attributes.getExpectedBuild()).isNull();
        assertThat(attributes.getActualBuild()).isNull();
    }

    @Test
    void shouldRejectANullFpmlVersion() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new VersionAttributes(null, null, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
    }

    @Test
    void shouldRejectANullFpmlVersionInTheSingleArgumentConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new VersionAttributes((FpMLVersion) null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
    }

    @Test
    void shouldReplaceTheFpmlVersion() {
        VersionAttributes attributes = new VersionAttributes(version("5-13"));
        FpMLVersion other = version("5-12");

        attributes.setFpmlVersion(other);

        assertThat(attributes.getFpmlVersion()).isSameAs(other);
    }

    @Test
    void shouldRejectANullFpmlVersionInTheSetterAndKeepThePreviousOne() {
        FpMLVersion version = version("5-13");
        VersionAttributes attributes = new VersionAttributes(version);
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> attributes.setFpmlVersion(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
        assertThat(attributes.getFpmlVersion()).isSameAs(version);
    }

    @Test
    void shouldReplaceAndRemoveTheBuilds() {
        VersionAttributes attributes = new VersionAttributes(version("5-13"));
        PositiveInteger expectedBuild = new PositiveInteger(3);
        PositiveInteger actualBuild = new PositiveInteger(7);

        attributes.setExpectedBuild(expectedBuild);
        attributes.setActualBuild(actualBuild);
        assertThat(attributes.getExpectedBuild()).isSameAs(expectedBuild);
        assertThat(attributes.getActualBuild()).isSameAs(actualBuild);

        attributes.setExpectedBuild(null);
        attributes.setActualBuild(null);
        assertThat(attributes.getExpectedBuild()).isNull();
        assertThat(attributes.getActualBuild()).isNull();
    }

    @Test
    void shouldRejectAnActualBuildOtherThanSeven() {
        PositiveInteger eight = new PositiveInteger(8);

        assertThatThrownBy(() -> new VersionAttributes(version("5-13"), null, eight))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("actualBuild is fixed to 7: 8");
    }

    @Test
    void shouldRejectAnActualBuildOtherThanSevenInTheSetterAndKeepThePreviousOne() {
        PositiveInteger seven = new PositiveInteger(7);
        VersionAttributes attributes = new VersionAttributes(version("5-13"), null, seven);
        PositiveInteger six = new PositiveInteger(6);

        assertThatThrownBy(() -> attributes.setActualBuild(six))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("actualBuild is fixed to 7: 6");
        assertThat(attributes.getActualBuild()).isSameAs(seven);
    }
}
